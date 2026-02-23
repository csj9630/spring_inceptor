package kr.co.sist.day0127;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/day0127")
@Controller
public class ReqController {

	@GetMapping("/req1")
	public String hello() {
		System.out.println("******hello method 호출 ***** :  ");
		return "day0127/req1";
	}//method
	
	@GetMapping("/req2")
	public String helloMsg() {
		return "day0127/req2";
	}//method
	
}//class
