package com.admin.flyer.action;


import java.util.List;
import java.util.Map;


import com.admin.flyer.bean.Flyer;
import com.admin.flyer.bean.Search;
import com.admin.flyer.service.GetFlyerDetailService;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class GetFlyerDetailAction extends ActionSupport {
	private List<Flyer> flyerList;
	private List<Flyer> allFlyerList;
    private Search flyerSearch;
    
    //===============Get Encrypted Id===========
    private Map<String,String> flyerIdMap;
    public Map<String, String> getFlyerIdMap() {
		return flyerIdMap;
	}
    public void setFlyerIdMap(Map<String, String> flyerIdMap) {
		this.flyerIdMap = flyerIdMap;
	}
   //============================================

	


	@Override
	public String execute() throws Exception {
		flyerList=new GetFlyerDetailService().getFlyerDetail(flyerList,flyerSearch);
		flyerIdMap=new GetFlyerDetailService().getFlyerIdList(flyerIdMap,flyerSearch);
		return super.execute();
	}
	
	
	public String getAllFlyers() throws Exception {
		allFlyerList=new GetFlyerDetailService().getAllFlyerDetail(allFlyerList);
		return super.execute();
	}
	
	public String getAllSellerFlyers() throws Exception {
		allFlyerList=new GetFlyerDetailService().getAllSellerFlyerDetail(allFlyerList);
		return super.execute();
	}
	
	
	public List<Flyer> getFlyerList() {
		return flyerList;
	}

	public void setFlyerList(List<Flyer> flyerList) {
		this.flyerList = flyerList;
	}

	
	public List<Flyer> getAllFlyerList() {
		return allFlyerList;
	}


	public void setAllFlyerList(List<Flyer> allFlyerList) {
		this.allFlyerList = allFlyerList;
	}


	public Search getFlyerSearch() {
		return flyerSearch;
	}


	public void setFlyerSearch(Search flyerSearch) {
		this.flyerSearch = flyerSearch;
	}



}
