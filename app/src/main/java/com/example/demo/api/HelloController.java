package com.example.demo.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class HelloController {
  private static final Logger log = LoggerFactory.getLogger(HelloController.class);

  @GetMapping("/hello")
  public ResponseEntity<String> hello(@RequestHeader(value = "X-Correlation-Id", required = false) String cid) {
    String correlationId = (cid == null || cid.isBlank()) ? UUID.randomUUID().toString() : cid;
    MDC.put("correlationId", correlationId);
    try {
      log.info("Hello endpoint hit");
      log.debug("Some debug-only detail");
      return ResponseEntity.ok("Hello, ELK! (correlationId=" + correlationId + ")");
    } finally {
      MDC.clear();
    }
  }
}
