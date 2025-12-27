package com.user.action;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;

import com.admin.seller.bean.Seller;
import com.opensymphony.xwork2.ActionSupport;
import com.user.service.ChangePassword;
import com.user.service.RegisterUser;

public class ChangePasswordAction extends ActionSupport implements ServletRequestAware { 
	
	private HttpServletRequest servletRequest;
	 private boolean result;
	 Seller seller;
     String newPassword;
     
 	private String successResult=null;
    
	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}

	public Seller getSeller() {
		return seller;
	}

	public void setSeller(Seller seller) {
		this.seller = seller;
	}
	
	public String execute()
	   {
		String rootPath=servletRequest.getSession().getServletContext().getRealPath("/");
		result=new ChangePassword().updatePassword(seller,newPassword);
		if(result==true)
		{
			successResult="Password has been Changed !!!";
			return SUCCESS;
		}
		else
		{
			
			successResult="Error in Change Password !!!";
			return ERROR;
		}
		
		
	   }
	


	@Override
	public void setServletRequest(HttpServletRequest servletRequest) {
		this.servletRequest = servletRequest;
		
	}
	public String getSuccessResult() {
		return successResult;
	}

	public void setSuccessResult(String successResult) {
		this.successResult = successResult;
	}
	
	
}
