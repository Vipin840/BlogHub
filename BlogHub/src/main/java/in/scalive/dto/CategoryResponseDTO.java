package in.scalive.dto;

public class CategoryResponseDTO {
	private Long id;
	private String catName;
	private String descr;
	public CategoryResponseDTO(Long id, String catName,String descr) {
		super();
		this.id = id;
		this.catName = catName;
		this.descr=descr;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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
