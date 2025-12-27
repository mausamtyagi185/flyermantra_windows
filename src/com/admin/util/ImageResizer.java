package com.admin.util;



import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.regex.Pattern;
 
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.FileImageOutputStream;


import org.imgscalr.Scalr;
import org.imgscalr.Scalr.Method;
import org.imgscalr.Scalr.Mode;

import com.admin.db.config.DbAccess;
import com.admin.flyer.service.UploadFlyerService;
import com.sun.image.codec.jpeg.JPEGCodec;
import com.sun.image.codec.jpeg.JPEGDecodeParam;
import com.sun.image.codec.jpeg.JPEGEncodeParam;
import com.sun.image.codec.jpeg.JPEGImageEncoder;
import org.apache.log4j.Logger;
/**
 * This program demonstrates how to resize an image.
 *
 * @author vivek priyadarshi
 *
 */
public class ImageResizer {
	  static Logger log = Logger.getLogger(ImageResizer.class.getName());
		
    /**
     * Resizes an image to a absolute width and height (the image may not be
     * proportional)
     * @param inputImagePath Path of the original image
     * @param outputImagePath Path to save the resized image
     * @param scaledWidth absolute width in pixels
     * @param scaledHeight absolute height in pixels
     * @throws IOException
     */
	  public static void resize(String inputImagePath,
	            String outputImagePath, int scaledWidth, int scaledHeight)
	            throws IOException {
		
	    	// Parul Image quality code
	        // reads input image
		  try{
			  
			  System.out.println(scaledHeight+"========= In Resize========="+scaledWidth);
	        File inputFile = new File(inputImagePath);
	        BufferedImage img = ImageIO.read(inputFile);
	        BufferedImage thumbImg = Scalr.resize(img, Method.QUALITY,Mode.FIT_EXACT, scaledWidth,scaledHeight,Scalr.OP_ANTIALIAS);
	        
	        
	        ImageWriter writer = ImageIO.getImageWritersByFormatName("jpeg").next();
	        ImageWriteParam param = writer.getDefaultWriteParam();
	        param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT); // Needed see javadoc
	        param.setCompressionQuality(1.0f);
	        IIOImage image1 = new IIOImage(thumbImg, null, null);
	        writer.setOutput(new FileImageOutputStream(new File(outputImagePath)));
	        writer.write(null, image1, param);
	        
	        //log.info(scaledHeight+"========= In Resize========="+scaledWidth)
	
	        log.info("[ImageResizer] Exception:-  Image Resize Successfully hgvhnjfhjfh !! !");
		  }
		  catch(Exception e)
		  {
			log.error("[ImageResize unable to Resize Image]", e) ;
		  }
	    }
	  
	  
	  
	  public static void resizeFlyer(String inputImagePath,
	            String outputImagePath, int scaledWidth, int scaledHeight)
	            throws IOException {
	    	
	    	// Parul Image quality code
	        // reads input image
		  
		  
		  
		  System.out.println(scaledHeight+"=========In Resize Flyer========="+scaledWidth);
	        File inputFile = new File(inputImagePath);
	        BufferedImage img = ImageIO.read(inputFile);
	        BufferedImage thumbImg = Scalr.resize(img, Method.QUALITY,Mode.FIT_TO_HEIGHT, scaledWidth,scaledHeight,Scalr.OP_ANTIALIAS);
	        
	        
	        ImageWriter writer = ImageIO.getImageWritersByFormatName("jpeg").next();
	        ImageWriteParam param = writer.getDefaultWriteParam();
	        param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT); // Needed see javadoc
	        param.setCompressionQuality(1.0f);
	        IIOImage image1 = new IIOImage(thumbImg, null, null);
	        writer.setOutput(new FileImageOutputStream(new File(outputImagePath)));
	        writer.write(null, image1, param);
		  
		
	        // writes to output file
	    //    ImageWriter writer = (ImageWriter)iter.next();  
		  //   ImageWriteParam iwp = writer.getDefaultWriteParam();  
	     
	    }
    /**
     * Resizes an image by a percentage of original size (proportional).
     * @param inputImagePath Path of the original image
     * @param outputImagePath Path to save the resized image
     * @param percent a double number specifies percentage of the output image
     * over the input image.
     * @throws IOException
     */
//    public static void resize(String inputImagePath,String outputImagePath, double percent) throws IOException {
//        File inputFile = new File(inputImagePath);
//        BufferedImage inputImage = ImageIO.read(inputFile);
//        int scaledWidth = (int) (inputImage.getWidth() * percent);
//        int scaledHeight = (int) (inputImage.getHeight() * percent);
//        resize(inputImagePath, outputImagePath, scaledWidth, scaledHeight);
//    }
    public static int[] getScalePercent(int flyerId) throws IOException {
        int[] scalePercent={0,0};
        String flyerUrl=null;
        String flyerPath=null;
        String flyerAndroidPath=null;
        DbAccess dba=new DbAccess();
		Connection con=dba.conect();
		try {
		Statement stmt=con.createStatement();
		String qry = "SELECT url,path,width,height from flyer WHERE flyer_id="+flyerId;
    	ResultSet rs=stmt.executeQuery(qry);
    	while (rs.next()) {
    		flyerUrl=rs.getString(1);
    		String[] fileName=flyerUrl.split(Pattern.quote("."));
   		    String extension=fileName[1];
   		    flyerPath=rs.getString(2);
   		    flyerAndroidPath=flyerPath.replaceAll("."+extension, "_720."+extension);
    		
   		    //get height and width of full size flyer
	    	int width          = rs.getInt(3);
	    	int height         = rs.getInt(4);
	    	
	    	//get height and width of android flyer(scaled with 720 height)
	    	BufferedImage bimga = ImageIO.read(new File(flyerAndroidPath));
	    	int scaledWidth          = bimga.getWidth();
	    	int scaledHeight         = bimga.getHeight();
   		    
	    	int widthScalePercent=(scaledWidth*100)/width;
	    	int heightScaledPercent=(scaledHeight*100)/height;
    		
	    	
	    	scalePercent[0]=widthScalePercent;
	    	scalePercent[1]=heightScaledPercent;
    		 
    	}
    	con.close();
		}catch(Exception e){
		   e.printStackTrace();
		}
		
      return scalePercent;
   }
    /**
     * Test resizing images
     */
    public static void main(String[] args) {
      
    }
 
}