package com.android.api.action;

import java.util.List;

import com.admin.seller.bean.Seller;
import com.android.api.service.SellerListDbOperations;
import com.opensymphony.xwork2.ActionSupport;


@SuppressWarnings("serial")
public class GetSellerDetails extends ActionSupport{

//private static final String SUCCESS = "success";
private List<Seller> sellerDetailList;
	
@Override
public String execute(){
	sellerDetailList=new SellerListDbOperations().getSellerDetails();
	return SUCCESS;
}

//===========Setter and Getters==================

public List<Seller> getSellerDetailList() {
	return sellerDetailList;
}

public void setSellerDetailList(List<Seller> sellerDetailList) {
	this.sellerDetailList = sellerDetailList;
}

}
