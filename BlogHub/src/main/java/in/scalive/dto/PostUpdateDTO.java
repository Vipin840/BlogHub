package in.scalive.dto;

public class PostUpdateDTO {
	private String title;
	private String content;
	private Long categoryId;
	private Long authorId;

	public PostUpdateDTO(String title, String content, Long categoryId, Long authorId) {
		super();
		this.title = title;
		this.content = content;
		this.categoryId = categoryId;
		this.authorId = authorId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public Long getAuthorId() {
		return authorId;
	}

	public void setAuthorId(Long authorId) {
		this.authorId = authorId;
	}

}
