package com.admin.flyer.service;

import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;

import com.admin.flyer.bean.Search;
import com.admin.util.ChangeDateFormat;

public class SearchFlyer{
	
public static String dynamicSearch(Search flyerSearch) throws ParseException{
		
		String query="Select F From Flyer F";   
        int i=0;
        
        Map<String,String> formData=new HashMap<String, String>();
        
        if(flyerSearch.getMerchantId()!=0)
        formData.put("merchantId",""+flyerSearch.getMerchantId());
        if(flyerSearch.getMerchantName()!=null && !flyerSearch.getMerchantName().trim().equals(""))
        formData.put("merchantName",flyerSearch.getMerchantName());
        if(flyerSearch.getType()!=null && !flyerSearch.getType().trim().equals("") && !flyerSearch.getType().equals("all"))
        formData.put("type",flyerSearch.getType());
        if(flyerSearch.getFlyerId()!=0)
        formData.put("flyerId",""+flyerSearch.getFlyerId());
        if(flyerSearch.getFlyerName()!=null && !flyerSearch.getFlyerName().trim().equals(""))
        formData.put("flyerName",flyerSearch.getFlyerName());
        if(flyerSearch.getCategoryName()!=null && !flyerSearch.getCategoryName().trim().equals("") && !flyerSearch.getCategoryName().equals("all"))
        formData.put("categoryName",flyerSearch.getCategoryName());
        if(flyerSearch.getValidFrom()!=null && !flyerSearch.getValidFrom().trim().equals("")){
      	  String validFrom=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", flyerSearch.getValidFrom());
      	  formData.put("validFrom",validFrom);
        }
        if(flyerSearch.getValidTo()!=null && !flyerSearch.getValidTo().trim().equals("")){
      	  String validTo=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", flyerSearch.getValidTo());
      	  formData.put("validTo",validTo);
        }
        if(formData.size()>0){
        query=query+",Seller S where F.merchantId=S.id and ";
        
        for (String key : formData.keySet()) {
        
        if(i==0){
      	  
        if(key.equalsIgnoreCase("merchantId"))
            query=query+" S.id="+Integer.parseInt(formData.get(key));
        else if(key.equalsIgnoreCase("merchantName"))
            query=query+" S.name='"+formData.get(key)+"'"; 
        else if(key.equalsIgnoreCase("type")){
        	if(formData.get(key).equalsIgnoreCase("Active"))
                query=query+" F.validTo>=CURRENT_DATE";
        	else if(formData.get(key).equalsIgnoreCase("Expired"))
            	query=query+" F.validTo<CURRENT_DATE";	
            }
        else if(key.equalsIgnoreCase("flyerId"))
            query=query+" F.flyerId="+Integer.parseInt(formData.get(key));
        else if(key.equalsIgnoreCase("flyerName"))
            query=query+" F.flyerName='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("categoryName"))
            query=query+" F.categoryName='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("validFrom"))
            query=query+" F.validTo>='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("validTo"))
            query=query+" F.validTo<='"+formData.get(key)+"'";
        }else{
      	  if(key.equalsIgnoreCase("merchantId"))
                query=query+" and S.id="+Integer.parseInt(formData.get(key));
            else if(key.equalsIgnoreCase("merchantName"))
                query=query+" and S.name='"+formData.get(key)+"'"; 
            else if(key.equalsIgnoreCase("type")){
            	if(formData.get(key).equalsIgnoreCase("Active"))
                    query=query+" and F.validTo>=CURRENT_DATE";
            	else if(formData.get(key).equalsIgnoreCase("Expired"))
                	query=query+" and F.validTo<CURRENT_DATE";	
                }
            else if(key.equalsIgnoreCase("flyerId"))
                query=query+" and F.flyerId="+Integer.parseInt(formData.get(key));
            else if(key.equalsIgnoreCase("flyerName"))
                query=query+" and F.flyerName='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("categoryName"))
                query=query+" and F.categoryName='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("validFrom"))
                query=query+" and F.validTo>='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("validTo"))
                query=query+" and F.validTo<='"+formData.get(key)+"'";  
        }
        
        i++;
        
       }
        
      }
        
        //set query in seeeion to display the same search result in update or delete action
        HttpSession session=ServletActionContext.getRequest().getSession(true);  
        session.setAttribute("flyerQuery", query);
        
        return query;

	}
	
}
