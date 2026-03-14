package in.scalive.dto;

public class CategoryUpdateDTO {
	private String catName;
	private String descr;
	public CategoryUpdateDTO(String catName, String descr) {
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
