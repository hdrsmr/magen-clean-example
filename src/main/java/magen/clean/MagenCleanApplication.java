package magen.clean;

import lombok.extern.log4j.Log4j2;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;

@SpringBootApplication
@Log4j2
@EnableTransactionManagement
public class MagenCleanApplication implements CommandLineRunner {

	@Transactional
	public static void main(String[] args) {
		SpringApplication.run(MagenCleanApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

	}
}
