package in.scalive.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "authors")
public class Author {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	@Column(unique = true)
	private String email;
	private String about;
	private String password;
	@Column(nullable = false)
	private String role="USER";
	@OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
	private List<Post> postList;

	public Author() {
	}

	public Author(String name, String email, String about, String password) {
		this.name = name;
		this.email = email;
		this.about = about;
		this.password = password;
	}

	public Author(Long id, String name, String email, String about, String password, String role, List<Post> postList) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.about = about;
		this.password = password;
		this.role = role;
		this.postList = postList;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public List<Post> getPostList() {
		return postList;
	}

	public void setPostList(List<Post> postList) {
		this.postList = postList;
	}
}
