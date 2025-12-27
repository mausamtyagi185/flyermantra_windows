package com.admin.report.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import com.admin.seller.bean.Payment;
import com.admin.seller.bean.Seller;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class GetSellerPaymentReportDetailService {
	
static Logger log = Logger.getLogger(GetSellerPaymentReportDetailService.class.getName());
	
		Session session=null;
		Transaction tx = null;
		
		SessionFactory factory = null;
		
//==================Seller Payment Report By Id=================================
		
@SuppressWarnings({ "rawtypes", "unchecked" })
public  List<Payment> getSellerPaymentDetailById(List<Payment> sellerPaymentDetailList,int sellerId ){
	        
	
	factory = HibernateUtil.getSessionFactory();
			sellerPaymentDetailList=new ArrayList<Payment>();
			
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	       	
	        tx = session.beginTransaction();

	        
	        
	                   List<Payment> paymentList = session.createQuery("FROM Payment where seller.id="+sellerId+" order by paymentDate desc").list();
	        
	                    for (Iterator iterator = paymentList.iterator(); iterator.hasNext();) {
	        
	                             Payment oldpayment = (Payment) iterator.next();
	         
	                             Payment newPayment=new Payment();
	                             
	                             newPayment.setPaymentNo(oldpayment.getPaymentNo());
	                             String paymentDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", oldpayment.getPaymentDate());
	                             newPayment.setPaymentDate(paymentDate);
	                             newPayment.setAmount(oldpayment.getAmount());
	                             newPayment.setPaymentStatus(oldpayment.getPaymentStatus());
	                             
	                             // get the seller detail and set to payment list
	                             Seller seller = oldpayment.getSeller();
	                             Seller newSeller=new Seller();
	                             
	                             newSeller.setId(seller.getId());
	                             newSeller.setName(seller.getName());
	                             newSeller.setEmail(seller.getEmail());
	                             newSeller.setContactNo(seller.getContactNo());
	                             newSeller.setCompanyName(seller.getCompanyName());
	                             String regDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", seller.getRegDate());
	                             newSeller.setRegDate(regDate);
	                             String startDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", seller.getStartDate());
	                             newSeller.setStartDate(startDate);
	                             String endDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", seller.getEndDate());
	                             newSeller.setEndDate(endDate);
	                             
	                             newPayment.setSeller(newSeller);
	                             
	                             sellerPaymentDetailList.add(newPayment);
	                             
	                        
	        
	                    }
	                    
			 tx.commit();
				
		       }
		       catch (Exception e) {
		          if (tx!=null) tx.rollback();
		          log.error("[getSellerPaymentDetailById] Exception:-  Unable to Create Seller Payment Detail List",e);
		          //e.printStackTrace(); 
		       }
	        finally
	        {
	        	factory.close();
	        	
	        }  
				  
				return sellerPaymentDetailList;
			}

@SuppressWarnings({ "rawtypes", "unchecked" })
public  Long getTotalPaymentAmountById(long totalAmount,int sellerId ){
    
	
	factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
			
		    try {
		   	
		    tx = session.beginTransaction();
		
		    
		    
		               List<Payment> paymentList = session.createQuery("FROM Payment where seller.id="+sellerId+" order by paymentDate desc").list();
		    
		                for (Iterator iterator = paymentList.iterator(); iterator.hasNext();) {
		    
		                         Payment payment = (Payment) iterator.next();
		     
		                         
		                         totalAmount = totalAmount + payment.getAmount();
		    
		                }
		                
			 tx.commit();
				
		       }
		       catch (Exception e) {
		          if (tx!=null) tx.rollback();
		          log.error("[getTotalPaymentAmountById] Exception:-  Unable to get total of all Payment.",e);
		          //e.printStackTrace(); 
		       }
		  
	        finally
	        {
	        	factory.close();
	        	
	        }
		return totalAmount;
	}

//==================Seller Payment Report By Status=================================

