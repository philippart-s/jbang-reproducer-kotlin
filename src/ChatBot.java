//JAVA 26+
//DEPS com.openai:openai-java:4.52.0

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

void main() {
  OpenAIClient client = OpenAIOkHttpClient.builder()
      .baseUrl("baseUrl")
      .apiKey("token")
      .build();
}

