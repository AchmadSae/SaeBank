package com.sae.accounts;

import com.sae.accounts.dto.AccountsContactInfoDto;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;




@SpringBootApplication
@EnableConfigurationProperties(value = {AccountsContactInfoDto.class})
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "Accounts microservice REST API Documentation",
				description = "SaeBank Accounts microservice REST API Documentation",
				version = "v1",
				contact = @Contact(
						name = "Achmad Saepudin",
						email = "tutor@SaeBank.com",
						url = "https://www.SaeBank.com"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://www.SaeBank.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description =  "SaeBank Accounts microservice REST API Documentation",
				url = "https://www.SaeBank.com/swagger-ui.html"
		)
)
public class AccountsApplication {
	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
