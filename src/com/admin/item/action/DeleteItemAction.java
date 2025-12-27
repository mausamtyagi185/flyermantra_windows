package com.admin.item.action;

import java.util.List;

import com.admin.item.bean.Item;
import com.admin.item.service.DeleteItemService;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class DeleteItemAction extends ActionSupport{

	private List<Item> itemDetailList;
	private int itemId;
	
	//=======Decrypt i To itemId======
	private String i;
	public void setI(String i) {
		this.itemId = ChangeParam.decrypt(i);
	}
	//=================================
	
	public String deleteItem(){
		itemDetailList=new DeleteItemService().delete(itemDetailList,itemId);
		return SUCCESS;
	}

	public List<Item> getItemDetailList() {
		return itemDetailList;
	}

	public void setItemDetailList(List<Item> itemDetailList) {
		this.itemDetailList = itemDetailList;
	}

	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

}
