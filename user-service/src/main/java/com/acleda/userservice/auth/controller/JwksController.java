package com.acleda.userservice.auth.controller;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class JwksController {

    private final RSAKey rsaKey; // the primary one for access tokens

    public JwksController(RSAKey rsaKey) {
        this.rsaKey = rsaKey;
    }

    @GetMapping("/.well-known/jwks.json")
    public Map<String, Object> keys() {
        // Only expose public keys
        JWKSet jwkSet = new JWKSet(rsaKey.toPublicJWK());
        // If you want to include refresh key too (optional):
        // jwkSet = new JWKSet(List.of(rsaKey.toPublicJWK(), rsaKeyRefreshToken.toPublicJWK()));
        return jwkSet.toJSONObject();
    }
}