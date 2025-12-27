package com.android.api.action;

import java.util.List;

import com.admin.flyer.bean.FlyerCategory;
import com.android.api.service.CategoryDbOperations;

import com.opensymphony.xwork2.ActionSupport;





public class GetCategories extends ActionSupport {
	private List<FlyerCategory> categoryList;
	
	@Override
	public String execute() throws Exception {
	categoryList=new CategoryDbOperations().getCategory();
	return super.execute();
	}

	public List<FlyerCategory> getCategoryList() {
		return categoryList;
	}

	public void setCategoryList(List<FlyerCategory> categoryList) {
		this.categoryList = categoryList;
	}
	
	
}
