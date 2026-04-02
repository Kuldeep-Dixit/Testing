package com.cg.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cg.service.CalculateService;

@RestController
@RequestMapping("/cal")
public class CalculatorController {
	
	@Autowired
	private CalculateService service;
	
	@GetMapping("/home")
	
	public String all() {
		return "This is cal home PAge";
	}
	
	@GetMapping("/sum")
	public String sum() {
		int sum=service.CalSum(5, 3);
		
		return "The sum is "+sum;
	}
	

}
