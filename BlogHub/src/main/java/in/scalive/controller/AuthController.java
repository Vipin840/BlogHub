package in.scalive.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.dto.AuthResponseDTO;
import in.scalive.dto.LoginRequestDTO;
import in.scalive.dto.RegisterRequestDTO;
import in.scalive.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/auth")
public class AuthController {
	private AuthService serv;

	public AuthController(AuthService serv) {
		this.serv = serv;
	}

	@PostMapping("/register")
	public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody RegisterRequestDTO request, HttpSession session) {
		AuthResponseDTO authDTO = serv.register(request);
		return new ResponseEntity<>(authDTO, HttpStatus.CREATED);
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponseDTO> register(@RequestBody @Valid LoginRequestDTO request, HttpSession session) {
		AuthResponseDTO authDTO = serv.login(request, session);
		return ResponseEntity.ok(authDTO);
	}

	@PostMapping("/logout")
	public ResponseEntity<String> logout(HttpSession session) {
		serv.logout(session);
		return ResponseEntity.ok("Logged out Successful");
	}

	@PostMapping("/me")
	public ResponseEntity<AuthResponseDTO> getCurrentUser(HttpSession session) {
		AuthResponseDTO authDTO = serv.getCurrentUser(session);
		return ResponseEntity.ok(authDTO);
	}

}
