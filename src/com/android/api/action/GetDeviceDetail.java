package com.android.api.action;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.StringBufferInputStream;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;
import org.json.simple.JSONObject;

import com.admin.device.bean.Device;
import com.admin.promotion.bean.Promotion;
import com.android.api.service.DeviceDbOperations;
import com.android.api.service.ItemListDbOperations;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class GetDeviceDetail extends ActionSupport implements ServletRequestAware{

	final String SUCCESS="success";
	final String ERROR="error";
	HttpServletRequest request;

	  private InputStream inputStream;

	
	 public InputStream getInputStream() {
		return inputStream;
	}
	public void setInputStream(InputStream inputStream) {
		this.inputStream = inputStream;
	}

	StringBuffer jb = new StringBuffer();
	  String line = null;
	
	
	Device device;
     
	@Override
	public String execute() throws Exception {
		
		BufferedReader reader = request.getReader();
		    while ((line = reader.readLine()) != null)
		      {jb.append(line); }
	
		    if(jb.length()!=0)
			{
	    new DeviceDbOperations().getDetail(jb);
	    inputStream = new StringBufferInputStream(
	    	      "success");   
		return SUCCESS;
		}
		else
		{
			 inputStream = new StringBufferInputStream(
		    	      "error");   
			return ERROR;
		}
	}
	public Device getDevice() {
		return device;
	}
	public void setDevice(Device device) {
		this.device = device;
	}
	
	 public void setServletRequest(HttpServletRequest httpServletRequest) {
	        System.out.println("inside setServletRequest");
	       this.request = httpServletRequest;
	    }


}
