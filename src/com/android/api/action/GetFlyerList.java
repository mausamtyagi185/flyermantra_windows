package com.android.api.action;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.StringBufferInputStream;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;


import com.admin.flyer.bean.Flyer;
import com.android.api.service.DeviceDbOperations;
import com.android.api.service.FlyerDbOperations;
import com.opensymphony.xwork2.ActionSupport;

public class GetFlyerList extends ActionSupport implements ServletRequestAware {
	private List<Flyer> flyerList;
	HttpServletRequest request;
	StringBuffer jb = new StringBuffer();
	  String line = null;

	@Override
	public String execute() throws Exception {
		
		BufferedReader reader = request.getReader();
		    while ((line = reader.readLine()) != null)
		      jb.append(line); 
		    System.out.println(jb);
		flyerList=new FlyerDbOperations().getFlyer(jb);
		if(flyerList.size()!=0)
		    System.out.println(flyerList.get(0).getFlyerName());
	       return SUCCESS;
	}

	public List<Flyer> getFlyerList() {
		return flyerList;
	}

	public void setFlyerList(List<Flyer> flyerList) {
		this.flyerList = flyerList;
	}


	 public void setServletRequest(HttpServletRequest httpServletRequest) {
	       this.request = httpServletRequest;
	    }
}
