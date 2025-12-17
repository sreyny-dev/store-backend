package com.acleda.userservice.auth.service;

import com.acleda.userservice.auth.dto.JwtResponse;
import com.acleda.userservice.auth.dto.LoginRequest;
import com.acleda.userservice.auth.dto.RefreshTokenRequest;
import com.acleda.userservice.repository.RoleRepository;
import com.acleda.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService{

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final DaoAuthenticationProvider daoAuthenticationProvider;
    private final JwtEncoder accessTokenjwtEncoder;
    private final JwtAuthenticationProvider jwtAuthenticationProvider;
    private JwtEncoder jwtEncoderRefreshToken;

    @Autowired
    @Qualifier("jwtEncoderRefreshToken")
    public void setJwtEncoderRefreshToken(JwtEncoder jwtEncoderRefreshToken) {
        this.jwtEncoderRefreshToken = jwtEncoderRefreshToken;
    }

    @Override
    public JwtResponse login(LoginRequest loginRequest) {
        try {
            // Log login attempt with masked password for security
            log.info("Login attempt for email: {}", loginRequest.email());

            Authentication auth = new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password());

            // This will throw an exception if authentication fails
            auth = daoAuthenticationProvider.authenticate(auth);

            log.info("Login successful for user: {}", auth.getName());
            log.info("Auth principal: {}", auth.getPrincipal());

            // Get scope or authority
            String scope = auth.getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.joining());
            log.info("User scope: {}", scope);

            // Generate JWT token
            Instant now = Instant.now();

            JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                    .id(auth.getName())
                    .subject("Access API")
                    .issuer(auth.getName())
                    .issuedAt(now)
                    .expiresAt(now.plus(5, ChronoUnit.MINUTES))
                    .audience(List.of("NextJS", "JavaScript", "Android"))
                    .claim("scope", scope)
                    .claim("isAdmin", true)
                    .claim("studentId", "12113053")
                    .build();

            // Generate token
            String accessToken = accessTokenjwtEncoder
                    .encode(JwtEncoderParameters.from(jwtClaimsSet))
                    .getTokenValue();
            log.info("Generated access token for user: {}", auth.getName());

            // JWT Claimset for refresh token
            JwtClaimsSet jwtClaimSetRefreshToken = JwtClaimsSet
                    .builder()
                    .id(auth.getName())
                    .issuedAt(now)
                    .issuer("web")
                    .audience(List.of("NextJS", "JavaScript", "Android"))
                    .subject("Refresh Token")
                    .expiresAt(now.plus(60, ChronoUnit.MINUTES))
                    .build();

            JwtEncoderParameters jwtEncoderParametersRefreshToken = JwtEncoderParameters.from(jwtClaimSetRefreshToken);
            Jwt jwtRefreshToken = jwtEncoderRefreshToken.encode(jwtEncoderParametersRefreshToken);
            String refreshToken = jwtRefreshToken.getTokenValue();
            log.info("Generated refresh token for user: {}", auth.getName());

            return JwtResponse.builder()
                    .accessToken(accessToken)
                    .refreshToken(refreshToken)
                    .tokenType("Bearer")
                    .build();

        } catch (BadCredentialsException e) {
            log.error("Failed login attempt - Bad credentials for email: {}", loginRequest.email());
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        } catch (AuthenticationException e) {
            log.error("Failed login attempt - Other authentication error for email: {}: {}",
                    loginRequest.email(), e.getMessage());
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication failed: " + e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error during login for email: {}: {}",
                    loginRequest.email(), e.getMessage(), e);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred");
        }
    }

    @Override
    public JwtResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {

        Authentication auth=new BearerTokenAuthenticationToken(refreshTokenRequest.refreshToken());

        auth=jwtAuthenticationProvider.authenticate(auth);
        String scope=auth.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining());
        log.info("new scope: {}", scope);
        log.info("auth: {}", auth);
        Instant now= Instant.now();
        //convert auth to jwt
        Jwt jwt=(Jwt) auth.getPrincipal();

        //create access token claim set
        JwtClaimsSet jwtClaimsSet=JwtClaimsSet
                .builder()
                .id(jwt.getId())
                .issuedAt(now)
                .issuer("web")
                .audience(List.of("NextJS", "JavaScript", "Android"))
                .expiresAt(now.plus(30, ChronoUnit.MINUTES))
                .claim("scope", scope)
                .build();
        JwtEncoderParameters jwtEncoderParameters=JwtEncoderParameters.from(jwtClaimsSet);
        Jwt encodedJwt=accessTokenjwtEncoder.encode(jwtEncoderParameters);

        String accessToken=encodedJwt.getTokenValue();
        String refreshToken=refreshTokenRequest.refreshToken();

        if(Duration.between(Instant.now(), jwt.getExpiresAt()).toDays()<1){
            JwtClaimsSet jwtClaimsSetRefreshToken=JwtClaimsSet
                    .builder()
                    .id(auth.getName())
                    .issuedAt(now)
                    .audience(List.of("nextJS", "JavaScript", "Android"))
                    .subject("Refrsh Token")
                    .expiresAt(now.plus(7, ChronoUnit.DAYS))
                    .build();
            JwtEncoderParameters jwtEncoderParametersRefreshToken=JwtEncoderParameters.from(jwtClaimsSetRefreshToken);
            Jwt jwtRefreshToken = jwtEncoderRefreshToken.encode(jwtEncoderParametersRefreshToken);
            refreshToken = jwtRefreshToken.getTokenValue();
        }



        return JwtResponse.builder()
                .tokenType("Bearer")
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
}
