package com.koseksi.myactivities.ai.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koseksi.myactivities.ai.dto.KoseksiAIChatRequest;
import com.koseksi.myactivities.ai.dto.KoseksiAIChatResponse;
import com.koseksi.myactivities.ai.service.KoseksiAIChatService;

@RestController
@RequestMapping(path = "/ai/chat")
public class KoseksiAIChatController {
	
	private final KoseksiAIChatService koseksiAIChatService;
	
	public KoseksiAIChatController(KoseksiAIChatService koseksiAIChatService) {
		this.koseksiAIChatService = koseksiAIChatService;
	}
	
	@PostMapping
	public KoseksiAIChatResponse getChatResponse(@RequestBody KoseksiAIChatRequest chatRequest) {
		return this.koseksiAIChatService.generateChatResponse(chatRequest.question());
	}

}
