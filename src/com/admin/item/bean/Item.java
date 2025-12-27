package com.admin.item.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="item")
public class Item {
    @Id
    @GeneratedValue
    @Column(name="item_id")
	private int itemId;
    
    @Column(name="flyer_id")
	private int flyerId;
    
    @Column(name="merchant_id")
	private int merchantId;
    
    @Column(name="item_name")
	private String itemName;
    
    @Column(name="tag_names")
	private String tagNames;
    
    @Column(name="category_name")
	private String categoryName;
    
    @Column(name="brand")
	private String brand;
    
    @Column(name="price")
	private int price;
    
    @Column(name="discount")
	private int discount;
    
    @Column(name="y_coordinate")
	private int ycoordinate;
    
    @Column(name="x_coordinate")
	private int xcoordinate;
    
    @Column(name="y1_coordinate")
	private int y1coordinate;
    
    @Column(name="x1_coordinate")
	private int x1coordinate;
    
    @Column(name="height")
	private int height;
    
    @Column(name="width")
	private int width;
    
    @Column(name="scaled_width")
    private int scaledWidth;
    
    @Column(name="scaled_height")
    private int scaledHeight;
    
    @Column(name="scaled_xcoordinate")
    private int scaledXcoordinate;
    
    @Column(name="scaled_ycoordinate")
    private int scaledYcoordinate;
    
    @Column(name="scaled_x1coordinate")
    private int scaledX1coordinate;
    
    @Column(name="scaled_y1coordinate")
    private int scaledY1coordinate;
    
    @Column(name="url")
	private String url;
    
    @Column(name="path")
	private String path;
    
    @Column(name="thumbnail")
	private String thumbnail;
    
    @Column(name="valid_from")
    private String validFrom;
    
    @Column(name="valid_to")
	private String validTo;

    @Column(name="updated_at")
	private String updatedAt;
    
	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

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

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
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

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getDiscount() {
		return discount;
	}

	public void setDiscount(int discount) {
		this.discount = discount;
	}

	public int getYcoordinate() {
		return ycoordinate;
	}

	public void setYcoordinate(int ycoordinate) {
		this.ycoordinate = ycoordinate;
	}

	public int getXcoordinate() {
		return xcoordinate;
	}

	public void setXcoordinate(int xcoordinate) {
		this.xcoordinate = xcoordinate;
	}

	public int getY1coordinate() {
		return y1coordinate;
	}

	public void setY1coordinate(int y1coordinate) {
		this.y1coordinate = y1coordinate;
	}

	public int getX1coordinate() {
		return x1coordinate;
	}

	public void setX1coordinate(int x1coordinate) {
		this.x1coordinate = x1coordinate;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getScaledWidth() {
		return scaledWidth;
	}

	public void setScaledWidth(int scaledWidth) {
		this.scaledWidth = scaledWidth;
	}

	public int getScaledHeight() {
		return scaledHeight;
	}

	public void setScaledHeight(int scaledHeight) {
		this.scaledHeight = scaledHeight;
	}

	public int getScaledXcoordinate() {
		return scaledXcoordinate;
	}

	public void setScaledXcoordinate(int scaledXcoordinate) {
		this.scaledXcoordinate = scaledXcoordinate;
	}

	public int getScaledYcoordinate() {
		return scaledYcoordinate;
	}

	public void setScaledYcoordinate(int scaledYcoordinate) {
		this.scaledYcoordinate = scaledYcoordinate;
	}

	public int getScaledX1coordinate() {
		return scaledX1coordinate;
	}

	public void setScaledX1coordinate(int scaledX1coordinate) {
		this.scaledX1coordinate = scaledX1coordinate;
	}

	public int getScaledY1coordinate() {
		return scaledY1coordinate;
	}

	public void setScaledY1coordinate(int scaledY1coordinate) {
		this.scaledY1coordinate = scaledY1coordinate;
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

	public String getThumbnail() {
		return thumbnail;
	}

	public void setThumbnail(String thumbnail) {
		this.thumbnail = thumbnail;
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
