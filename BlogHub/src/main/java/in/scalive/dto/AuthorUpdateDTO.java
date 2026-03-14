package in.scalive.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class AuthorUpdateDTO {
	@Size(min = 1, message = "Ename required")
	private String name;
	@Email(message = "Email should be valid")
	private String email;
	@Size(min = 1, message = "About required")
	private String about;

	public AuthorUpdateDTO(String name, String email, String about) {
		this.name = name;
		this.email = email;
		this.about = about;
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

}
