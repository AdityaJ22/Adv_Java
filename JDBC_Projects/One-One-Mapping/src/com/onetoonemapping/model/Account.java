package com.onetoonemapping.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="account")
public class Account {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer accno;
	private String accname;
	private String acctype;
	
	public Account()
	{
		
	}
	
	
	public Account(String accname, String acctype) {
	
		this.accname = accname;
		this.acctype = acctype;
	}
	public Integer getAccno() {
		return accno;
	}
	public void setAccno(Integer accno) {
		this.accno = accno;
	}
	public String getAccname() {
		return accname;
	}
	public void setAccname(String accname) {
		this.accname = accname;
	}
	public String getAcctype() {
		return acctype;
	}
	public void setAcctype(String acctype) {
		this.acctype = acctype;
	}
	@Override
	public String toString() {
		return "Account [accno=" + accno + ", accname=" + accname + ", acctype=" + acctype + "]";
	}
	
	

}
