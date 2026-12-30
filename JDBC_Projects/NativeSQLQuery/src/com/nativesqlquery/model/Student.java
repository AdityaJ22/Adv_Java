package com.nativesqlquery.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="student")
public class Student {
	
	@Id
	private Integer sid;
	private String sname;
	private String sdiv;
	private Integer sstd;
	
	
	public Student()
	{
		
	}
	
	
	public Student(Integer sid,String sname, String sdiv, Integer sstd) {
		
		this.sid = sid;
		this.sname = sname;
		this.sdiv = sdiv;
		this.sstd = sstd;
	}
	public Integer getSid() {
		return sid;
	}
	public void setSid(Integer sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSdiv() {
		return sdiv;
	}
	public void setSdiv(String sdiv) {
		this.sdiv = sdiv;
	}
	public Integer getSstd() {
		return sstd;
	}
	public void setSstd(Integer sstd) {
		this.sstd = sstd;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sdiv=" + sdiv + ", sstd=" + sstd + "]";
	}
	
	
	

}
