package com.admin.report.action;

import java.util.List;

import com.admin.report.service.GetSellerReportService;
import com.admin.seller.bean.Seller;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class GetSellerReportAction extends ActionSupport{
	
	private List<Seller> sellerDetailList;
	private List<Seller> allSellerDetailList;
	
	@Override
	public String execute() throws Exception {
		sellerDetailList=new GetSellerReportService().getSellerDetails(sellerDetailList);
		allSellerDetailList=new GetSellerReportService().getAllSellerDetails(allSellerDetailList);
		return super.execute();
	}

	public List<Seller> getSellerDetailList() {
		return sellerDetailList;
	}

	public void setSellerDetailList(List<Seller> sellerDetailList) {
		this.sellerDetailList = sellerDetailList;
	}

	public List<Seller> getAllSellerDetailList() {
		return allSellerDetailList;
	}

	public void setAllSellerDetailList(List<Seller> allSellerDetailList) {
		this.allSellerDetailList = allSellerDetailList;
	}
	
}
