package kr.co.sist.day0127;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

	@GetMapping("/")
	public String hello(Model model) {
		System.out.println("******hello method 호출 ***** :  ");
		model.addAttribute("msg", "화요일");
		return "day0127/hello";
	}//method
	
	@GetMapping("/helloMsg")
	public String helloMsg(Model model) {
		System.out.println("******hello method 호출 ***** :  ");
		model.addAttribute("msg", "화요일");
		return "day0127/hello";
	}//method
	
}//class
