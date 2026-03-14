package in.scalive.dto;

import java.time.LocalDateTime;

public class PostResponseDTO {
	private Long id;
	private String title;
	private String content;
	private String categoryName;
	private Long categoryId;
	private String authorName;
	private Long authorId;
	private LocalDateTime createdAt;

	public PostResponseDTO() {
		super();
	}

	public PostResponseDTO(Long id, String title, String content, String categoryName, Long categoryId,
			String authorName, Long authorId, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.title = title;
		this.content = content;
		this.categoryName = categoryName;
		this.categoryId = categoryId;
		this.authorName = authorName;
		this.authorId = authorId;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public Long getAuthorId() {
		return authorId;
	}

	public void setAuthorId(Long authorId) {
		this.authorId = authorId;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
