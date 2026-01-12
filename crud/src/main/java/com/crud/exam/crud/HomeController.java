package com.crud.exam.crud;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeContorller {
  @GetMapping("/home/main")
  @ResponseBody
  public String showHome() {
    return "어서옵쇼.";
  }

}
