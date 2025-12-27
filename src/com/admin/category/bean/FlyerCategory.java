package com.admin.category.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
                

@Entity
@Table(name="flyer_category") 
public class FlyerCategory {

	
	@Id
	@GeneratedValue
	@Column(name="category_id")
	private int id;
	
	@Column(name="category_name")
	private String name;
	
	@Column(name="flyer_id")
	private String flyer_id;
	
	
	public String getFlyer_id() {
		return flyer_id;
	}
	public void setFlyer_id(String flyer_id) {
		this.flyer_id = flyer_id;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
}
