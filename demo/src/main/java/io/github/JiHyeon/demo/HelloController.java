package io.github.JiHyeon.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HelloController {
	
	@GetMapping("/") // localhost:8080/ 경로로 들어오는 GET 요청을 처리
	/*@GetMapping, @PostMapping, @PutMapping, @DeleteMapping @PatchMapping method*/
	
    public String hello() {
        return "Hello, Spring Boot is running!";
    }
}


/*
 * 
 * 
 * @Controller 
 * public class HelloController {
 * 
 * @GetMapping("/") 
 * public String hello() { 
 * return "hello"; // "hello.html" 파일을 찾아서 페이지로 띄워줌 
 * 	}
 * }
 */