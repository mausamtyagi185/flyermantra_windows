package com.admin.promotion.action;

import java.util.List;

import com.admin.promotion.bean.Promotion;
import com.admin.promotion.service.DeletePromotionService;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;

public class DeletePromotionAction extends ActionSupport{

	private List<Promotion> promotionDetailList;
	private int promotionId;
	
	//====Decrypt pi to promotionId======
	private String pi;
	public void setPi(String pi) {
		this.promotionId = ChangeParam.decrypt(pi);
	}
	//===================================

	public String deletePromotion(){
		promotionDetailList=new DeletePromotionService().delete(promotionDetailList,promotionId);
		return SUCCESS;
	}

	public List<Promotion> getPromotionDetailList() {
		return promotionDetailList;
	}

	public void setPromotionDetailList(List<Promotion> promotionDetailList) {
		this.promotionDetailList = promotionDetailList;
	}

	public int getPromotionId() {
		return promotionId;
	}

	public void setPromotionId(int promotionId) {
		this.promotionId = promotionId;
	}

	
}
