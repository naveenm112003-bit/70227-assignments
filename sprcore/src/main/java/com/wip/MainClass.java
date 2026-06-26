package com.wip;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.wip.config.AppConfig;
import com.wip.controller.ProductController;

public class MainClass {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
		
		context.register(AppConfig.class);
		context.refresh();
		
		ProductController controller = context.getBean(ProductController.class);
		controller.displayProduct();
		
		context.close();
		

	}

}
