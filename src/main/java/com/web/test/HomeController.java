package com.web.test;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @ModelAttribute("testRun")
    public String testRun(){
        return "Java";
    }

    @RequestMapping("/")
    public String home(){
        System.out.println("home method called!");
        return "index";
    }

    @RequestMapping("add")
    public ModelAndView add(@RequestParam("num1") int num1, int num2, ModelAndView mv){

        int result = num1 + num2;
        mv.addObject("result", result);
        mv.setViewName("result");
        return mv;
    }

    @RequestMapping("addUser")
    public String addUser(@ModelAttribute Alien alien){
        return "result";
    }

}
