package in.scalive.intercepter;

import java.io.PrintWriter;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class SessionAuthInterceptor implements HandlerInterceptor {
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		HttpSession session = request.getSession(false);
		System.out.println("Path:" + request.getRequestURI());
		System.out.println("Method:" + request.getMethod());
		System.out.println("Session present ?:" + (session != null));
		if (session != null) {
			System.out.println("session id:" + session.getId());
			System.out.println("userid:" + session.getAttribute("userId"));
		}
		if (session == null || session.getAttribute("userId") == null) {
			response.setStatus(401);// Unauthorized
			response.setContentType("application/json");
			PrintWriter pw = response.getWriter();
			pw.write("{\"error\":\"Please login first\"}");
			return false;
		}
		Long userId = (Long) session.getAttribute("userId");
		String userRole = (String) session.getAttribute("userRole");
		request.setAttribute("currentUserId", userId);
		request.setAttribute("currentUserRole", userRole);

		String path = request.getRequestURI();
		String method = request.getMethod();

		if (path.startsWith("/api/categories")) {
			if (!method.equals("GET") && !userRole.equals("ADMIN")) {
				response.setStatus(403);// Forbidden
				response.setContentType("application/json");
				PrintWriter pw = response.getWriter();
				pw.write("{\"error\":\"Admin access required\"}");
				return false;
			}
		}
		return true;
	}
}
