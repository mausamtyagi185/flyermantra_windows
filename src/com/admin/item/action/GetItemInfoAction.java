package com.admin.item.action;

import java.util.List;


import com.admin.item.bean.Item;
import com.admin.item.service.GetItemInfoService;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;

public class GetItemInfoAction extends ActionSupport {
	
	private List<Item> itemInfoList;
	private int itemId;
	

	// =====decrypt i to item.id======
	private String i;
	public void setI(String i) {
		this.itemId=ChangeParam.decrypt(i);
	}
	// ================================
	
	
	public String getItemInfo(){
		itemInfoList=new GetItemInfoService().getItemInfoList(itemInfoList,itemId);
		return SUCCESS;
	}

	public List<Item> getItemInfoList() {
		return itemInfoList;
	}

	public void setItemInfoList(List<Item> itemInfoList) {
		this.itemInfoList = itemInfoList;
	}

	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}
	
	
}
