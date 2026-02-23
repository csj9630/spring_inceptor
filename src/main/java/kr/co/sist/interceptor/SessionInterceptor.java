package kr.co.sist.interceptor;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class SessionInterceptor implements HandlerInterceptor{

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		boolean flag=false;
		System.out.println("1.preHandle : 요청이 컨트롤러에 도달하기 전 실행");
		
		//1.세션 얻기
		HttpSession session =request.getSession();
		Object obj = session.getAttribute("userId");
		System.out.println("세션에서 얻어온 값 : "+ obj);
		
		
		//*** 통제하는 변수 flag는 하나만 만들어서 사용하기
		
		flag = obj!=null; // 로그인 상태
		//*** 여기서 세션값이 안나오면 다른 view로 보내는 등의 일을 할 수 있다.
		//세션값이 없는 경우(로그인 안함, 로그인 시간 너무 지남) 다음으로 못 가게 한다.
		if(flag) {
			System.out.println("세션에서 얻어온 값 : "+ obj);
			response.sendRedirect("http://localhost:8080/login/loginFrm");
		}//end if
		
		return flag;
	}//method

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable ModelAndView modelAndView) throws Exception {

		System.out.println("2postHandle : 컨트롤러 실행 후 view 랜더링 전 실행");
	
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable Exception ex) throws Exception {
		System.out.println("2afterCompletion : 요청 완료 후 실행 ");
	}

}//class
