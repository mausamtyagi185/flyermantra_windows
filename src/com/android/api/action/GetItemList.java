package com.android.api.action;

import java.io.BufferedReader;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;

import com.admin.item.bean.Item;
import com.android.api.service.ItemListDbOperations;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class GetItemList extends ActionSupport implements ServletRequestAware 
{
	private List<Item> itemList;
	HttpServletRequest request;
	StringBuffer jb = new StringBuffer();
	  String line = null;


	@Override
	public String execute() throws Exception {
		
		BufferedReader reader = request.getReader();
	    while ((line = reader.readLine()) != null)
	      jb.append(line); 
	    System.out.println(jb);
		itemList=new ItemListDbOperations().getItem(jb);
		if(itemList.size()!=0)
		    System.out.println(itemList.get(0).getItemName());
	       return SUCCESS;
		
	}

	public List<Item> getItemList() {
		return itemList;
	}

	public void setItemList(List<Item> itemList) {
		this.itemList = itemList;
	}
	public void setServletRequest(HttpServletRequest httpServletRequest) {
	       this.request = httpServletRequest;
	    }
}
