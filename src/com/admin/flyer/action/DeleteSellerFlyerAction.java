package com.admin.flyer.action;


import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;


import com.admin.flyer.service.DeleteSellerFlyerService;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class DeleteSellerFlyerAction extends ActionSupport implements ServletRequestAware{

	private int merchantId;
	private int flyerId;
	private HttpServletRequest request; 
	
	//========Decrypt fi To flyerId=======
	private String fi;
	public void setFi(String fi) {
		this.flyerId = ChangeParam.decrypt(fi);
	}
	//====================================

	public String deleteSellerFlyer(){
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		merchantId=new DeleteSellerFlyerService().delete(flyerId,rootPath);
		return SUCCESS;
	}

	public int getMerchantId() {
		return merchantId;
	}

    public void setMerchantId(int merchantId) {
		this.merchantId = merchantId;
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
