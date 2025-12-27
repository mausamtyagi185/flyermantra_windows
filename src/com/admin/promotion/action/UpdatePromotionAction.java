package com.admin.promotion.action;

import java.util.List;

import com.admin.promotion.bean.Promotion;
import com.admin.promotion.service.UpdatePromotionService;
import com.opensymphony.xwork2.ActionSupport;

public class UpdatePromotionAction extends ActionSupport{
	private List<Promotion> promotionDetailList;
	private Promotion promotion;
	
	public String updatePromotion(){
		promotionDetailList=new UpdatePromotionService().updatePromotionInfo(promotionDetailList,promotion);
		return SUCCESS;
	}

	public List<Promotion> getPromotionDetailList() {
		return promotionDetailList;
	}

	public void setPromotionDetailList(List<Promotion> promotionDetailList) {
		this.promotionDetailList = promotionDetailList;
	}

	public Promotion getPromotion() {
		return promotion;
	}

	public void setPromotion(Promotion promotion) {
		this.promotion = promotion;
	}

}
