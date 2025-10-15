package com.springailangchain.app.service;

import com.springailangchain.app.model.dto.BookModel;
import com.springailangchain.app.model.dto.ChatRequest;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.openai.OpenAiChatModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LangChainServiceImpl implements LangChainService {
    private final Assistant assistant;

    public LangChainServiceImpl(Assistant assistant) {
        this.assistant = assistant;
    }


    @Override
    public String chatResponse(ChatRequest question){
        return assistant.chat(question.userId(), question.question());
    }

    @Override
    public BookModel getBookModelFromText(String question) {
        var popularGenres = List.of("Fiction", "Mystery", "Romance", "Science Fiction", "Fantasy", "Thriller", "Historical Fiction", "Young Adult", "Non-Fiction", "Biography");
        return assistant.extractBookFromText(question, popularGenres);
    }
    /*public String chatResponse(ChatRequest question) {
        List<ChatMessage> messages = new ArrayList<>();
        messages.add(UserMessage.userMessage(question.question()));
        messages.add(SystemMessage.systemMessage("Response in Hindi"));
        var response = model.chat(messages);
        return response.aiMessage().text();
    }*/

}
