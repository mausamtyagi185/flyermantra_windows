package com.admin.promotion.service;

import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;

import com.admin.promotion.bean.Search;
import com.admin.util.ChangeDateFormat;

public class SearchPromotion {
	
public static String dynamicSearch(Search promotionSearch) throws ParseException{
		
		String query="Select P From Promotion P";   
        int i=0;
        
        Map<String,String> formData=new HashMap<String, String>();
        
        if(promotionSearch.getStartDate()!=null && !promotionSearch.getStartDate().trim().equals("")){
      	  String startDate=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", promotionSearch.getStartDate());
      	  formData.put("startDate",startDate);
        }
        if(promotionSearch.getEndDate()!=null && !promotionSearch.getEndDate().trim().equals("")){
      	  String endDate=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", promotionSearch.getEndDate());
      	  formData.put("endDate",endDate);
        }
        if(formData.size()>0){
        query=query+" where ";
        
        for (String key : formData.keySet()) {
        
        if(i==0){
      	  
        if(key.equalsIgnoreCase("startDate"))
            query=query+" P.updatedAt>='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("endDate"))
            query=query+" P.updatedAt<='"+formData.get(key)+"'";
        }else{
      	    if(key.equalsIgnoreCase("startDate"))
                query=query+" and P.updatedAt>='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("endDate"))
                query=query+" and P.updatedAt<='"+formData.get(key)+"'";  
        }
        
        i++;
        
       }
        
      }
        
        //set query in seeeion to display the same search result in update or delete action
        HttpSession session=ServletActionContext.getRequest().getSession(true);  
        session.setAttribute("query", query);
        
        
        return query;

	}

}
