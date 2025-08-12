package com.sanket.ecomproj.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(name = "desc") // avoid SQL keyword 'desc'
    private String description;

    private String brand;

    private BigDecimal price;

    private String category;

//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(name= "relesedate")  
    private Date releaseDate;

    @Column(name = "quantity")
    private int stockQuantity;
    
    @Column(name = "stock_available")
    private Boolean productAvailable;

    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageDate;


    public Product() {
	
    }


	public Product(Integer id, String name, String description, String brand, BigDecimal price, String category,
			Date releaseDate, int stockQuantity, Boolean productAvailable, String imageName, String imageType,
			byte[] imageDate) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.brand = brand;
		this.price = price;
		this.category = category;
		this.releaseDate = releaseDate;
		this.stockQuantity = stockQuantity;
		this.productAvailable = productAvailable;
		this.imageName = imageName;
		this.imageType = imageType;
		this.imageDate = imageDate;
	}


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public String getBrand() {
		return brand;
	}


	public void setBrand(String brand) {
		this.brand = brand;
	}


	public BigDecimal getPrice() {
		return price;
	}


	public void setPrice(BigDecimal price) {
		this.price = price;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public Date getReleaseDate() {
		return releaseDate;
	}


	public void setReleaseDate(Date releaseDate) {
		this.releaseDate = releaseDate;
	}


	public int getStockQuantity() {
		return stockQuantity;
	}


	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}


	public Boolean getProductAvailable() {
		return productAvailable;
	}


	public void setProductAvailable(Boolean productAvailable) {
		this.productAvailable = productAvailable;
	}


	public String getImageName() {
		return imageName;
	}


	public void setImageName(String imageName) {
		this.imageName = imageName;
	}


	public String getImageType() {
		return imageType;
	}


	public void setImageType(String imageType) {
		this.imageType = imageType;
	}


	public byte[] getImageDate() {
		return imageDate;
	}


	public void setImageDate(byte[] imageDate) {
		this.imageDate = imageDate;
	}


	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", description=" + description + ", brand=" + brand + ", price="
				+ price + ", category=" + category + ", releaseDate=" + releaseDate + ", stockQuantity=" + stockQuantity
				+ ", productAvailable=" + productAvailable + ", imageName=" + imageName + ", imageType=" + imageType
				+ ", imageDate=" + Arrays.toString(imageDate) + "]";
	}
    
    

	

    




	

    
}
