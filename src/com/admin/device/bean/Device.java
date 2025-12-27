package com.admin.device.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;




@Entity
@Table(name="device")
public class Device {
	
	
	
	@Id
	@GeneratedValue
	@Column(name="Device_id")
private int device_id;
	
	

	@Column(name="reg_id")
private String reg_id;
	
	
	@Column(name="imei_no")
private String imei_no;
	
	
	@Column(name="email")
private String username;
	
	@Column(name="network")
private String network;
	
	
	@Column(name="cell_ID")
private String cell_ID;
	
	@Column(name="cell_lac")
private String cell_lac;
   
	
	@Column(name="PinCode")
private String PinCode;

public String getPinCode() {
		return PinCode;
	}
	public void setPinCode(String pinCode) {
		PinCode = pinCode;
	}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getNetwork() {
	return network;
}
public void setNetwork(String network) {
	this.network = network;
}
public String getCell_ID() {
	return cell_ID;
}
public void setCell_ID(String cell_ID) {
	this.cell_ID = cell_ID;
}
public String getCell_lac() {
	return cell_lac;
}
public void setCell_lac(String cell_lac) {
	this.cell_lac = cell_lac;
}

@Column(name="lat")
private String lat;


@Column(name="lng")
private String lng;


@Column(name="address")
private String address;


@Column(name="contactNo")
private String contactNo;


public String getContactNo() {
	return contactNo;
}
public void setContactNo(String contactNo) {
	this.contactNo = contactNo;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public int getDevice_id() {
	return device_id;
}
public void setDevice_id(int device_id) {
	this.device_id = device_id;
}
public String getReg_id() {
	return reg_id;
}
public void setReg_id(String reg_id) {
	this.reg_id = reg_id;
}
public String getImei_no() {
	return imei_no;
}
public void setImei_no(String imei_no) {
	this.imei_no = imei_no;
}

public String getLat() {
	return lat;
}
public void setLat(String lat) {
	this.lat = lat;
}
public String getLng() {
	return lng;
}
public void setLng(String lng) {
	this.lng = lng;
}


}
