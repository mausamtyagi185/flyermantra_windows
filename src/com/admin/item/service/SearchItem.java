package com.admin.item.service;



import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;

import com.admin.flyer.bean.Search;
import com.admin.util.ChangeDateFormat;

public class SearchItem{
	
	public static String dynamicSearch(Search itemSearch) throws ParseException{
		
		String query="Select I From Item I";   
        int i=0;
        
        Map<String,String> formData=new HashMap<String, String>();
        
        if(itemSearch.getMerchantId()!=0)
        formData.put("merchantId",""+itemSearch.getMerchantId());
        if(itemSearch.getMerchantName()!=null && !itemSearch.getMerchantName().trim().equals(""))
        formData.put("merchantName",itemSearch.getMerchantName());
        if(itemSearch.getType()!=null && !itemSearch.getType().trim().equals("") && !itemSearch.getType().equals("all"))
        formData.put("type",itemSearch.getType());
        if(itemSearch.getFlyerId()!=0)
        formData.put("flyerId",""+itemSearch.getFlyerId());
        if(itemSearch.getFlyerName()!=null && !itemSearch.getFlyerName().trim().equals(""))
        formData.put("flyerName",itemSearch.getFlyerName());
        if(itemSearch.getItemName()!=null && !itemSearch.getItemName().trim().equals(""))
        formData.put("itemName",itemSearch.getItemName());
        if(itemSearch.getBrand()!=null && !itemSearch.getBrand().trim().equals(""))
        formData.put("brand",""+itemSearch.getBrand());
        if(itemSearch.getPriceFrom()!=0)
        formData.put("priceFrom",""+itemSearch.getPriceFrom());
        if(itemSearch.getPriceTo()!=0)
        formData.put("priceTo",""+itemSearch.getPriceTo());
        if(itemSearch.getDiscountFrom()!=0)
        formData.put("discountFrom",""+itemSearch.getDiscountFrom());
        if(itemSearch.getDiscountTo()!=0)
        formData.put("discountTo",""+itemSearch.getDiscountTo());
        if(itemSearch.getCategoryName()!=null && !itemSearch.getCategoryName().trim().equals("") && !itemSearch.getCategoryName().equals("all"))
        formData.put("categoryName",itemSearch.getCategoryName());
        if(itemSearch.getValidFrom()!=null && !itemSearch.getValidFrom().trim().equals("")){
      	  String validFrom=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", itemSearch.getValidFrom());
      	  formData.put("validFrom",validFrom);
        }
        if(itemSearch.getValidTo()!=null && !itemSearch.getValidTo().trim().equals("")){
      	  String validTo=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", itemSearch.getValidTo());
      	  formData.put("validTo",validTo);
        }
        if(formData.size()>0){
        query=query+",Flyer F,Seller S where F.merchantId=S.id and F.flyerId=I.flyerId and ";
        
        for (String key : formData.keySet()) {
        
        if(i==0){
      	  
        if(key.equalsIgnoreCase("merchantId"))
            query=query+" S.id="+Integer.parseInt(formData.get(key));
        else if(key.equalsIgnoreCase("merchantName"))
            query=query+" S.name='"+formData.get(key)+"'"; 
        else if(key.equalsIgnoreCase("type")){
        	if(formData.get(key).equalsIgnoreCase("Active"))
                query=query+" I.validTo>=CURRENT_DATE";
        	else if(formData.get(key).equalsIgnoreCase("Expired"))
            	query=query+" I.validTo<CURRENT_DATE";	
            }
        else if(key.equalsIgnoreCase("flyerId"))
            query=query+" F.flyerId="+Integer.parseInt(formData.get(key));
        else if(key.equalsIgnoreCase("flyerName"))
            query=query+" F.flyerName='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("itemName"))
            query=query+" I.itemName='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("brand"))
            query=query+" I.brand='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("priceFrom"))
            query=query+" I.price>="+Integer.parseInt(formData.get(key));
        else if(key.equalsIgnoreCase("priceTo"))
            query=query+" I.price<="+Integer.parseInt(formData.get(key));
        else if(key.equalsIgnoreCase("discountFrom"))
            query=query+" I.discount>="+Integer.parseInt(formData.get(key));
        else if(key.equalsIgnoreCase("discountTo"))
            query=query+" I.discount<="+Integer.parseInt(formData.get(key));
        else if(key.equalsIgnoreCase("categoryName"))
            query=query+" I.categoryName='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("validFrom"))
            query=query+" I.validTo>='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("validTo"))
            query=query+" I.validTo<='"+formData.get(key)+"'";
        }else{
      	  if(key.equalsIgnoreCase("merchantId"))
                query=query+" and S.id="+Integer.parseInt(formData.get(key));
            else if(key.equalsIgnoreCase("merchantName"))
                query=query+" and S.name='"+formData.get(key)+"'"; 
            else if(key.equalsIgnoreCase("type")){
            	if(formData.get(key).equalsIgnoreCase("Active"))
                    query=query+" and I.validTo>=CURRENT_DATE";
            	else if(formData.get(key).equalsIgnoreCase("Expired"))
                	query=query+" and I.validTo<CURRENT_DATE";	
                }
            else if(key.equalsIgnoreCase("flyerId"))
                query=query+" and F.flyerId="+Integer.parseInt(formData.get(key));
            else if(key.equalsIgnoreCase("flyerName"))
                query=query+" and F.flyerName='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("itemName"))
                query=query+" and I.itemName='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("brand"))
                query=query+" and I.brand='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("priceFrom"))
                query=query+" and I.price>="+Integer.parseInt(formData.get(key));
            else if(key.equalsIgnoreCase("priceTo"))
                query=query+" and I.price<="+Integer.parseInt(formData.get(key));
            else if(key.equalsIgnoreCase("discountFrom"))
                query=query+" and I.discount>="+Integer.parseInt(formData.get(key));
            else if(key.equalsIgnoreCase("discountTo"))
                query=query+" and I.discount<="+Integer.parseInt(formData.get(key));
            else if(key.equalsIgnoreCase("categoryName"))
                query=query+" and I.categoryName='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("validFrom"))
                query=query+" and I.validTo>='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("validTo"))
                query=query+" and I.validTo<='"+formData.get(key)+"'";  
        }
        
        i++;
        
       }
        
      }
        
        //set query in seeeion to display the same search result in update or delete action
        HttpSession session=ServletActionContext.getRequest().getSession(true);  
        session.setAttribute("itemQuery", query);
        return query;

	}
	
}
