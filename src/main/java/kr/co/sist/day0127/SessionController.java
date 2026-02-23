package kr.co.sist.day0127;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

@RequestMapping("/session")
@Controller
public class SessionController {

	@GetMapping("/addSession")
	public String addSession(HttpSession session) {
		session.setAttribute("userId", "min");
		return "/day0127/addSession";
	}// method

	@GetMapping("/useSession")
	public String useSession(HttpSession session) {

		String id = (String) session.getAttribute("userId");
		System.out.println(id);

		return "redirect:/";

	}// method

	@GetMapping("/removeSession")
	public String removeSession(HttpSession session) {

		session.removeAttribute("userId");
		session.invalidate();
		
		return "redirect:/";
	}// method

}// class
