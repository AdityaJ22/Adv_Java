package com.crud.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="user")
public class User {
	
	@Id
	@Column(name="uid")
	private Integer uId;
	@Column(name="uname")
	private String uName;
	@Column(name="uemail")
	private String uEmail;
	
	
	public User()
	{
		
	}
	
	public User(Integer uId, String uName, String uEmail) {
		this.uId = uId;
		this.uName = uName;
		this.uEmail = uEmail;
	}
	public Integer getuId() {
		return uId;
	}
	public void setuId(Integer uId) {
		this.uId = uId;
	}
	public String getuName() {
		return uName;
	}
	public void setuName(String uName) {
		this.uName = uName;
	}
	public String getuEmail() {
		return uEmail;
	}
	public void setuEmail(String uEmail) {
		this.uEmail = uEmail;
	}

	@Override
	public String toString() {
		return "User [uId=" + uId + ", uName=" + uName + ", uEmail=" + uEmail + "]";
	}
	
	

}
