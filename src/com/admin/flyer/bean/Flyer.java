package com.admin.flyer.bean;



import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="flyer")
public class Flyer {
	
	@Id
	@GeneratedValue
	@Column(name="flyer_id")
    private int flyerId;
	
	@Column(name="merchant_id")
	private int merchantId;
	
	@Column(name="merchant_name")
	private String merchantName;
	
	@Column(name="merchant_company_name")
	private String merchantCompanyName;
	
	@Column(name="merchant_logo")
	private String merchantLogo ;
	
	@Column(name="merchant_location")
	private String merchantLocation;
	
	@Column(name="merchant_postal_code")
	private String merchantPostalCode;
	
	@Column(name="flyer_name")
	private String flyerName;
	
	@Column(name="tag_names")
	private String tagNames;
    
	@Column(name="category_name")
	private String categoryName;
	
	@Column(name="priority")
	int priority ;
	
	@Column(name="width")
	int width;
	
	@Column(name="height")
	int height;
	
	@Column(name="thumbnail")
	String thumbnail;
	
	@Column(name="url")
	String url;
	
	@Column(name="path")
	String path;
	
	@Column(name="available_from")
	String  availableFrom;
	
	@Column(name="available_to")
	String availableTo;
	
	@Column(name="valid_from")
	String  validFrom;
	
	@Column(name="valid_to")
	String validTo;
	
	@Column(name="updated_at")
	String updatedAt;
    
	public int getFlyerId() {
		return flyerId;
	}

	public void setFlyerId(int flyerId) {
		this.flyerId = flyerId;
	}

	public int getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(int merchantId) {
		this.merchantId = merchantId;
	}

	public String getMerchantName() {
		return merchantName;
	}

	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}
    
	public String getMerchantCompanyName() {
		return merchantCompanyName;
	}

	public void setMerchantCompanyName(String merchantCompanyName) {
		this.merchantCompanyName = merchantCompanyName;
	}

	public String getMerchantLogo() {
		return merchantLogo;
	}

	public void setMerchantLogo(String merchantLogo) {
		this.merchantLogo = merchantLogo;
	}

	public String getMerchantLocation() {
		return merchantLocation;
	}

	public void setMerchantLocation(String merchantLocation) {
		this.merchantLocation = merchantLocation;
	}

	public String getMerchantPostalCode() {
		return merchantPostalCode;
	}

	public void setMerchantPostalCode(String merchantPostalCode) {
		this.merchantPostalCode = merchantPostalCode;
	}

	public String getFlyerName() {
		return flyerName;
	}

	public void setFlyerName(String flyerName) {
		this.flyerName = flyerName;
	}
    
	public String getTagNames() {
		return tagNames;
	}

	public void setTagNames(String tagNames) {
		this.tagNames = tagNames;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public int getPriority() {
		return priority;
	}

	public void setPriority(int priority) {
		this.priority = priority;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public String getThumbnail() {
		return thumbnail;
	}

	public void setThumbnail(String thumbnail) {
		this.thumbnail = thumbnail;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getAvailableFrom() {
		return availableFrom;
	}

	public void setAvailableFrom(String availableFrom) {
		this.availableFrom = availableFrom;
	}

	public String getAvailableTo() {
		return availableTo;
	}

	public void setAvailableTo(String availableTo) {
		this.availableTo = availableTo;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public String getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(String updatedAt) {
		this.updatedAt = updatedAt;
	}

	
}
