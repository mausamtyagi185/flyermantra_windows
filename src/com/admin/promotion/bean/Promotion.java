package com.admin.promotion.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity
@Table(name="promotion")
public class Promotion {
	@Id
	@GeneratedValue
	@Column(name="id")
	private int id;
	
	@Column(name="flyer_id")
	private int flyerId;
	
	@Column(name="title")
	private String title;
		
	@Column(name="message")
	private String msg;
		
	@Column(name="promo_url")
	private String url;
		
	@Column(name="path")
	private String path;
	
	@Column(name="updated_at")
	private String updatedAt;
	
public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}

public int getFlyerId() {
	return flyerId;
}
public void setFlyerId(int flyerId) {
	this.flyerId = flyerId;
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getMsg() {
	return msg;
}
public void setMsg(String msg) {
	this.msg = msg;
}

public String getUrl() {
	return url;
}
public void setUrl(String url) {
	this.url = url;
}
public String getUpdatedAt() {
	return updatedAt;
}
public void setUpdatedAt(String updatedAt) {
	this.updatedAt = updatedAt;
}


}
