package com.admin.promotion.action;

import java.util.List;

import com.admin.promotion.bean.Promotion;
import com.admin.promotion.service.GetPromotionInfoService;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class GetPromotionInfoAction extends ActionSupport {
	
	private List<Promotion> promotionInfoList;
	private int promotionId;
	
	private String pi;
	public void setPi(String pi) {
		this.promotionId = ChangeParam.decrypt(pi);
	}

	public String getPromotionInfo(){
		promotionInfoList=new GetPromotionInfoService().getPromotionInfoList(promotionInfoList,promotionId);
		return SUCCESS;
	}

	public List<Promotion> getPromotionInfoList() {
		return promotionInfoList;
	}

	public void setPromotionInfoList(List<Promotion> promotionInfoList) {
		this.promotionInfoList = promotionInfoList;
	}

	public int getPromotionId() {
		return promotionId;
	}

	public void setPromotionId(int promotionId) {
		this.promotionId = promotionId;
	}

	
}
