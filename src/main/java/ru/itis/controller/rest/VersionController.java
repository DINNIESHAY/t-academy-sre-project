package ru.itis.controller.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersionController {
    private final VersionResponse versionResponse;

    public VersionController(@Value("${app.build.version}") String version,
                             @Value("${POD_NAME:${HOSTNAME:local}}") String pod) {
        versionResponse = new VersionResponse(version, pod);
    }

    @GetMapping("/version")
    public ResponseEntity<VersionResponse> getVersion() {
        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(versionResponse);
    }

    public record VersionResponse(String version, String pod) {
    }
}
