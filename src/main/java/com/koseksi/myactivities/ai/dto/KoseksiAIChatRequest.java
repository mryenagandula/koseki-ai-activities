package com.koseksi.myactivities.ai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record KoseksiAIChatRequest(

        @NotBlank(message = "Question cannot be empty")
        @Size(max = 4000, message = "Question is too long")
        String question

) {}
