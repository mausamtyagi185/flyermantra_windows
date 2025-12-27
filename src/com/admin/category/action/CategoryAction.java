package com.admin.category.action;


import java.util.List;

import com.admin.category.bean.Category;
import com.admin.category.service.CategoryService;
import com.admin.util.ChangeParam;
import com.opensymphony.xwork2.ActionSupport;

public class CategoryAction extends ActionSupport {
	private Category category;
	private List<Category> categoryList;
	private int id;
	
	//=========== Decrypt ci To id================
	private String ci;
	public void setCi(String ci) {
		this.id = ChangeParam.decrypt(ci);
	}
	//============================================
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public List<Category> getCategoryList() {
		return categoryList;
	}

	public void setCategoryList(List<Category> categoryList) {
		this.categoryList = categoryList;
	}
	public String getCategories() {
		
		categoryList=new CategoryService().getCategoryList(categoryList, category);
		
		return SUCCESS;
	}
    public String addCategory() {
		
		boolean result=new CategoryService().addNewCategory(category);
		
		return SUCCESS;
	}
    
    public String deleteCategory() {
		
		boolean result=new CategoryService().deleteOldCategory(id);
		
		return SUCCESS;
	}
    
	
}
