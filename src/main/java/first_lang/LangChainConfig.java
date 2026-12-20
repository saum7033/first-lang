package first_lang;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LangChainConfig {

	@Bean
	public ChatModel chatModel(@Value("${openai.api-key}") String apiKey,
							   @Value("${openai.model:gpt-4o-mini}") String modelName) {
		return OpenAiChatModel.builder()
				.apiKey(apiKey)
				.modelName(modelName)
				.build();
	}
}