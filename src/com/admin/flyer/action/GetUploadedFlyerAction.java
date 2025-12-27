package com.admin.flyer.action;

import com.admin.flyer.bean.Flyer;
import com.admin.flyer.service.GetFlyerDetailService;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class GetUploadedFlyerAction extends ActionSupport{

	private Flyer flyer;
	
	@Override
	public String execute() throws Exception {
		flyer=new GetFlyerDetailService().getUploadedFlyer(flyer);
		return SUCCESS;
	}

	public Flyer getFlyer() {
		return flyer;
	}
    public void setFlyer(Flyer flyer) {
		this.flyer = flyer;
	}
	
}
