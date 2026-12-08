package com.koseksi.myactivities.ai.service;

import com.koseksi.myactivities.ai.dto.KoseksiAIChatResponse;

public interface KoseksiAIChatService {

	public KoseksiAIChatResponse generateChatResponse(String question);
}
