package com.user.action;


import java.util.Map;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.interceptor.ServletResponseAware;
import org.apache.struts2.interceptor.SessionAware;

import com.user.service.UserLogin;
import com.admin.seller.bean.Seller;
import com.admin.util.ChangeDateFormat;
import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class LoginAction extends ActionSupport implements SessionAware,ServletResponseAware{
	
	private HttpServletResponse servletResponse;
	private Map<String, Object> session;
	private Seller seller;
	private boolean rememberMe;
	private String AccessTime; 	
	private String result=null;
	
public String execute(){
	
	Seller check=new UserLogin().validateUser(seller);
	 
	   if(check!=null){
		  try{
		    String newStartDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss","MM/dd/yyyy", check.getStartDate());
		    check.setStartDate(newStartDate);
		    String newEndDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss","MM/dd/yyyy", check.getEndDate());
		    check.setEndDate(newEndDate);
			session.put("seller", check); 
					
		  }
		  catch(Exception e)
		  {
			  
		  }
			if(rememberMe==true){
			
				// Set User Id and password in cookie
			    Cookie userIdInfo = new Cookie("userId", check.getUserName());
			    userIdInfo.setMaxAge(60*60*24*365); // Set cookie for a year
			    servletResponse.addCookie(userIdInfo);
			    
			    Cookie userPassInfo = new Cookie("password", check.getUserPassword());
			    userPassInfo.setMaxAge(60*60*24*365); // Set cookie for a year
			    servletResponse.addCookie(userPassInfo);
				
			}
			
			
			if (check.getUserType().equals("1")){
//				 System.out.println("======"+seller.getUserName());   
				return "admin";
				
	        } 
	        else if (check.getUserType().equals("2")){
	                
	        	return "seller";
	        	
	        }else{
	        	
	        	//result="Invalid UserName/Password ";
	        	return "loginFail";
	        }
	    
		}
		else{ 
		//  result="Invalid UserName/Password ";
	      return "loginFail";
	    
	    }
		
  }
  
	

  public String logout(){
		
	    session.remove("seller");
		return SUCCESS;
		
  }	
	
//===========setter and getter========================
  
   public Seller getSeller() {
		return seller;
   }
   public void setSeller(Seller seller) {
		this.seller = seller;
   }

   public Map<String, Object> getSession() {
		return session;
   }

   public void setSession(Map<String, Object> session) {
		this.session = session;
   }

   public boolean isRememberMe() {
		return rememberMe;
   }

   public void setRememberMe(boolean rememberMe) {
		this.rememberMe = rememberMe;
   }
   
   @Override
   public void setServletResponse(HttpServletResponse servletResponse) {
     this.servletResponse = servletResponse;
   }
   public String getAccessTime() {
	   
		return AccessTime;
	}



	public void setAccessTime(String accessTime) {
		AccessTime = accessTime;
	}
	public String getResult() {
		return result;
	}



	public void setResult(String result) {
		this.result = result;
	}

}
