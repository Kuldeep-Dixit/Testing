package com.cg.caltest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.cg.service.CalculateService;

@SpringBootTest
public class CalTest {
	
	@Autowired
	private CalculateService service;
	
	@Test
	void addtest() {
		
		
		Assertions.assertEquals(10,service.CalSum(3, 7));

		
	}

}
