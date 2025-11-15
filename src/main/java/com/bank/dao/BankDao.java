package com.bank.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.bank.entity.BankEntity;
import com.bank.repositary.BankRepositary;
@Repository

public class BankDao {
@Autowired
BankRepositary mr;

	public String postAll(List<BankEntity> a) {
		mr.saveAll(a);
		return "saved succesfully";
	}
	public String getifsc(String a) {
		return mr.getifsc(a);
		
	}

}
