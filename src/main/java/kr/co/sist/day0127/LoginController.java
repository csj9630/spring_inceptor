package kr.co.sist.day0127;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("login")
@Controller
public class LoginController {

	@GetMapping("/loginFrm")
	public String hello() {
		return "login/loginFrm";
	}//method
	
}//class
