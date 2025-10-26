package blogging_platform;

import org.springframework.boot.SpringApplication;

public class TestBloggingPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.from(BloggingPlatformApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
