package com.admin.seller.action;

import com.admin.seller.bean.Seller;
import com.admin.seller.service.CheckDuplicateEmailService;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class CheckDuplicateEmailAction extends ActionSupport{
 
	private Seller seller;
	private int result;
	
	@Override
	public String execute() throws Exception {
		result=new CheckDuplicateEmailService().checkDuplicateEmail(seller);
		return super.execute();
	}
	
	
	public Seller getSeller() {
		return seller;
	}
	public void setSeller(Seller seller) {
		this.seller = seller;
	}
	public int getResult() {
		return result;
	}
	public void setResult(int result) {
		this.result = result;
	}
	
}
