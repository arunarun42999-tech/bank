package com.bank.repositary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.bank.entity.BankEntity;


public interface BankRepositary extends JpaRepository <BankEntity,Integer>  {
	@Query(value="SELECT*FROM bankdb3.banktable WHERE ifsccode=?",nativeQuery=true)
	public String getifsc(String a);


}


