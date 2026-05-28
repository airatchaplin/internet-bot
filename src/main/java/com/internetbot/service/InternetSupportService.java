package com.internetbot.service;

import com.internetbot.agent.InternetSupportAgent;
import com.internetbot.model.QuestionAnswer;
import com.internetbot.store.QaStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InternetSupportService {

    private final InternetSupportAgent agent;
    private final QaStore qaStore;

    public InternetSupportService(InternetSupportAgent agent, QaStore qaStore) {
        this.agent = agent;
        this.qaStore = qaStore;
    }

    public QuestionAnswer processQuestion(String question) {
        String answer = agent.answer(question);
        QuestionAnswer qa = new QuestionAnswer(question, answer);
        qaStore.add(qa);
        return qa;
    }

    public List<QuestionAnswer> getHistory() {
        return qaStore.getAll();
    }

    public void clearHistory() {
        qaStore.clear();
    }
}
