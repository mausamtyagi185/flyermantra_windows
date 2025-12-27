package com.admin.flyer.action;

import com.admin.flyer.bean.Flyer;
import com.admin.flyer.service.UpdateSellerFlyerService;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class UpdateSellerFlyerAction extends ActionSupport{
	private int merchantId;
	private Flyer flyer;
	
	public String updateSellerFlyer(){
		merchantId=new UpdateSellerFlyerService().updateFlyerInfo(flyer);
		return SUCCESS;
	}
	
	public int getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(int merchantId) {
		this.merchantId = merchantId;
	}

	public Flyer getFlyer() {
		return flyer;
	}

	public void setFlyer(Flyer flyer) {
		this.flyer = flyer;
	}
	
}
