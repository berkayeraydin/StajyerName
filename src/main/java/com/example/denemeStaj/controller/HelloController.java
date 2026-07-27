package com.example.denemeStaj.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

  @GetMapping(value = "/selam")
  public String selam() {
    int a= 5;
    int b= 10;
    int c= a+b;
    return "Selam";
  }

  @GetMapping(value = "/selam/ev")
  public String selamEv() {
    int a= 5;
    int b= 10;
    int c= a+b;
    return "SelamEV";
  }

  @GetMapping(value = "/auth/inquireUser")
  public String inquireUser() {
    return "Berkay ERaydın 05439752210";
  }
}
