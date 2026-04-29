package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Test {
	
	@RequestMapping("/save")
	public String Send(Model m) {
		m.addAttribute("name", "virat");
		m.addAttribute("sal", "1cr");
		return "result.jsp";
		
		
	}
	
	

}
