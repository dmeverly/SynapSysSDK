package normalization.strategies;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

import types.OllamaResponse;
import types.ProviderResponse;
import types.SynapSysMessage;

public class OllamaLocalStrategy implements FMP_Strategy {
    private static final String IGNORED_API_KEY = "ollama"; 

    private final SynapSysMessage synapSysMessage;
    private final OpenAIClient client;

    public OllamaLocalStrategy(SynapSysMessage synapSysMessage, int localPort) {
        this.synapSysMessage = synapSysMessage;
        this.client = OpenAIOkHttpClient.builder()
                .baseUrl("http://localhost:" + localPort + "/v1")
                .apiKey(IGNORED_API_KEY)
                .build();
    }

    @Override
    public ProviderResponse post() {
        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                .model(this.synapSysMessage.getModel())
                .addUserMessage(this.synapSysMessage.getMessage())
                .build();
        ChatCompletion chatCompletion = this.client.chat().completions().create(params);
        return new OllamaResponse(chatCompletion);
    }
}