@SuppressWarnings({ "rawtypes", "unchecked" })
public  List<Payment> getSellerPaymentDetailByStatus(List<Payment> sellerPaymentDetailList,String status ){
	        
	
	factory = HibernateUtil.getSessionFactory();  
			sellerPaymentDetailList=new ArrayList<Payment>();
			
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	       	
	        tx = session.beginTransaction();

	                   String hql=null;
	        
	                   if(status.equalsIgnoreCase("All"))
	                   hql="FROM Payment order by paymentDate desc";
	                   else
	                   hql="FROM Payment where paymentStatus='"+status+"' order by paymentDate desc";
	                   
	                   List<Payment> paymentList = session.createQuery(hql).list();
	        
	                    for (Iterator iterator = paymentList.iterator(); iterator.hasNext();) {
	        
	                             Payment oldpayment = (Payment) iterator.next();
	         
	                             Payment newPayment=new Payment();
	                             
	                             newPayment.setPaymentNo(oldpayment.getPaymentNo());
	                             String paymentDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", oldpayment.getPaymentDate());
	                             newPayment.setPaymentDate(paymentDate);
	                             newPayment.setAmount(oldpayment.getAmount());
	                             newPayment.setPaymentStatus(oldpayment.getPaymentStatus());
	                             
	                             // get the seller detail and set to payment list
	                             Seller seller = oldpayment.getSeller();
	                             Seller newSeller=new Seller();
	                             
	                             newSeller.setId(seller.getId());
	                             newSeller.setName(seller.getName());
	                             newSeller.setEmail(seller.getEmail());
	                             newSeller.setContactNo(seller.getContactNo());
	                             newSeller.setCompanyName(seller.getCompanyName());
	                             String regDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", seller.getRegDate());
	                             newSeller.setRegDate(regDate);
	                             String startDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", seller.getStartDate());
	                             newSeller.setStartDate(startDate);
	                             String endDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", seller.getEndDate());
	                             newSeller.setEndDate(endDate);
	                             
	                             newPayment.setSeller(newSeller);
	                             
	                             sellerPaymentDetailList.add(newPayment);
	                             
	                        
	        
	                    }
	                    
			 tx.commit();
				
		       }
		       catch (Exception e) {
		          if (tx!=null) tx.rollback();
		          log.error("[getSellerPaymentDetailByStatus] Exception:-  Unable to Create Seller Payment Detail List",e);
		          //e.printStackTrace(); 
		       }
	        finally
	        {
	        	factory.close();
	        	
	        }
				  
				return sellerPaymentDetailList;
			}
@SuppressWarnings({ "rawtypes", "unchecked" })
public  Long getTotalPaymentAmountByStatus(long totalAmount,String status){
	
	    factory = HibernateUtil.getSessionFactory();  
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
			
		    try {
		   	
		    tx = session.beginTransaction();
		
		    
		    
		    String hql=null;
	        
            if(status.equalsIgnoreCase("All"))
            hql="FROM Payment order by paymentDate desc";
            else
            hql="FROM Payment where paymentStatus='"+status+"' order by paymentDate desc";
            
            List<Payment> paymentList = session.createQuery(hql).list();
		    
		                for (Iterator iterator = paymentList.iterator(); iterator.hasNext();) {
		    
		                         Payment payment = (Payment) iterator.next();
		     
		                         
		                         totalAmount = totalAmount + payment.getAmount();
		    
		                }
		                
			 tx.commit();
				
		       }
		       catch (Exception e) {
		          if (tx!=null) tx.rollback();
		          log.error("[getTotalPaymentAmountByStatus] Exception:-  Unable to get total of all Payment.",e);
		          //e.printStackTrace(); 
		       }
	        finally
	        {
	        	factory.close();
	        	
	        }
		  
		return totalAmount;
	}

//==================Seller Payment Report By Payment Date=================================

