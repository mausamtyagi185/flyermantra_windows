package com.admin.flyer.action;

import java.util.List;

import com.admin.flyer.bean.Flyer;
import com.admin.flyer.service.GetFlyerInfoService;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;

public class GetFlyerInfoAction extends ActionSupport {
	
	private List<Flyer> flyerInfoList;
	private int flyerId;
	
	// ================decrypt flyer Id from fi to flyerId====================
	private String fi;
	public void setFi(String fi) {
		this.flyerId = ChangeParam.decrypt(fi);System.out.println("================="+this.flyerId);
	}
    //========================================================================
    
	public String getFlyerInfo(){
		flyerInfoList=new GetFlyerInfoService().getFlyerInfoList(flyerInfoList,flyerId);
		return SUCCESS;
	}
	
	
	public List<Flyer> getFlyerInfoList() {
		return flyerInfoList;
	}

	public void setFlyerInfoList(List<Flyer> flyerInfoList) {
		this.flyerInfoList = flyerInfoList;
	}

	public int getFlyerId() {
		return flyerId;
	}

	public void setFlyerId(int flyerId) {
		this.flyerId = flyerId;
	}

}
