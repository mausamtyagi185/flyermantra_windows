package com.admin.seller.bean;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="merchant")
public class Seller implements Serializable{
	
	//================All Fields===================
	@Id
	@GeneratedValue
	@Column(name="m_id")
	private int id;
	
	@Column(name="marchant_name")
	private String name ;
	
	@Column(name="marchant_contact_no")
	private String contactNo ;
	
	@Column(name="marchant_email")
	private String email ;
	
	@Column(name="marchant_company_name")
	private String companyName ;
	
	@Column(name="merchant_address")
	private String address;
	
	@Column(name="merchant_landmark")
	private String landmark;
	
	@Column(name="merchant_city")
	private String city;
	
	@Column(name="merchant_state")
	private String state;
	
	@Column(name="merchant_country")
	private String country;
	
	@Column(name="merchant_postal_code")
	private String postalCode;
	
	@Column(name="merchant_latLong")
	private String latLong;
	
	@Column(name="merchant_type")
	private String type;
	
	@Column(name="marchant_logo_url")
	private String logoUrl;
	
	@Column(name="marchant_logo_path")
	private String logoPath;
	
	@Column(name="marchant_start_date")
	private String startDate;
	
	@Column(name="marchant_end_date")
	private String endDate;
	
	@Column(name="marchant_registration_date")
	private String regDate;
	
	@Column(name="user_name")
	private String userName;
	
	@Column(name="password")
	private String userPassword;
	
	@Column(name="user_type")
	private String userType;
	
    //One to many mapping between seller and payment
	@OneToMany(mappedBy ="seller",cascade=CascadeType.ALL,fetch=FetchType.LAZY)
	private List<Payment> payment=new ArrayList<Payment>();


	//================All Setters and Getters===================
	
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


	public String getContactNo() {
		return contactNo;
	}


	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getCompanyName() {
		return companyName;
	}


	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getLandmark() {
		return landmark;
	}


	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public String getState() {
		return state;
	}


	public void setState(String state) {
		this.state = state;
	}


	public String getCountry() {
		return country;
	}


	public void setCountry(String country) {
		this.country = country;
	}


	public String getPostalCode() {
		return postalCode;
	}


	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}


	public String getLatLong() {
		return latLong;
	}


	public void setLatLong(String latLong) {
		this.latLong = latLong;
	}


	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public String getLogoUrl() {
		return logoUrl;
	}


	public void setLogoUrl(String logoUrl) {
		this.logoUrl = logoUrl;
	}


	public String getLogoPath() {
		return logoPath;
	}


	public void setLogoPath(String logoPath) {
		this.logoPath = logoPath;
	}


	public String getStartDate() {
		return startDate;
	}


	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}


	public String getEndDate() {
		return endDate;
	}


	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}


	public String getRegDate() {
		return regDate;
	}


	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}


	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}
   
	public String getUserPassword() {
		return userPassword;
	}


	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}


	public String getUserType() {
		return userType;
	}


	public void setUserType(String userType) {
		this.userType = userType;
	}


	public List<Payment> getPayment() {
		return payment;
	}


	public void setPayment(List<Payment> payment) {
		this.payment = payment;
	}
	
	
	
}
