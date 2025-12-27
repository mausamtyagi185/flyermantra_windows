package com.admin.report.service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;

public class GetSellerReportService {
static Logger log = Logger.getLogger(GetSellerReportService.class.getName());
	
	SessionFactory factory =null;
	Session session=null;
	Transaction tx = null;
	
@SuppressWarnings("unchecked")
public  List<Seller> getSellerDetails(List<Seller> sellerDetailList){
     
	factory = HibernateUtil.getSessionFactory();
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
          
           sellerDetailList=session.createQuery("from com.admin.seller.bean.Seller").list();
        
         //=============Get distinct pin code from Seller========================
           
           ArrayList<String> sellerPinCodeList=new ArrayList<String>();
           
           for ( Seller oldSeller : sellerDetailList ) {
         	  
        	   sellerPinCodeList.add(oldSeller.getPostalCode());
           }
           
           List<String> list = sellerPinCodeList;
           
           list = new ArrayList<String>(new LinkedHashSet<String>(list));
           
           ArrayList<Seller> sellerPinCodeDetailList=new ArrayList<Seller>();
           
           for ( int i=0;i<list.size();i++) {
         	  
         	  Seller newSeller=new Seller();
         	  newSeller.setPostalCode(list.get(i));
         	  sellerPinCodeDetailList.add(newSeller);
           }
           
           sellerDetailList=sellerPinCodeDetailList;
           
          //======================================================================
           
           
          tx.commit();
       }
       catch (Exception e) {
          if (tx!=null) tx.rollback();
          log.error("[getSellerDetails] Exception:-  Unable to Create Seller Detail List",e);
          //e.printStackTrace(); 
       }
       finally{
		  factory.close();
	    }
		  
		  
		return sellerDetailList;
	}


@SuppressWarnings("unchecked")
public  List<Seller> getAllSellerDetails(List<Seller> sellerDetailList){
    
	factory = HibernateUtil.getSessionFactory();
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
          
           sellerDetailList=session.createQuery("from com.admin.seller.bean.Seller").list();
           
          tx.commit();
       }
       catch (Exception e) {
          if (tx!=null) tx.rollback();
          log.error("[getSellerDetails] Exception:-  Unable to Create Seller Detail List",e);
          //e.printStackTrace(); 
       }
       finally{
		  factory.close();
	    }
		  
		  
		return sellerDetailList;
	}

}
