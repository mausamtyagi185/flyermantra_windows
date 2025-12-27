package com.admin.seller.action;


import java.util.List;

import com.admin.seller.bean.Payment;
import com.admin.seller.bean.Seller;
import com.admin.seller.service.GetSellerDetails;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;


@SuppressWarnings("serial")
public class GetSellerDetailsAction extends ActionSupport{
	
	private List<Seller> sellerDetailList;
	private List<Payment> sellerPaymentDetailList;
	private String contactNo,name;
	private int sellerId;
	
	//==========Decrypt si to sellerId=====================
	private String si;
	public void setSi(String si) {
		this.sellerId=ChangeParam.decrypt(si);
	}
	//=====================================================
	
	public int getSellerId() {
		return sellerId;
	}

	public void setSellerId(int sellerId) {
		this.sellerId = sellerId;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}
    
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Seller> getSellerDetailList() {
		return sellerDetailList;
	}

	public void setSellerDetailList(List<Seller> sellerDetailList) {
		this.sellerDetailList = sellerDetailList;
	}
    
	public List<Payment> getSellerPaymentDetailList() {
		return sellerPaymentDetailList;
	}

	public void setSellerPaymentDetailList(List<Payment> sellerPaymentDetailList) {
		this.sellerPaymentDetailList = sellerPaymentDetailList;
	}
	
	//========================Get seller Details==============================
	
	@Override
	public String execute() throws Exception {
		sellerDetailList=new GetSellerDetails().getSellerDetails(sellerDetailList);
		return super.execute();
	}
	
	

	public String getSellerDetailsById() {
		sellerDetailList=new GetSellerDetails().getSellerDetailById(sellerDetailList,sellerId);
		
		return SUCCESS;
	}
	
	
	public String getSellerDetailsByContactNo() {
		sellerDetailList=new GetSellerDetails().getSellerDetailsByContactNo(sellerDetailList,contactNo);
		return SUCCESS;
	}
	public String getSellerDetailsByName() {
		sellerDetailList=new GetSellerDetails().getSellerDetailsByName(sellerDetailList,name);
		return SUCCESS;
	}
	
   //========================Get seller Payment Details==============================

	public String getSellerPaymentDetailById() {
		sellerPaymentDetailList=new GetSellerDetails().getSellerPaymentDetailById(sellerPaymentDetailList,sellerId);
		return SUCCESS;
	}
    
   //===================================================================================
}
