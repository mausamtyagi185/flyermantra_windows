package com.admin.seller.action;



import org.apache.struts2.interceptor.ServletRequestAware;

import javax.servlet.http.HttpServletRequest;

import com.admin.seller.bean.FileUploads;
import com.admin.seller.bean.Payment;
import com.admin.seller.bean.Seller;
import com.admin.seller.service.AddSeller;
import com.opensymphony.xwork2.ActionSupport;


@SuppressWarnings("serial")
public class RegisterSeller extends ActionSupport implements ServletRequestAware{
  
  private Seller seller; 
  private Payment payment; 
  private FileUploads fileUploads;
  boolean addresult=false;
  private HttpServletRequest request; 
  private String successResult=null;
  
public String execute()//(Admin) Add New Seller
   {
	String rootPath=request.getSession().getServletContext().getRealPath("/");
	addresult=new AddSeller().add(seller,payment,getFileUploads(),rootPath);
	if(addresult==true)
	return SUCCESS;
	else
	return ERROR;
	
   }

public String sellerRegister()  //(Seller) update info
{
	String rootPath=request.getSession().getServletContext().getRealPath("/");
	if(getFileUploads()!=null)
	addresult=new AddSeller().update(seller,payment,getFileUploads(),rootPath);
	if(addresult==true)
	{
		successResult="Registration information Updated Successfully !!!";
	return SUCCESS;
	}
	else
	{
		successResult="Error in Update Information !!!";
	return ERROR;
	
	}
	
}


public Seller getSeller() {
	return seller;
}


public void setSeller(Seller seller) {
	this.seller = seller;
}


public Payment getPayment() {
	return payment;
}


public void setPayment(Payment payment) {
	this.payment = payment;
}


public FileUploads getFileUploads() {
	return fileUploads;
}


public void setFileUploads(FileUploads fileUploads) {
	this.fileUploads = fileUploads;
}


@Override
public void setServletRequest(HttpServletRequest arg0) {
	this.request=arg0;
	
}
public String getSuccessResult() {
	return successResult;
}

public void setSuccessResult(String successResult) {
	this.successResult = successResult;
}


}