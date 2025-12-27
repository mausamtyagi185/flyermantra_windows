package com.user.action;

import java.util.Map;

import com.admin.seller.bean.Seller;
import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

@SuppressWarnings("serial")
public class ValidateUserLoginInterceptorAction extends AbstractInterceptor {

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {   	   
    	
    	   Map<String, Object> session = invocation.getInvocationContext().getSession();

            Seller seller = (Seller) session.get("seller");

            if (seller == null){
            	
               return "loginFail";
                    
            }else{
            	
                return invocation.invoke();
                
            }
    }

	
}
