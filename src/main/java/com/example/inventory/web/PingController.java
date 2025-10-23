// src/main/java/com/example/inventory/web/PingController.java
package com.example.inventory.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {
  @GetMapping("/api/ping")
  public String ping() {
    return "pong";
  }
}
