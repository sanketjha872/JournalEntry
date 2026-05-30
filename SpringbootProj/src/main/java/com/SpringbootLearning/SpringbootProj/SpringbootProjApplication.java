package com.SpringbootLearning.SpringbootProj;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class SpringbootProjApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootProjApplication.class, args);
	}

	@Bean
	CommandLineRunner test(
			@Value("${server.port:NOT_FOUND}") String port,
			@Value("${spring.data.mongodb.uri:NOT_FOUND}") String uri) {

		return args -> {
			System.out.println("PORT = " + port);
			System.out.println("URI = " + uri);
		};
	}
	@Bean
	public PlatformTransactionManager add(MongoDatabaseFactory dbFactory){
		return new MongoTransactionManager(dbFactory);
	}

}
