package com.leveltwocache.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Table(name = "bike")
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
public class Bike {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer bid;
	private String bname;
	private String bcompany;
	
	public Bike()
	{
		
	}
	
	
	public Bike(String bname, String bcompany) {
		
		this.bname = bname;
		this.bcompany = bcompany;
	}
	public Integer getBid() {
		return bid;
	}
	public void setBid(Integer bid) {
		this.bid = bid;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public String getBcompany() {
		return bcompany;
	}
	public void setBcompany(String bcompany) {
		this.bcompany = bcompany;
	}
	@Override
	public String toString() {
		return "Bike [bid=" + bid + ", bname=" + bname + ", bcompany=" + bcompany + "]";
	}
	
	

}
