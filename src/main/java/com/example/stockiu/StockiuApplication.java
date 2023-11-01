package com.example.stockiu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@SpringBootApplication
public class StockiuApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockiuApplication.class, args);
	}


	/**
	 * Swagger UI configuration for API docs
	 */
	@Bean
	public Docket apiDocs() {
		return new Docket(DocumentationType.SWAGGER_2).select()
				.apis(RequestHandlerSelectors.basePackage("com.example.petie.controller"))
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

	@Configuration
	@EnableWebMvc
	public class CorsConfig implements WebMvcConfigurer {

		@Override
		public void addCorsMappings(CorsRegistry registry) {
			registry.addMapping("/api/**")
					.allowedOrigins("http://localhost:8081")
					.allowedMethods("GET", "POST", "PUT", "DELETE")
					.allowCredentials(true);
//					.allowedHeaders("Authorization");
		}
	}

}
