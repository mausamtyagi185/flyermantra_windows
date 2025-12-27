package com.admin.seller.service;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Projections;

import com.admin.seller.bean.FileUploads;
import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;

public class UploadFile {
	
static Logger log = Logger.getLogger(UploadFile.class.getName());
	

SessionFactory factory = null;
	public String[] uploadLogo(FileUploads fileUploads,String rootPath){
	 factory = HibernateUtil.getSessionFactory();
		String[] fileName=fileUploads.getFileFileName().split(Pattern.quote("."));
		String extension=fileName[1];
	    int sellerID=0;
		
		DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
	    Date date = new Date();
	    String now=dateFormat.format(date);
	    
	    
	    Session session = factory.getCurrentSession();
	    if(session==null)
        session = factory.openSession();
        Transaction tx = null;
        try {
           tx = session.beginTransaction();
	    
	    Criteria criteria = session.createCriteria(Seller.class).setProjection(Projections.max("id"));
	    Integer maxSellerId = (Integer)criteria.uniqueResult();
	    if(maxSellerId!=null){
	    	sellerID=maxSellerId;
	    }
	    
	    tx.commit();
	    log.info("[uploadLogo] -  Directory created for logo");
     }
     catch (Exception e) {
        log.error("[uploadLogo] Exception:-  Unable to get Seller Id",e);
        //e.printStackTrace(); 
     }
        finally
        {
        	factory.close();
        }
	    
		String relativeWebPath = "merchant/"+(sellerID+1)+"/";//web directory
	    String absoluteDiskPath = rootPath+relativeWebPath;//disk directory
	    
	    String relativeWebUrl=relativeWebPath+now+"."+extension; // web url
	    String absoluteFilePath=absoluteDiskPath+now+"."+extension; // file path
	    String[] path={relativeWebUrl,absoluteFilePath};
	    
	    try{
	   	  
	    	 File destFile  = new File(absoluteDiskPath, now+"."+extension);
	   	     FileUtils.copyFile(fileUploads.getFile(), destFile);
	        
	   	    log.info("[uploadLogo] - Logo Uploaded Successfully");
	   	  
	     }catch(Exception e){
	    	 log.error("[uploadLogo] Exception:-  Unable to Upload Logo",e);
	        //e.printStackTrace();
	     }
	    

		return path;
	}
	
public String[] updateLogo(Seller seller,FileUploads fileUploads,String rootPath){
		
	
	factory = HibernateUtil.getSessionFactory();
		String[] fileName=fileUploads.getFileFileName().split(Pattern.quote("."));
		String extension=fileName[1];
	    int sellerID=0;
		
		DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
	    Date date = new Date();
	    String now=dateFormat.format(date);
	    
		String relativeWebPath = "merchant/"+(seller.getId())+"/";//web directory
	    String absoluteDiskPath = rootPath+relativeWebPath;//disk directory
	    
	    String relativeWebUrl=relativeWebPath+now+"."+extension; // web url
	    String absoluteFilePath=absoluteDiskPath+now+"."+extension; // file path
	    String[] path={relativeWebUrl,absoluteFilePath};
	    
	    try{
	   	  
	    	 File destFile  = new File(absoluteDiskPath, now+"."+extension);
	   	     FileUtils.copyFile(fileUploads.getFile(), destFile);
	        
	   	    log.info("[updateLogo] - Logo Updated Successfully");
	   	  
	     }catch(Exception e){
	    	 log.error("[updateLogo] Exception:-  Unable to Update Logo",e);
	        //e.printStackTrace();
	     }
	    

		return path;
	}
}
