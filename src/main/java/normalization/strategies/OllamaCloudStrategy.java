package normalization.strategies;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

import types.OllamaResponse;
import types.ProviderResponse;
import types.SynapSysMessage;

public class OllamaCloudStrategy implements FMP_Strategy {
    private static final String IGNORED_API_KEY = "ollama"; 
    private static final String cloudUrl = "https://api.ollama.com/v1"; 

    private final SynapSysMessage synapSysMessage;
    private final OpenAIClient client;

    public OllamaCloudStrategy(SynapSysMessage synapSysMessage) {
        this.synapSysMessage = synapSysMessage;
        this.client = OpenAIOkHttpClient.builder()
                .baseUrl(cloudUrl)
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