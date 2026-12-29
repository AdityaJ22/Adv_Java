package com.hql.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.Table;

@Entity
@Table(name = "employee")
@NamedNativeQuery(name="select_employee",query="select * from EMPLOYEE where empid=:id")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer empid;
	private String empname;
	private Double empsalary;
	
	
	
	public Employee()
	{
		
	}
//	public Employee(String empname)
//	{
//		this.empname=empname;
//		
//	}
//	
//	public Employee(String empname, Double empsalary) {
//		this.empname = empname;
//		this.empsalary = empsalary;
//	}
	public Integer getEmpid() {
		return empid;
	}
	public void setEmpid(Integer empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public Double getEmpsalary() {
		return empsalary;
	}
	public void setEmpsalary(Double empsalary) {
		this.empsalary = empsalary;
	}

	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empname=" + empname + "]";
	}
	
	
	
	
	

}
