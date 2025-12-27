package com.admin.flyer.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;

import com.admin.flyer.bean.Flyer;
import com.admin.flyer.service.DeleteFlyerService;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;

public class DeleteFlyerAction extends ActionSupport implements ServletRequestAware{

	private List<Flyer> flyerDetailList;
	private int flyerId;
	private HttpServletRequest request; 
	
	//=======Decrypt fi To flyerId=======
	private String fi;
	public void setFi(String fi) {
		this.flyerId = ChangeParam.decrypt(fi);
	}
	//===================================

	public String deleteFlyer(){
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		flyerDetailList=new DeleteFlyerService().delete(flyerDetailList,flyerId,rootPath);
		return SUCCESS;
	}

	public List<Flyer> getFlyerDetailList() {
		return flyerDetailList;
	}

	public void setFlyerDetailList(List<Flyer> flyerDetailList) {
		this.flyerDetailList = flyerDetailList;
	}

	public int getFlyerId() {
		return flyerId;
	}

	public void setFlyerId(int flyerId) {
		this.flyerId = flyerId;
	}
    
	@Override
	public void setServletRequest(HttpServletRequest arg0) {
		this.request=arg0;
		
	}
}
