package first_lang;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ChatRunner implements CommandLineRunner {

	private final ChatModel chatModel;

	public ChatRunner(ChatModel chatModel) {
		this.chatModel = chatModel;
	}

	@Override
	public void run(String... args) {
		String response = chatModel.chat(UserMessage.from("Tell me about LangChain4j in one line")).aiMessage().text();
		System.out.println("AI RESPONSE: " + response);
	}
}
