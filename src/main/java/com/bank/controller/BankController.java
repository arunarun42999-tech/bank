package com.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.BankEntity;
import com.bank.service.BankService;

@RestController
@RequestMapping(value="/ban/api")
public class BankController {
	@Autowired
	BankService ms;
	@PostMapping(value="/postvalue")
	public String postAll(@RequestBody List<BankEntity>a) {
		return ms.postAll(a);
		
	}
	@GetMapping(value="/getifsc/{a}")
	public String getifsc(@PathVariable String a) {
		return ms.getifsc(a);
	}
	

}
