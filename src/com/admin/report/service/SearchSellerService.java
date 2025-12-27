package com.admin.report.service;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.flyer.bean.Search;
import com.admin.item.bean.Item;
import com.admin.item.service.GetItemDetailService;
import com.admin.item.service.SearchItem;
import com.admin.report.bean.SellerSearch;
import com.admin.seller.bean.Seller;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class SearchSellerService{
    
static Logger log = Logger.getLogger(SearchSellerService.class.getName());
	
		Session session=null;
		Transaction tx = null;
		
		SessionFactory factory = HibernateUtil.getSessionFactory();
	
@SuppressWarnings("unchecked")
public List<Seller> getSellerDetail(List<Seller> sellerList,SellerSearch sellerSearch){
		
	        sellerList=new ArrayList<Seller>();
			
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	          
	            tx = session.beginTransaction();
	            
	             // get dynamic query on basis of Search fields
	              String query=dynamicSearch(sellerSearch);
	              
		          String hql = query; 
		          List<Seller> resultList = session.createQuery(hql).list();
		          
		          for ( Seller oldSeller : resultList ) {
		        	  
		        	  Seller newSeller=new Seller();
		        	  newSeller.setId(oldSeller.getId());
		              newSeller.setName(oldSeller.getName());
		              newSeller.setContactNo(oldSeller.getContactNo());
		              newSeller.setEmail(oldSeller.getEmail());
		              newSeller.setCompanyName(oldSeller.getCompanyName());
		              newSeller.setAddress(oldSeller.getAddress());
		              newSeller.setLandmark(oldSeller.getLandmark());
		              newSeller.setCity(oldSeller.getCity());
		              newSeller.setState(oldSeller.getState());
		              newSeller.setCountry(oldSeller.getCountry());
		              newSeller.setPostalCode(oldSeller.getPostalCode());
		              newSeller.setLatLong(oldSeller.getLatLong());
		              newSeller.setType(oldSeller.getType());
		              newSeller.setLogoUrl(oldSeller.getLogoUrl());
		              newSeller.setLogoPath(oldSeller.getLogoPath());
		              String startDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldSeller.getStartDate());
		        	  newSeller.setStartDate(startDate);
		              String endDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldSeller.getEndDate());
		              newSeller.setEndDate(endDate);
		              String regDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldSeller.getRegDate());
		              newSeller.setRegDate(regDate);
		              
		              sellerList.add(newSeller);
		          }
		          
				 tx.commit();
				   
		        }
		        catch (Exception e) {
		           log.error("[getSellerDetail] Exception:-  Unable to Create Seller List",e);
		           //e.printStackTrace(); 
		        }
	        finally
	        {
	        	factory.close();
	        	
	        }
		return sellerList;
	}
	
	
	public static String dynamicSearch(SellerSearch sellerSearch) throws ParseException{
		
		String query="Select S From Seller S where S.userType<>'1' ";   
        int i=0;
        
        Map<String,String> formData=new HashMap<String, String>();
        
        if(sellerSearch.getPostalCode()!=null && !sellerSearch.getPostalCode().trim().equals(""))
        formData.put("postalCode",sellerSearch.getPostalCode());
        if(sellerSearch.getType()!=null && !sellerSearch.getType().trim().equals(""))
        formData.put("type",sellerSearch.getType());
        if(sellerSearch.getSellerCategory()!=null && !sellerSearch.getSellerCategory().trim().equals("") && !sellerSearch.getSellerCategory().equals("all"))
        formData.put("sellerCategory",sellerSearch.getSellerCategory());
        if(sellerSearch.getStartDate()!=null && !sellerSearch.getStartDate().trim().equals("")){
      	  String startDate=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", sellerSearch.getStartDate());
      	  formData.put("startDate",startDate);
        }
        if(sellerSearch.getEndDate()!=null && !sellerSearch.getEndDate().trim().equals("")){
      	  String endDate=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", sellerSearch.getEndDate());
      	  formData.put("endDate",endDate);
        }
        if(formData.size()>0){
        query=query+" and ";
        
        for (String key : formData.keySet()){
        
        if(i==0){
      	  
        if(key.equalsIgnoreCase("postalCode"))
        	query=query+" S.postalCode='"+formData.get(key)+"'"; 
        else if(key.equalsIgnoreCase("type"))
            query=query+" S.type='"+formData.get(key)+"'"; 
        else if(key.equalsIgnoreCase("sellerCategory")){
        	if(formData.get(key).equalsIgnoreCase("Active"))
                query=query+" S.endDate>=CURRENT_DATE";
        	else if(formData.get(key).equalsIgnoreCase("Expired"))
            	query=query+" S.endDate<CURRENT_DATE";	
            }
        else if(key.equalsIgnoreCase("startDate"))
            query=query+" S.endDate>='"+formData.get(key)+"'";
        else if(key.equalsIgnoreCase("endDate"))
            query=query+" S.endDate<='"+formData.get(key)+"'";
        }else{
        	if(key.equalsIgnoreCase("postalCode"))
            	query=query+" and S.postalCode='"+formData.get(key)+"'"; 
            else if(key.equalsIgnoreCase("type"))
                query=query+" and S.type='"+formData.get(key)+"'"; 
            else if(key.equalsIgnoreCase("sellerCategory")){
            	if(formData.get(key).equalsIgnoreCase("Active"))
                    query=query+" and S.endDate>=CURRENT_DATE";
            	else if(formData.get(key).equalsIgnoreCase("Expired"))
                	query=query+" and S.endDate<CURRENT_DATE";	
                }
            else if(key.equalsIgnoreCase("startDate"))
                query=query+" and S.endDate>='"+formData.get(key)+"'";
            else if(key.equalsIgnoreCase("endDate"))
                query=query+" and S.endDate<='"+formData.get(key)+"'";
            }
        
        i++;
        
       }
        
      }
        
        
       return query;

	}
	
}
