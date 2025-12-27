package com.admin.item.service;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.FileImageOutputStream;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.item.bean.Item;
import com.admin.util.HibernateUtil;
import com.admin.util.ImageResizer;


public class ItemServices {
	
	static Logger log = Logger.getLogger(ItemServices.class.getName());
	
	SessionFactory factory =null;
	Session session=null;
	Transaction tx = null;
	
	public boolean saveItem(Item item,String rootPath){
		try{
	  		  
			  String imageSource =item.getPath();  
			
		  	  DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
			  Date date = new Date();
			  String now=dateFormat.format(date);
			  String imageExtension=".jpg";
			  String imageName =now+imageExtension;
			  new File(rootPath+"items/"+item.getFlyerId()+"/").mkdirs();
			  String imageUrl="items/"+item.getFlyerId()+"/"+imageName;
			//  String imageDestination=(rootPath+imageUrl).replace('/', '\\');
			    String imageDestination=(rootPath+imageUrl);  //linux
	  		  BufferedImage originalImage = ImageIO.read(new File(imageSource));
			  BufferedImage cropped_image = originalImage.getSubimage(item.getXcoordinate(), item.getYcoordinate(), item.getWidth(), item.getHeight());
			  
			  File outputfile = new File(imageDestination);
			  ImageIO.write(cropped_image, "JPG", outputfile);
			  
			  //================================Improve Quality Of Cropped Images==================
			  
			  BufferedImage bimg = ImageIO.read(new File(imageDestination));
		    	 int scaledWidth          = bimg.getWidth();
		    	 int scaledHeight         = bimg.getHeight();
			  
		    	 ImageResizer.resize(imageDestination, imageDestination, scaledWidth, scaledHeight);
			  
			//===============================Item in different quality=======================================
			   	 Iterator iter = ImageIO.getImageWritersByFormatName("jpeg");  
			     ImageWriter writer = (ImageWriter)iter.next();  
			     ImageWriteParam iwp = writer.getDefaultWriteParam();  
			     iwp.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);  

		         FileInputStream inputStream = new FileInputStream(imageDestination);  
		         BufferedImage originalImg = ImageIO.read(inputStream);
		         
		         iwp.setCompressionQuality(0.5f);  
		         IIOImage image1 = new IIOImage(originalImg, null, null);  
		         writer.setOutput(new FileImageOutputStream(new File(rootPath+"items/"+item.getFlyerId()+"/"+now+"_hdpi.jpg")));
		         writer.write(null, image1, iwp);
		         
		         iwp.setCompressionQuality(0.3f);  
		         IIOImage image2 = new IIOImage(originalImg, null, null);  
		         writer.setOutput(new FileImageOutputStream(new File(rootPath+"items/"+item.getFlyerId()+"/"+now+"_mdpi.jpg")));
		         writer.write(null, image2, iwp);
		         
		         iwp.setCompressionQuality(0.1f);  
		         IIOImage image3 = new IIOImage(originalImg, null, null);  
		         writer.setOutput(new FileImageOutputStream(new File(rootPath+"items/"+item.getFlyerId()+"/"+now+"_ldpi.jpg")));
		         writer.write(null, image3, iwp);
		      //======================================================================
			  
			  log.info("[saveItem] - Item Cropped Successfully");
			  
			  
			  new ItemDbOperation().updateCropItemDb(item,imageUrl,imageDestination);
	  		  
	  		  }catch(Exception e){
	  			  log.error("[saveItem] Exception:-  Unable to Crop Item",e); 
	  			//e.printStackTrace();  
	  		  }
       
		return true;
	}
	
	
	
	//=====================================delete Selected Item===================================	
	
	@SuppressWarnings("unchecked")
	public  boolean deleteItem(Item item){
			
		    factory = HibernateUtil.getSessionFactory();
		    session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	          
	            tx = session.beginTransaction();
	            
	           
	             //=========================delete Item From DB==================
	            
	             //get center point of selected area
	             int midY=item.getYcoordinate()+item.getHeight()/2;
	             int midX=item.getXcoordinate()+item.getWidth()/2;
	            
	             String hql = "select I from Item I where I.ycoordinate<= "+midY+" and I.y1coordinate>="+midY+
	            		" and I.xcoordinate<= "+midX+" and I.x1coordinate>="+midX+" and I.merchantId="+item.getMerchantId()+
	            		" and I.flyerId="+item.getFlyerId();
	             ArrayList<Item> resultList = (ArrayList<Item>) session.createQuery(hql).list();
	             Item newItem =  resultList.get(0);
	             session.delete(newItem);
	            
	             //=========================delete Item From Directory================== 
	              
	              String directoryPath = newItem.getPath();
	              File file=new File(directoryPath);
	              if(file.exists()){
	              FileUtils.forceDelete(file);
	              }
	            
	              directoryPath = newItem.getPath().replaceAll(".jpg", "_hdpi.jpg");
	              file=new File(directoryPath);
	              if(file.exists()){
	              FileUtils.forceDelete(file);
	              }
	              
	              directoryPath = newItem.getPath().replaceAll(".jpg", "_mdpi.jpg");
	              file=new File(directoryPath);
	              if(file.exists()){
	              FileUtils.forceDelete(file);
	              }
	              
	              directoryPath = newItem.getPath().replaceAll(".jpg", "_ldpi.jpg");
	              file=new File(directoryPath);
	              if(file.exists()){
	              FileUtils.forceDelete(file);
	              }
	            //===========================================================================  
	              
				  tx.commit();
				 
				 log.info("[deleteItem] Info:-  Item deleted Successfully");
				  
		        }
		        catch (Exception e) {
		           if (tx!=null) tx.rollback();
		           log.error("[deleteItem] Exception:-  Unable to delete Item",e);
		           //e.printStackTrace(); 
		        }
		        finally{
		        	factory.close();
		        }
		   
	        return true;
		}
}
