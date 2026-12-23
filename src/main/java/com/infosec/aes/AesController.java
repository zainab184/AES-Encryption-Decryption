package com.infosec.aes;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AesController {
    private final AesService aesService;

    public AesController(AesService aesService) {
        this.aesService = aesService;
    }

    @PostMapping("/encrypt")
    public ResponseEntity<Map<String, String>> encrypt(@RequestBody TextRequest request) {
        try {
            if (request == null || request.text() == null || request.text().isBlank()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Please enter a message."));
            }
            return ResponseEntity.ok(Map.of("result", aesService.encrypt(request.text())));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Encryption failed. Check the server configuration."));
        }
    }

    @PostMapping("/decrypt")
    public ResponseEntity<Map<String, String>> decrypt(@RequestBody TextRequest request) {
        try {
            if (request == null || request.text() == null || request.text().isBlank()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Please enter encrypted text."));
            }
            return ResponseEntity.ok(Map.of("result", aesService.decrypt(request.text())));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Decryption failed. The text may be invalid or from a different key."));
        }
    }

    public record TextRequest(String text) {}
}
