package com.admin.item.action;

import java.util.List;


import com.admin.item.bean.Item;
import com.admin.item.service.UpdateItemService;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class UpdateItemAction extends ActionSupport{
	private List<Item> itemDetailList;
	private Item item;
	
	public String updateItem(){
		itemDetailList=new UpdateItemService().updateItemInfo(itemDetailList,item);
		return SUCCESS;
	}

	public List<Item> getItemDetailList() {
		return itemDetailList;
	}

	public void setItemDetailList(List<Item> itemDetailList) {
		this.itemDetailList = itemDetailList;
	}

	public Item getItem() {
		return item;
	}

	public void setItem(Item item) {
		this.item = item;
	}
	
}
