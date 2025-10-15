package com.springailangchain.app.controller;

import com.springailangchain.app.model.dto.BookModel;
import com.springailangchain.app.model.dto.ChatRequest;
import com.springailangchain.app.model.dto.ChatResponse;
import com.springailangchain.app.service.LangChainService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LangChainController {
    private final LangChainService langChainService;

    public LangChainController(LangChainService langChainService) {
        this.langChainService = langChainService;
    }

    @PostMapping
    public ChatResponse getChatResponse(@RequestBody ChatRequest request) {
        return new ChatResponse(langChainService.chatResponse(request));
    }
    @PostMapping("/book")
    public BookModel getBookModelFromText(@RequestBody ChatRequest request) {
        return langChainService.getBookModelFromText(request.question());
    }
}
