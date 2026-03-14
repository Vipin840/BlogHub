package in.scalive.dto;

import jakarta.validation.constraints.NotBlank;

public class CategoryRequestDTO {
	@NotBlank(message = "Category name is required")
	private String catName;
	@NotBlank(message = "Category description is required")
	private String descr;
	
	public CategoryRequestDTO() {
	}
	public CategoryRequestDTO(String catName, String descr) {
		super();
		this.catName = catName;
		this.descr = descr;
	}
	public String getCatName() {
		return catName;
	}
	public void setCatName(String catName) {
		this.catName = catName;
	}
	public String getDescr() {
		return descr;
	}
	public void setDescr(String descr) {
		this.descr = descr;
	}

}
