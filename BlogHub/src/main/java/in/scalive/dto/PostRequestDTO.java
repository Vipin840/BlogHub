package in.scalive.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PostRequestDTO {
	@NotBlank(message = "Title is required")
	private String title;
	@NotBlank(message = "Content is required")
	private String content;
	@NotNull(message = "Title is required")
	private Long categoryId;
	private Long authorId;

	public PostRequestDTO(@NotBlank(message = "Title is required") String title,
			@NotBlank(message = "Content is required") String content,
			@NotNull(message = "Title is required") Long categoryId, Long authorId) {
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
