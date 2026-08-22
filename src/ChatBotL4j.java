//JAVA 26+
//DEPS dev.langchain4j:langchain4j:1.18.0
//DEPS dev.langchain4j:langchain4j-open-ai:1.18.0

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

void main() {
  ChatModel chatModel = OpenAiChatModel.builder()
      .baseUrl("foo")
      .apiKey("foo")
      .modelName("foo")
      .build();
}
