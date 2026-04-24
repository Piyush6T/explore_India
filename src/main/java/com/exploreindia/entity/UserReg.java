package com.exploreindia.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Users")

public class UserReg {

	@Id
	@GeneratedValue
	@Column(name="uid")
	private int uid;
	
	@Column(name = "uname")
	private String uname;
	
	@Column(name = "email")
	private String email;
	
	@Column(name = "mob_no")
	private Long mob_no;
	
	@Column(name = "password")
	private String password;
	
	@Column(name = "is_blocked")
	private Boolean isBlocked = false;

	
	public Boolean isBlocked() {
		return isBlocked;
	}


	public void setBlocked(Boolean isBlocked) {
		this.isBlocked = isBlocked;
	}


	private String role = "admin";

	
	
	public UserReg() {
		super();
	}
	
	
	// Getter and Setter
	
	
	
	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getMob_no() {
		return mob_no;
	}

	public void setMob_no(Long mob_no) {
		this.mob_no = mob_no;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}


	// toString
	
	@Override
	public String toString() {
		return "User [uid=" + uid + ", uname=" + uname + ", email=" + email + ", mob_no=" + mob_no + ", password="
				+ password + ", role=" + role + "]";
	}
	
	
	
	
}
