package com.admin.report.action;

import java.util.List;

import com.admin.report.service.GetSellerPaymentReportDetailService;
import com.admin.seller.bean.Payment;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class GetSellerPaymentReportAction extends ActionSupport{
	
	private List<Payment> sellerPaymentDetailList;
	private int sellerId;
	private long totalAmount;
	private String status,startDate,endDate;
	
	public String getSellerPaymentById() {
		sellerPaymentDetailList=new GetSellerPaymentReportDetailService().getSellerPaymentDetailById(sellerPaymentDetailList,sellerId);
		totalAmount=new GetSellerPaymentReportDetailService().getTotalPaymentAmountById(totalAmount,sellerId);
		return SUCCESS;
	}
	
	public String getSellerPaymentByStatus() {
		sellerPaymentDetailList=new GetSellerPaymentReportDetailService().getSellerPaymentDetailByStatus(sellerPaymentDetailList,status);
		totalAmount=new GetSellerPaymentReportDetailService().getTotalPaymentAmountByStatus(totalAmount,status);
		return SUCCESS;
	}
	public String getSellerPaymentByPaymentDate() {
		sellerPaymentDetailList=new GetSellerPaymentReportDetailService().getSellerPaymentDetailByPaymentDate(sellerPaymentDetailList,startDate,endDate);
		totalAmount=new GetSellerPaymentReportDetailService().getTotalPaymentAmountByPaymentDate(totalAmount,startDate,endDate);
		return SUCCESS;
	}
	
	// Seller Module Payment Report
		public String getPaymentDetail()
		{
			sellerPaymentDetailList=new GetSellerPaymentReportDetailService().getSellerPaymentDetail();
			
			return SUCCESS;
		}
	public List<Payment> getSellerPaymentDetailList() {
		return sellerPaymentDetailList;
	}
  
	
	public void setSellerPaymentDetailList(List<Payment> sellerPaymentDetailList) {
		this.sellerPaymentDetailList = sellerPaymentDetailList;
	}

	public int getSellerId() {
		return sellerId;
	}

	public void setSellerId(int sellerId) {
		this.sellerId = sellerId;
	}

	public long getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(long totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
    

}
