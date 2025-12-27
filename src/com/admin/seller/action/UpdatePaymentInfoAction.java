package com.admin.seller.action;



import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts2.interceptor.ServletRequestAware;

import com.admin.seller.bean.Payment;
import com.admin.seller.bean.Seller;
import com.admin.seller.service.UpdatePaymentInfo;
import com.admin.util.ChangeDateFormat;
import com.opensymphony.xwork2.ActionSupport;
import com.user.util.UserList;


public class UpdatePaymentInfoAction extends ActionSupport implements ServletRequestAware{
	private Seller seller;
	private Payment payment;
	private HttpServletRequest request; 
	private String successResult=null;
	HttpSession newsession=null;
    private UserList user;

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

	@Override//[admin] Update Payment Info
	public String execute() throws Exception {
		boolean addresult=new UpdatePaymentInfo().updatePayment(seller,payment);	
		return super.execute();
	}
	
	public String paymentRequest()
	{
		
		 boolean result=new UpdatePaymentInfo().requestPayment(seller,payment);
		 newsession=request.getSession(false);
		 Seller newseller=(Seller)newsession.getAttribute("seller");
		 int userId=newseller.getId();
		 user=new UserList();
		 if(result==true)
			{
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
			successResult="Payment Request Sent Successfully !!!";
			
			 return SUCCESS;
			}
		   
		else
		{   successResult="Payment Request not Sent  !!!";
			return ERROR;
		}
		
		
	}
	public String getSuccessResult() {
		return successResult;
	}

	public void setSuccessResult(String successResult) {
		this.successResult = successResult;
	}
	@Override
	public void setServletRequest(HttpServletRequest arg0) {
		this.request=arg0;
		
	}
	public void setNewsession(HttpSession newsession) {
		this.newsession = newsession;
	}

}
