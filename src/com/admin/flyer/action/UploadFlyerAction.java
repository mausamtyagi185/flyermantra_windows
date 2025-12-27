package com.admin.flyer.action;



import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.interceptor.ServletRequestAware;


import com.admin.flyer.bean.FileUploads;
import com.admin.flyer.bean.Flyer;
import com.admin.flyer.bean.Thumbnail;
import com.admin.flyer.service.UploadFlyerService;
import com.opensymphony.xwork2.ActionSupport;


public class UploadFlyerAction extends ActionSupport implements ServletRequestAware {

	private Flyer flyer;
	private Thumbnail thumbnail;
	private FileUploads uploadFiles;
	private HttpServletRequest request; 
	
	@Override
	public String execute() throws Exception {
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		boolean result=new UploadFlyerService().uploadFlyer(flyer,getUploadFiles(),rootPath);
		return SUCCESS;
	}

	
	public String saveThumbnail() throws Exception {
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		boolean result=new UploadFlyerService().createThumbnail(flyer,thumbnail,rootPath);
		return SUCCESS;
	}
	
	public String saveFullSizeThumbnail() throws Exception {
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		boolean result=new UploadFlyerService().createFullSizeThumbnail(flyer,rootPath);
		return SUCCESS;
	}
	
	
	public String sellerFlyer()
	{
		String rootPath=request.getSession().getServletContext().getRealPath("/");
		boolean result=new UploadFlyerService().uploadFlyer(flyer,getUploadFiles(),rootPath);
		return SUCCESS;
	}
	
	public Flyer getFlyer() {
		return flyer;
	}
    public void setFlyer(Flyer flyer) {
		this.flyer = flyer;
	}
	public FileUploads getUploadFiles() {
		return uploadFiles;
	}
	public void setUploadFiles(FileUploads uploadFiles) {
		this.uploadFiles = uploadFiles;
	}
    
	public Thumbnail getThumbnail() {
		return thumbnail;
	}

    public void setThumbnail(Thumbnail thumbnail) {
		this.thumbnail = thumbnail;
	}


	@Override
	public void setServletRequest(HttpServletRequest arg0) {
		this.request=arg0;
		
	}
	
}
