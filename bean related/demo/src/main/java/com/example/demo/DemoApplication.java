package com.example.demo;

import org.springframework.boot.autoconfigure.SpringBootApplication;
//import com.example.demo.config.JavaBasedConfig;
//import com.example.demo.config.XmlBasedConfig;
//import org.springframework.boot.SpringApplication;
//import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

//		1. using xml file directly
//		ApplicationContext appContext = new ClassPathXmlApplicationContext("beans.xml");
//		appContext.getBean("carBean", Lambo.class).horn();

//		2. using xml based config
//		ApplicationContext appContext = new AnnotationConfigApplicationContext(XmlBasedConfig.class);
//		appContext.getBean("carBean", Lambo.class).horn();

//		3. using java based config (using @Bean and @Configuration)
//		ApplicationContext appContext = new AnnotationConfigApplicationContext(JavaBasedConfig.class);
//		appContext.getBean("carBean", Car.class).horn();

//		4. using @Component using @SpringBootApplication
//		ApplicationContext appContext = SpringApplication.run(DemoApplication.class, args);
//		appContext.getBean("carBean", Car.class).horn();

//		5. programmatically registering and getting that bean
		AnnotationConfigApplicationContext appContext = new AnnotationConfigApplicationContext();
		appContext.registerBean("carBean", Lambo.class);
		appContext.refresh();
		appContext.getBean("carBean", Car.class).horn();

	}

}
