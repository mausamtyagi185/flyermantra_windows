package com.admin.flyer.bean;


public class Search {
	
	private int merchantId;
	private String merchantName ;
	private int flyerId;
	private String flyerName;
	private String categoryName;
	private String  validFrom;
	private String validTo;
    private String type;
	private String itemName;
	private String brand;
	private int priceFrom;
	private int priceTo;
	private int discountFrom;
	private int discountTo;
	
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
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public int getFlyerId() {
		return flyerId;
	}
	public void setFlyerId(int flyerId) {
		this.flyerId = flyerId;
	}
	public String getFlyerName() {
		return flyerName;
	}
	public void setFlyerName(String flyerName) {
		this.flyerName = flyerName;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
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
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getPriceFrom() {
		return priceFrom;
	}
	public void setPriceFrom(int priceFrom) {
		this.priceFrom = priceFrom;
	}
	public int getPriceTo() {
		return priceTo;
	}
	public void setPriceTo(int priceTo) {
		this.priceTo = priceTo;
	}
	public int getDiscountFrom() {
		return discountFrom;
	}
	public void setDiscountFrom(int discountFrom) {
		this.discountFrom = discountFrom;
	}
	public int getDiscountTo() {
		return discountTo;
	}
	public void setDiscountTo(int discountTo) {
		this.discountTo = discountTo;
	}
	
}
