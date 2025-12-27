package com.admin.seller.action;



import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

import com.admin.seller.bean.FileUploads;
import com.admin.seller.bean.Seller;
import com.admin.seller.service.UpdateInfo;
import com.admin.util.ChangeDateFormat;
import com.opensymphony.xwork2.ActionSupport;
import com.user.util.UserList;


public class UpdateSellerInfo extends ActionSupport implements ServletRequestAware{
    Seller seller;
    private HttpServletRequest request; 
    
    private FileUploads fileUploads;
    private String successResult=null;
    private UserList user;
	public Seller getSeller() {
		return seller;
	}

	public void setSeller(Seller seller) {
		this.seller = seller;
	}

	
	   HttpSession newsession=null;
	
	public String execute()
	   {
		
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		if(getFileUploads()!=null){
		boolean addresult=new UpdateInfo().update(seller,getFileUploads(),rootPath);
		}else{
		boolean addresult=new UpdateInfo().update(seller);	
		}
		return SUCCESS;
		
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
	public String updateSellerDetail()
	{  
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		 newsession=request.getSession(false);
		 Seller newseller=(Seller)newsession.getAttribute("seller");
		 int userId=newseller.getId();
		
		 
		 
		 
		
		
		
		
		if(getFileUploads()!=null){
			
			boolean addresult=new UpdateInfo().updateSeller(seller,getFileUploads(),rootPath);
			
			
		}
		else{
		
			boolean addresult=new UpdateInfo().update(seller);	
			
			
			}
		 user=new UserList();
		 try{
		 newseller= user.getUserByID(userId);
		 String newStartDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss","MM/dd/yyyy", newseller.getStartDate());
		 newseller.setStartDate(newStartDate);
		    String newEndDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss","MM/dd/yyyy", newseller.getEndDate());
		    newseller.setEndDate(newEndDate);	 
		 }
		 catch(Exception e)
		 {
			 
		 }
		 newsession.setAttribute("seller", newseller);
	
		
		
		successResult="Registration information Updated Successfully !!!";	
		return SUCCESS;
		
	}
	public String getSuccessResult() {
		return successResult;
	}

	public void setSuccessResult(String successResult) {
		this.successResult = successResult;
	}
	public void setNewsession(HttpSession newsession) {
		this.newsession = newsession;
	}

}
