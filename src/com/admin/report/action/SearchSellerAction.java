package com.admin.report.action;

import java.util.List;
import java.util.Map;

import com.admin.flyer.bean.Search;
import com.admin.item.bean.Item;
import com.admin.item.service.GetItemDetailService;
import com.admin.report.bean.SellerSearch;
import com.admin.report.service.SearchSellerService;
import com.admin.seller.bean.Seller;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class SearchSellerAction extends ActionSupport {
	private List<Seller> sellerList;
    private SellerSearch sellerSearch;
  
    @Override
	public String execute() throws Exception {
    	sellerList=new SearchSellerService().getSellerDetail(sellerList,sellerSearch);
		return super.execute();
	}
	public List<Seller> getSellerList() {
		return sellerList;
	}
    public void setSellerList(List<Seller> sellerList) {
		this.sellerList = sellerList;
	}
	public SellerSearch getSellerSearch() {
		return sellerSearch;
	}

	public void setSellerSearch(SellerSearch sellerSearch) {
		this.sellerSearch = sellerSearch;
	}
	
	
	
}
