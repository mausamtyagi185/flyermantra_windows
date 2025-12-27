package com.admin.flyer.action;

import java.util.List;

import com.admin.flyer.bean.Flyer;
import com.admin.flyer.service.UpdateFlyerService;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class UpdateFlyerAction extends ActionSupport{
	private List<Flyer> flyerDetailList;
	private Flyer flyer;
	
	public String updateFlyer(){
		flyerDetailList=new UpdateFlyerService().updateFlyerInfo(flyerDetailList,flyer);
		return SUCCESS;
	}
	
	
	public String getFlyerDetails(){
		flyerDetailList=new UpdateFlyerService().getFlyerDetailList(flyerDetailList,flyer);
		return SUCCESS;
	}
	
	public List<Flyer> getFlyerDetailList() {
		return flyerDetailList;
	}

	public void setFlyerDetailList(List<Flyer> flyerDetailList) {
		this.flyerDetailList = flyerDetailList;
	}

	public Flyer getFlyer() {
		return flyer;
	}

	public void setFlyer(Flyer flyer) {
		this.flyer = flyer;
	}
	

}
