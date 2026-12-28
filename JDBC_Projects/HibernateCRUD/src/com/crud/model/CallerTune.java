package com.crud.model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Version;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="callertune")
public class CallerTune {

	@Id
	@Column(name="cid")
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	Integer cId;
	@Column(name="cname")
	String cName;
	@Version
	Integer updateCount;
	
	//timestamp-1.creationtimestamp ,2.updationtimestamp
	@CreationTimestamp
	private LocalDateTime creationinfo;
	@UpdateTimestamp
	private LocalDateTime updationinfo;
	
	
	
	
	public CallerTune(Integer cId, String cName) {
		
		this.cId = cId;
		this.cName = cName;
	}
	
	public CallerTune( String cName) {

		this.cName = cName;
	}
	
	public CallerTune() {

	
	}
	
	public Integer getcId() {
		return cId;
	}
	public void setcId(Integer cId) {
		this.cId = cId;
	}
	public String getcName() {
		return cName;
	}
	public void setcName(String cName) {
		this.cName = cName;
	}

	public Integer getUpdateCount() {
		return updateCount;
	}

	public void setUpdateCount(Integer updateCount) {
		this.updateCount = updateCount;
	}

	public LocalDateTime getCreationinfo() {
		return creationinfo;
	}

	public void setCreationinfo(LocalDateTime creationinfo) {
		this.creationinfo = creationinfo;
	}

	public LocalDateTime getUpdationinfo() {
		return updationinfo;
	}

	public void setUpdationinfo(LocalDateTime updationinfo) {
		this.updationinfo = updationinfo;
	}

	@Override
	public String toString() {
		return "CallerTune [cId=" + cId + ", cName=" + cName + ", updateCount=" + updateCount + ", creationinfo="
				+ creationinfo + ", updationinfo=" + updationinfo + "]";
	}

	

	
	
}
