	package kr.co.sist;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import kr.co.sist.interceptor.MyInterceptor;
import kr.co.sist.interceptor.MyInterceptor2;
import kr.co.sist.interceptor.SessionInterceptor;


/**
 * WebMvcConfigurer : 정적 리소스 매핑, 인터셉터 등록, CORS 설정 등이 가능함
 * 배포 후에도 HDD 파일에 접근할 수 있게 매핑.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer{

	//1. config 클래스를 만들고 생성한 인터셉터를 의존성 주입
	@Autowired
	private MyInterceptor myinterceptor;
	
	@Autowired
	private MyInterceptor2 myinterceptor2;

	@Autowired
	private SessionInterceptor sessionInterceptor;
	
	@Value("${user.addPath}")
	private List<String> addPath;
	@Value("${user.excludePath}")
	private List<String> excludePath;
	
	//2.인터셉터를 등록하는 메서드를 오버라이드
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		//3. 인터셉터레지스트리에 내가 만든 인터넵터를 등록한다.
		//4. 인터셉터가 동작할 경로 등록
		//5. 인터셉터가 동작하지 않을 경로 등록
		
//		registry.addInterceptor(myinterceptor) //동작할 인터셉터
//		.addPathPatterns(addPath) //인터셉터가 동작할 경로("/동작할경로" "/동작할경로/ ** )
//		.excludePathPatterns(excludePath); //인터셉터가 동작하지 않을 경로
//
//		registry.addInterceptor(myinterceptor2) //동작할 인터셉터
//		.addPathPatterns(addPath) //인터셉터가 동작할 경로("/동작할경로" "/동작할경로/ ** )
//		.excludePathPatterns(excludePath); //인터셉터가 동작하지 않을 경로
//		
		registry.addInterceptor(sessionInterceptor) //동작할 인터셉터
		.addPathPatterns(addPath) 
		.excludePathPatterns(excludePath);
	}

	//propertie 설정 파일에 있는 업로드 디렉토리 설정 경로값을 가져온다.
	@Value("${user.upload-dir}")
	private String uploadDir;

	/**
	 *HDD의 경로를 Web Broswer에서 인식할 수 있도록 정적 리소스 매핑
	 */
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {

		registry.addResourceHandler("/upload/**").addResourceLocations("file:///"+uploadDir);
		//웹브라우저에서 사용할(매핑할) 이름 : 정적 리소스로 컨트롤러를 안 거치고 서비스된다.
		//HDD의 실제 경로 : file 프로토콜로 이 디렉터리를 건드리겠다.
		//file 프로토콜(운영체제에서 파일에 접근할 때 사용하는 프로토콜)
	}

}//class
