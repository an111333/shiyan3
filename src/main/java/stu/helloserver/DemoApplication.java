package stu.helloserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 启动类
 * 关键：通过 scanBasePackages 指定扫描包，解决 Controller 无法被识别的问题
 */
@SpringBootApplication(scanBasePackages = "stu.helloserver") // 这行配置是核心
public class DemoApplication {
	public static void main(String[] args) {
		// 启动 Spring Boot 应用
		SpringApplication.run(DemoApplication.class, args);
	}
}