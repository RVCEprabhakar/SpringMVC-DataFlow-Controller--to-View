package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class Test {
	
	@RequestMapping("/save")
	public String Send(Model m) {
		m.addAttribute("name", "virat");
		m.addAttribute("sal", "1cr");
		return "result.jsp";
		
	}
	@RequestMapping("/send1")
	public String send1(ModelMap m1) {
		m1.put("name","abhi");
		m1.put("age", "21");
		return "modelmap.jsp";
	}
	@RequestMapping("/send2")
	public ModelAndView send2() {
		ModelAndView m=new ModelAndView();
		m.addObject("name", "pavan");
		m.setViewName("modelandview.jsp");
		return m;
	}
	
	
	
}
