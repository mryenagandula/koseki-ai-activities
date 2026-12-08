package com.koseksi.myactivities.ai.service.impl;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.koseksi.myactivities.ai.dto.KoseksiAIChatResponse;
import com.koseksi.myactivities.ai.service.KoseksiAIChatService;

@Service
public class KoseksiAIChatServiceImpl implements KoseksiAIChatService {
	private final ChatClient chatClient;

	public KoseksiAIChatServiceImpl(ChatClient chatClient) {
		super();
		this.chatClient = chatClient;
	}

	@Override
	public KoseksiAIChatResponse generateChatResponse(String question) {
		try {
			return new KoseksiAIChatResponse(
					chatClient
						.prompt()
						.system("""
						You are a helpful AI assistant.
						Provide clear and accurate answers.
						Explain technical concepts using
						practical examples.
						""").user(question)
						.call()
						.content()
					);
		} catch (Exception e) {
			
		}
		return null;
	}

}
