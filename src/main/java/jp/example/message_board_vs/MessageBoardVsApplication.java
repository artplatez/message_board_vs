package jp.example.message_board_vs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan
public class MessageBoardVsApplication {

	public static void main(String[] args) {
		SpringApplication.run(MessageBoardVsApplication.class, args);
	}

}
