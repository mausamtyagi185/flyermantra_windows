package com.admin.report.action;

import java.util.List;

import com.admin.device.bean.Device;
import com.admin.report.service.GetAndroidUserDetailsService;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class GetAndroidUserDetailsAction extends ActionSupport{
	
	private List<Device> deviceList;
	private List<Device> allDeviceList;
	private List<Device> androidUserList;
	private String postalCode;
	
	
	@Override
	public String execute() throws Exception {
		deviceList=new GetAndroidUserDetailsService().getAndroidUserDetails(deviceList);
		allDeviceList=new GetAndroidUserDetailsService().getAllAndroidUserDetails(allDeviceList);
		return super.execute();
	}

	public String getAndroidUserDetailsByPostalCode() {
		androidUserList=new GetAndroidUserDetailsService().getAndroidUserDetailsList(androidUserList,postalCode);
		return SUCCESS;
	}

	public List<Device> getDeviceList() {
		return deviceList;
	}


	public void setDeviceList(List<Device> deviceList) {
		this.deviceList = deviceList;
	}
   
	public List<Device> getAllDeviceList() {
		return allDeviceList;
	}

	public void setAllDeviceList(List<Device> allDeviceList) {
		this.allDeviceList = allDeviceList;
	}

	public List<Device> getAndroidUserList() {
		return androidUserList;
	}

	public void setAndroidUserList(List<Device> androidUserList) {
		this.androidUserList = androidUserList;
	}

	public String getPostalCode() {
		return postalCode;
	}


	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

}
