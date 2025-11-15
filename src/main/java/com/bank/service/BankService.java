package com.bank.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.dao.BankDao;
import com.bank.entity.BankEntity;

@Service
public class BankService {
	@Autowired
	BankDao md;
	public String postAll(List<BankEntity> a) {
		return md.postAll(a);
	}
	public String getifsc(String a) {
		return md.getifsc(a);
	}

}
