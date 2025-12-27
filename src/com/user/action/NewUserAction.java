package com.user.action;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;


import com.admin.seller.bean.Seller;
import com.opensymphony.xwork2.ActionSupport;

import com.user.service.RegisterUser;

public class NewUserAction extends ActionSupport implements ServletRequestAware {
	Seller seller;
	boolean addresult=false;
	  private HttpServletRequest request;
	
	  
	public Seller getSeller() {
		return seller;
	}
	public void setSeller(Seller seller) {
		this.seller = seller;
	}
	public String execute()
	   {
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		addresult=new RegisterUser().register(seller);
		if(addresult==true)
		return SUCCESS;
		else
		return ERROR;
		
	   }
	@Override
	public void setServletRequest(HttpServletRequest arg0) {
		this.request=arg0;
		
	}

}
