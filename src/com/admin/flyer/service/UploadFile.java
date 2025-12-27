package com.admin.flyer.service;


import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.regex.Pattern;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.FileImageOutputStream;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Projections;

import com.admin.flyer.bean.FileUploads;
import com.admin.flyer.bean.Flyer;
import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;
import com.admin.util.ImageResizer;




public class UploadFile {
	
	static Logger log = Logger.getLogger(UploadFile.class.getName());
	
	SessionFactory factory =null;
    Session session=null;
    Transaction tx = null;
	
public String[] uploadFlyer(FileUploads uploadFiles,String rootPath){
		
    	factory = HibernateUtil.getSessionFactory();
    	session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
	   
      
		int flyerID=0;
		String[] fileName=uploadFiles.getFileFileName().split(Pattern.quote("."));
		String extension=fileName[1];
		
		DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
	    Date date = new Date();
	    String now=dateFormat.format(date);
	    
	    try {
		      
		tx = session.beginTransaction();
		//================Get Flyer Max Id================================================ 
	    Criteria criteria = session.createCriteria(Flyer.class).setProjection(Projections.max("flyerId"));
	    Integer maxFlyerId = (Integer)criteria.uniqueResult();
	    if(maxFlyerId!=null){
	    	flyerID=maxFlyerId;
	    }
	    
	    tx.commit();
	    log.info("[uploadFlyer] Exception:-  Flyer Directory Created Successfully");
	    }catch(Exception e){
	    	 
	    	 log.error("[uploadFlyer] Exception:-  Unable to Create Flyer Directory",e); 
	        //e.printStackTrace();
	   }
	   finally{
	    	factory.close();
	   }
	  
	    //================Create Flyer Directory================================================ 
	    String  relativeWebPath = "flyers/"+(flyerID)+"/";//web directory
	    String  absoluteDiskPath = rootPath+relativeWebPath;//disk directory
	    
	    String  relativeWebUrl=relativeWebPath+now+"."+extension; // web url
	    String  absoluteFilePath=absoluteDiskPath+now+"."+extension; // file path
	     
	    String[] path={relativeWebUrl,absoluteFilePath};
	    
	    try{
	    	//====================Upload Flyer================================================ 	
	    	 File destFile  = new File(absoluteDiskPath, now+"."+extension);
	    	 
	   	     FileUtils.copyFile(uploadFiles.getFile(), destFile);
	   	     
	    	
	   	     //=============================Resize Flyer in 720 Height========================
	    	 BufferedImage bimg = ImageIO.read(new File(absoluteFilePath));
	    	 int scaledWidth          = bimg.getWidth();
	    	 int scaledHeight         = 720;
	    	 
	    	 String inputImagePath=absoluteFilePath;
	    	 String outputImagePath=absoluteFilePath.replaceAll("."+extension, "_720."+extension);
	    	 ImageResizer.resizeFlyer(inputImagePath, outputImagePath, scaledWidth, scaledHeight);
	    	 //===============================Flyer in different quality=======================================
		   	 Iterator iter = ImageIO.getImageWritersByFormatName("jpeg");  
		     ImageWriter writer = (ImageWriter)iter.next();  
		     ImageWriteParam iwp = writer.getDefaultWriteParam();  
		     iwp.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);  

	         FileInputStream inputStream = new FileInputStream(absoluteFilePath);  
	         BufferedImage originalImage = ImageIO.read(inputStream);
	         
	       /*  iwp.setCompressionQuality(1.0f);  
	         IIOImage image1 = new IIOImage(originalImage, null, null);  
	         writer.setOutput(new FileImageOutputStream(new File(absoluteDiskPath+now+"_hdpi.jpg")));
	         writer.write(null, image1, iwp);
	         
	         iwp.setCompressionQuality(0.3f);  
	         IIOImage image2 = new IIOImage(originalImage, null, null);  
	         writer.setOutput(new FileImageOutputStream(new File(absoluteDiskPath+now+"_mdpi.jpg")));
	         writer.write(null, image2, iwp);
	         
	         iwp.setCompressionQuality(0.1f);  
	         IIOImage image3 = new IIOImage(originalImage, null, null);  
	         writer.setOutput(new FileImageOutputStream(new File(absoluteDiskPath+now+"_ldpi.jpg")));
	         writer.write(null, image3, iwp); */
	        
	        log.info("[uploadFlyer] - Flyer Uploaded Successfully");
	  	     
	     }catch(Exception e){
	    	 
	    	log.error("[uploadFlyer] Exception:-  Unable to Upload Flyer",e); 
	        //e.printStackTrace();
	   }
	    
	   
	  return path;
	}
    
    
 public String[] uploadPromotion(FileUploads uploadFiles,String rootPath){
		
	    factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
	   
      
		//int flyerID=0;
		String[] fileName=uploadFiles.getFileFileName().split(Pattern.quote("."));
		String extension=fileName[1];
		
		DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
	    Date date = new Date();
	    String now=dateFormat.format(date);
	    

	  
	    //================Create Flyer Directory================================================ 
	    String  relativeWebPath = "promotion/";//web directory
	    String  absoluteDiskPath = rootPath+relativeWebPath;//disk directory
	    
	    String  relativeWebUrl=relativeWebPath+now+"."+extension; // web url
	    String  absoluteFilePath=absoluteDiskPath+now+"."+extension; // file path
	     
	    String[] path={relativeWebUrl,absoluteFilePath};
	    
	    try{
	    	//====================Upload Flyer================================================ 	
	    	 File destFile  = new File(absoluteDiskPath, now+"."+extension);
	   	     FileUtils.copyFile(uploadFiles.getFile(), destFile);
	    	
	   	     //=============================Resize Flyer in 720 Height========================
	    	 BufferedImage bimg = ImageIO.read(new File(absoluteFilePath));
	    	 int scaledWidth          = 700;
	    	 int scaledHeight         = 350;
	    	 
	    	 String inputImagePath=absoluteFilePath;
	    	 String outputImagePath=absoluteFilePath;
	    	 System.out.println("Promotion Images sizes ");
	    	 ImageResizer.resize(inputImagePath, outputImagePath, scaledWidth, scaledHeight);
	    	 
	    	 //===============================Flyer in different quality=======================================
//		   	 Iterator iter = ImageIO.getImageWritersByFormatName("jpeg");  
//		     ImageWriter writer = (ImageWriter)iter.next();  
//		     ImageWriteParam iwp = writer.getDefaultWriteParam();  
//		     iwp.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);  
//
//	         FileInputStream inputStream = new FileInputStream(absoluteFilePath);  
//	         BufferedImage originalImage = ImageIO.read(inputStream);
//	         
//	         iwp.setCompressionQuality(0.5f);  
//	         IIOImage image1 = new IIOImage(originalImage, null, null);  
//	         writer.setOutput(new FileImageOutputStream(new File(absoluteDiskPath+now+"_hdpi.jpg")));
//	         writer.write(null, image1, iwp);
//	         
//	         iwp.setCompressionQuality(0.3f);  
//	         IIOImage image2 = new IIOImage(originalImage, null, null);  
//	         writer.setOutput(new FileImageOutputStream(new File(absoluteDiskPath+now+"_mdpi.jpg")));
//	         writer.write(null, image2, iwp);
//	         
//	         iwp.setCompressionQuality(0.1f);  
//	         IIOImage image3 = new IIOImage(originalImage, null, null);  
//	         writer.setOutput(new FileImageOutputStream(new File(absoluteDiskPath+now+"_ldpi.jpg")));
//	         writer.write(null, image3, iwp);
	        
	    	  log.info("[uploadFlyer] Exception:-  Promotion Directory Created Successfully");
	  	     
	     }catch(Exception e){
	    	 
	    	log.error("[uploadFlyer] Exception:-  Unable to Upload Flyer",e); 
	        //e.printStackTrace();
	   }
	   
	  return path;
	}
    
    
}
