package com.admin.item.action;



import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;


import com.admin.item.bean.Item;
import com.admin.item.service.ItemDbOperation;
import com.admin.item.service.ItemServices;
import com.opensymphony.xwork2.ActionSupport;


@SuppressWarnings("serial")
public class SaveItemAction extends ActionSupport implements ServletRequestAware{
	Item item;
	HttpServletRequest request=null;
	List<Item> itemDetailsList;
	

	@Override
	public String execute() throws Exception {
		if(item.getWidth()!=0 && item.getHeight()!=0){
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		boolean saveresult=new ItemServices().saveItem(item,rootPath);
		}
		System.out.println(item);
		itemDetailsList=new ItemDbOperation().getItemDetails(itemDetailsList, item);
		return super.execute();
	}

	
	
	public String deleteCroppedItem(){
		if(item.getWidth()!=0 && item.getHeight()!=0){
		boolean deleteresult=new ItemServices().deleteItem(item);
		}
		itemDetailsList=new ItemDbOperation().getItemDetails(itemDetailsList, item);
		return SUCCESS;
	}
	
	public Item getItem() {
		return item;
	}


	public void setItem(Item item) {
		this.item = item;
	}

	public List<Item> getItemDetailsList() {
		return itemDetailsList;
	}


	public void setItemDetailsList(List<Item> itemDetailsList) {
		this.itemDetailsList = itemDetailsList;
	}

	
	@Override
	public void setServletRequest(HttpServletRequest arg0) {
		this.request=arg0;
		
	}
	
}
