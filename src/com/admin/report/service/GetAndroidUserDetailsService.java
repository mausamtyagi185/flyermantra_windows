package com.admin.report.service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.device.bean.Device;
import com.admin.util.HibernateUtil;

public class GetAndroidUserDetailsService {
	
	
static Logger log = Logger.getLogger(GetAndroidUserDetailsService.class.getName());
	
	SessionFactory factory=null;	
	Session session=null;
	Transaction tx = null;
	
	
	
@SuppressWarnings("unchecked")
public  List<Device> getAndroidUserDetails(List<Device> deviceList){
        
	factory = HibernateUtil.getSessionFactory();
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
          
          deviceList=session.createQuery("from Device").list();
          
          //=============Get distinct pin code from Device========================
          
          ArrayList<String> deviceDetailList=new ArrayList<String>();
          
          for ( Device oldDevice : deviceList ) {
        	  
        	  deviceDetailList.add(oldDevice.getPinCode());
          }
          
          List<String> list = deviceDetailList;
          
          list = new ArrayList<String>(new LinkedHashSet<String>(list));
          
          ArrayList<Device> devicePinCodeDetailList=new ArrayList<Device>();
          
          for ( int i=0;i<list.size();i++) {
        	  
        	  Device newDevice=new Device();
        	  newDevice.setPinCode(list.get(i));
        	  devicePinCodeDetailList.add(newDevice);
          }
          
          deviceList=devicePinCodeDetailList;
          
         //======================================================================
          
          
          tx.commit();
       }
       catch (Exception e) {
          if (tx!=null) tx.rollback();
          log.error("[getAndroidUserDetails] Exception:-  Unable to Create Android User Detail List",e);
          //e.printStackTrace(); 
       }
       finally{
    	   factory.close();  
       }
		  
		  
		return deviceList;
	}
	
	

@SuppressWarnings("unchecked")
public  List<Device> getAllAndroidUserDetails(List<Device> deviceList){
    
	factory = HibernateUtil.getSessionFactory();
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
          
          deviceList=session.createQuery("from Device").list();
          
          tx.commit();
       }
       catch (Exception e) {
          if (tx!=null) tx.rollback();
          log.error("[getAllAndroidUserDetails] Exception:-  Unable to Create Android User Detail List",e);
          //e.printStackTrace(); 
       }
       finally{
    	   factory.close();  
       }
		  
		  
		return deviceList;
	}

	
@SuppressWarnings("unchecked")
public  List<Device> getAndroidUserDetailsList(List<Device> androidUserList,String postalCode){
    
	factory = HibernateUtil.getSessionFactory();
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
    String hql=null;
	    
        try {
          
          tx = session.beginTransaction();
          
          if(postalCode.trim().length()==0)
          hql="from Device";
          else
          hql="from Device where PinCode='"+postalCode+"'";
          
          androidUserList=session.createQuery(hql).list();
        
          tx.commit();
       }
       catch (Exception e) {
          if (tx!=null) tx.rollback();
          log.error("[getAndroidUserDetailsList] Exception:-  Unable to Create Android User Detail List",e);
          //e.printStackTrace(); 
       }
       finally{
     	   factory.close();  
       }
		  
		  
		return androidUserList;
	}

}
