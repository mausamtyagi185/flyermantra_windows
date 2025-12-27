package com.user.service;


import java.util.List;


import org.apache.log4j.Logger;

import com.admin.seller.bean.Seller;

import com.user.util.UserList;

public class UserLogin {
	
	
	static Logger log = Logger.getLogger(UserLogin.class.getName());
	
	
public Seller validateUser(Seller seller){
		
		String uname=seller.getUserName();
		String upass=seller.getUserPassword();
		
		   
			List<Seller> userListArr=new UserList().getAllUsers();
			
			if(userListArr.size()>0)
			{
				for(Seller list:userListArr){
				if(uname.equals(list.getUserName())&& upass.equals(list.getUserPassword())){
					return list;
				}
				
		     }
		
		
	     }
	     
	     return null;
		
	 }
	
}
