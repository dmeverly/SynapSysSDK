package types;

import com.openai.models.chat.completions.ChatCompletion;

public class OllamaResponse implements ProviderResponse {
    private final ChatCompletion chatCompletion;

    public OllamaResponse(ChatCompletion chatCompletion) {
        this.chatCompletion = chatCompletion;
    }

    @Override
    public SynapSysMessage convertToSynapSysMessage() {
        if (chatCompletion == null || chatCompletion.choices().isEmpty()) {
            return new SynapSysMessage("ollama", "", "Error: No response received from Ollama.");
        }

        String generatedText = chatCompletion.choices()
                .get(0)
                .message()
                .content()
                .orElse("");

        return new SynapSysMessage("ollama", "", generatedText);
    }
}