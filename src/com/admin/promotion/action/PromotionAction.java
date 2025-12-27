package com.admin.promotion.action;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;

import com.admin.flyer.bean.FileUploads;
import com.admin.flyer.bean.Flyer;
import com.admin.flyer.service.GetFlyerDetailService;
import com.admin.flyer.service.UploadFlyerService;
import com.admin.promotion.bean.Promotion;
import com.admin.promotion.bean.Search;
import com.admin.promotion.service.PromotionService;
import com.admin.promotion.service.UploadPromotionService;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class PromotionAction extends ActionSupport  implements ServletRequestAware{
	
	
	private Promotion promo;
	private FileUploads fileupload;
	private Search promotionSearch;
	private List<Promotion> promotionList;
	private HttpServletRequest request;
	
	//===============Get Encrypted Id===========
    private Map<Integer,String> promoIdMap;
    public Map<Integer, String> getPromoIdMap() {
		return promoIdMap;
	}
    public void setPromoIdMap(Map<Integer, String> promoIdMap) {
		this.promoIdMap = promoIdMap;
	}
   //============================================
	
	private String successResult=null;
	
	
	public String execute() throws Exception {
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		boolean result=new UploadPromotionService().uploadPromotionDetails(promo,getFileupload(),rootPath);
		if(result==true){
		successResult="Promotion Sent Successfully.";
		return SUCCESS;
		}
		else
		{
			successResult="Error in Sending Promotions.";
			return ERROR;
		}
		
	}
	
	public String getAllPromotion() throws Exception {
		
		promotionList=new PromotionService().getAllPromotionList(promotionList,promotionSearch);
		promoIdMap=new PromotionService().getPromoIdList(promoIdMap,promotionSearch);
		return SUCCESS;
	}
	
	public Promotion getPromo() {
		return promo;
	}
	public void setPromo(Promotion promo) {
		this.promo = promo;
	}
	public FileUploads getFileupload() {
		return fileupload;
	}
	public void setFileupload(FileUploads fileupload) {
		this.fileupload = fileupload;
	} 
	
	public Search getPromotionSearch() {
		return promotionSearch;
	}
	public void setPromotionSearch(Search promotionSearch) {
		this.promotionSearch = promotionSearch;
	}
	
	public List<Promotion> getPromotionList() {
		return promotionList;
	}

	public void setPromotionList(List<Promotion> promotionList) {
		this.promotionList = promotionList;
	}

	public String getSuccessResult() {
		return successResult;
	}

	public void setSuccessResult(String successResult) {
		this.successResult = successResult;
	}

	@Override
	public void setServletRequest(HttpServletRequest arg0) {
		this.request=arg0;
		
	}
}
