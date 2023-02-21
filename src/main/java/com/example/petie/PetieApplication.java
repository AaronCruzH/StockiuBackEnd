package com.example.petie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@SpringBootApplication
public class PetieApplication {

	public static void main(String[] args) {
		SpringApplication.run(PetieApplication.class, args);
	}


	/**
	 * Swagger UI configuration for API docs
	 */
	@Bean
	public Docket apiDocs() {
		return new Docket(DocumentationType.SWAGGER_2).select()
				.apis(RequestHandlerSelectors.basePackage("com.onair.applicationintake.controller"))
				.paths(PathSelectors.regex(".*"))
				.build()
				.apiInfo(new ApiInfo(
						"Web Services Backend",
						"Educational Spring Project.",
						"1.0.0",
						null,
						null,
						null,
						null
				));
	}

}