@SuppressWarnings({ "rawtypes", "unchecked" })
public  List<Payment> getSellerPaymentDetailByPaymentDate(List<Payment> sellerPaymentDetailList,String startDate,String endDate ){
	        
	factory = HibernateUtil.getSessionFactory();  
			sellerPaymentDetailList=new ArrayList<Payment>();
			
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	       	
	        tx = session.beginTransaction();

	                   String from=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", startDate);
	                   String to=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", endDate);
	                   
	                   Criteria cr = session.createCriteria(Payment.class);
	                   cr.add(Restrictions.ge("paymentDate", from)); 
	                   cr.add(Restrictions.le("paymentDate", to));
	                   cr.addOrder(Order.desc("paymentDate"));
	                   
	                   List<Payment> paymentList = cr.list();
	        
	                    for (Iterator iterator = paymentList.iterator(); iterator.hasNext();) {
	        
	                             Payment oldpayment = (Payment) iterator.next();
	         
	                             Payment newPayment=new Payment();
	                             
	                             newPayment.setPaymentNo(oldpayment.getPaymentNo());
	                             String paymentDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", oldpayment.getPaymentDate());
	                             newPayment.setPaymentDate(paymentDate);
	                             newPayment.setAmount(oldpayment.getAmount());
	                             newPayment.setPaymentStatus(oldpayment.getPaymentStatus());
	                             
	                             // get the seller detail and set to payment list
	                             Seller seller = oldpayment.getSeller();
	                             Seller newSeller=new Seller();
	                             
	                             newSeller.setId(seller.getId());
	                             newSeller.setName(seller.getName());
	                             newSeller.setEmail(seller.getEmail());
	                             newSeller.setContactNo(seller.getContactNo());
	                             newSeller.setCompanyName(seller.getCompanyName());
	                             String regDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", seller.getRegDate());
	                             newSeller.setRegDate(regDate);
	                             String sDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", seller.getStartDate());
	                             newSeller.setStartDate(sDate);
	                             String eDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", seller.getEndDate());
	                             newSeller.setEndDate(eDate);
	                             
	                             newPayment.setSeller(newSeller);
	                             
	                             sellerPaymentDetailList.add(newPayment);
	                             
	                        
	        
	                    }
	                    
			 tx.commit();
				
		       }
		       catch (Exception e) {
		          if (tx!=null) tx.rollback();
		          log.error("[getSellerPaymentDetailByPaymentDate] Exception:-  Unable to Create Seller Payment Detail List",e);
		          //e.printStackTrace(); 
		       }
	        finally
	        {
	        	factory.close();
	        	
	        }
				  
				return sellerPaymentDetailList;
			}

@SuppressWarnings({ "rawtypes", "unchecked" })
public  Long getTotalPaymentAmountByPaymentDate(long totalAmount,String startDate,String endDate){
       
	
	factory = HibernateUtil.getSessionFactory();  
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
			
		    try {
		   	
		    tx = session.beginTransaction();
		
		    String from=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", startDate);
            String to=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", endDate);
            
            Criteria cr = session.createCriteria(Payment.class);
            cr.add(Restrictions.ge("paymentDate", from)); 
            cr.add(Restrictions.le("paymentDate", to));
            cr.addOrder(Order.desc("paymentDate"));
            
            List<Payment> paymentList = cr.list();
            
		    
		                for (Iterator iterator = paymentList.iterator(); iterator.hasNext();) {
		    
		                         Payment payment = (Payment) iterator.next();
		     
		                         
		                         totalAmount = totalAmount + payment.getAmount();
		    
		                }
		                
			 tx.commit();
				
		       }
		       catch (Exception e) {
		          if (tx!=null) tx.rollback();
		          log.error("[getTotalPaymentAmountByPaymentDate] Exception:-  Unable to get total of all Payment.",e);
		          //e.printStackTrace(); 
		       }
		  
	        finally
	        {
	        	factory.close();
	        	
	        }
		return totalAmount;
	}


@SuppressWarnings("unchecked")
public List<Payment> getSellerPaymentDetail()
{
	factory = HibernateUtil.getSessionFactory();
	List<Payment> sellerPaymentDetailList=new ArrayList<Payment>();
	
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
	
    try {
       	
        tx = session.beginTransaction();

        
	      //get seller id from session
	        HttpSession newSession=ServletActionContext.getRequest().getSession(false);  
	        Seller seller=(Seller) newSession.getAttribute("seller");
	        int id=seller.getId();
	        
	          String hql = "From Payment where seller.id="+id;
	          List<Payment> paymentList = session.createQuery(hql).list();           
        
                   for ( Payment oldPayment : paymentList ) {
                             Payment newPayment=new Payment();
                             String paymentDate=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd/MM/yyyy", oldPayment.getPaymentDate());
                             
                             newPayment.setPaymentDate(paymentDate);
                             newPayment.setAmount(oldPayment.getAmount());
                             newPayment.setPaymentNo(oldPayment.getPaymentNo());
                             newPayment.setPaymentStatus(oldPayment.getPaymentStatus());
                             sellerPaymentDetailList.add(newPayment);
                         }
                   

                  
    tx.commit();
    }
    catch (Exception e) {
        if (tx!=null) tx.rollback();
        log.error("[getSellerPaymentDetail] Exception:-  Unable to get Seller PaymentDetail.",e);
        //e.printStackTrace(); 
     }
    finally
    {
    	factory.close();
    	
    }
    return sellerPaymentDetailList;

    }
public static void main(String ar[])
{
	
	System.out.println(new GetSellerPaymentReportDetailService().getSellerPaymentDetail().get(0).getAmount());
}

}