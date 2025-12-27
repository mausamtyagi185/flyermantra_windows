package com.user.action;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.admin.seller.bean.Payment;
import com.admin.seller.bean.Seller;
import com.admin.seller.service.GetSellerDetails;
import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

@SuppressWarnings("serial")
public class ValidateSellerInterceptorAction extends AbstractInterceptor{
            
	private List<Payment> sellerPaymentDetailList;
	
	@Override
	public String intercept(ActionInvocation invocation) throws Exception {
		       
		       
	    	   Map<String, Object> session = invocation.getInvocationContext().getSession();

	            Seller seller = (Seller) session.get("seller");
                
	            sellerPaymentDetailList=new GetSellerDetails().getSellerPaymentDetailById(sellerPaymentDetailList,seller.getId());
	            
	            String paymentStatus=sellerPaymentDetailList.get(sellerPaymentDetailList.size()-1).getPaymentStatus();
	            
	            DateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
	            Date now = new Date();
	            
	            if (paymentStatus.equalsIgnoreCase("Pending")){
	            	
	               return "duePayment";
	                    
	            }else if (dateFormat.format(now).compareTo(dateFormat.format(dateFormat.parse(seller.getEndDate())))>0){
	            	
		               return "expiredSeller";
		                    
		            }else{
	            	
	                return invocation.invoke();
	                
	            }
	            
	                 
	    }

//=============================================================
	
	public List<Payment> getSellerPaymentDetailList() {
		return sellerPaymentDetailList;
	}

	public void setSellerPaymentDetailList(List<Payment> sellerPaymentDetailList) {
		this.sellerPaymentDetailList = sellerPaymentDetailList;
	}

	
//=================================================================
	
	public static void main(String args[]) throws Exception {
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date1 = new Date();
	  	if(dateFormat.format(date1).compareTo(dateFormat.format(dateFormat.parse("2016-02-02 06:06:06")))>0){
			System.out.println("Date1 is after Date2");
		}else if(dateFormat.format(date1).compareTo(dateFormat.format(dateFormat.parse("2016-02-02 06:06:06")))<0){
			System.out.println("Date1 is before Date2");
		}else{
			System.out.println("Date1 is equal to Date2");
		}	
	       
	   }
	
//=================================================================
	
}
