package com.springailangchain.app.service;

import com.springailangchain.app.model.dto.BookModel;
import com.springailangchain.app.model.dto.ChatRequest;

public interface LangChainService {
    String chatResponse(ChatRequest request);
    BookModel getBookModelFromText(String question);
}
