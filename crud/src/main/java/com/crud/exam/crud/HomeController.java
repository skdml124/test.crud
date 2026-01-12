package com.crud.exam.crud;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {
  int num;
  public HomeController() {
    num = -1;
  }
  @GetMapping("/home/main")
  @ResponseBody
  public String showHome() {
    return "어서옵쇼.123";
  }
  @GetMapping("/home/increase")
  @ResponseBody
  public int showIncrease() {
    num++;
    return num;
  }
  @GetMapping("/home/plus")
  @ResponseBody
  public int showPlus(int a, int b) {
    return a+b;
  }
}

