package com.admin.item.action;

import java.util.List;
import java.util.Map;


import com.admin.item.bean.Item;
import com.admin.flyer.bean.Search;
import com.admin.flyer.service.GetFlyerDetailService;
import com.admin.item.service.GetItemDetailService;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class GetItemDetailAction extends ActionSupport {
	private List<Item> itemList;
	private List<Item> allItemList;
    private Search itemSearch;
    
  //===============Get Encrypted Id===========
    private Map<String,String> itemIdMap;
    public Map<String, String> getItemIdMap() {
		return itemIdMap;
	}
    public void setItemIdMap(Map<String, String> itemIdMap) {
		this.itemIdMap = itemIdMap;
	}
   //============================================
    
	@Override
	public String execute() throws Exception {
		itemList=new GetItemDetailService().getItemDetail(itemList,itemSearch);
		itemIdMap=new GetItemDetailService().getItemIdList(itemIdMap,itemSearch);
		return super.execute();
	}
	
	
	public String getAllItems() throws Exception {
		allItemList=new GetItemDetailService().getAllItemDetail(allItemList);
		return super.execute();
	}

	
	public String getAllSellerItems() throws Exception {
		allItemList=new GetItemDetailService().getAllSellerItemDetail(allItemList);
		return super.execute();
	}

	public List<Item> getItemList() {
		return itemList;
	}


	public void setItemList(List<Item> itemList) {
		this.itemList = itemList;
	}


	public List<Item> getAllItemList() {
		return allItemList;
	}


	public void setAllItemList(List<Item> allItemList) {
		this.allItemList = allItemList;
	}


	public Search getItemSearch() {
		return itemSearch;
	}


	public void setItemSearch(Search itemSearch) {
		this.itemSearch = itemSearch;
	}
	
}
