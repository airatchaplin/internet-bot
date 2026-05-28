package com.internetbot.store;

import com.internetbot.model.QuestionAnswer;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class QaStore {

    private final List<QuestionAnswer> history = new ArrayList<>();

    public void add(QuestionAnswer qa) {
        history.add(qa);
    }

    public List<QuestionAnswer> getAll() {
        List<QuestionAnswer> reversed = new ArrayList<>(history);
        Collections.reverse(reversed);
        return reversed;
    }

    public void clear() {
        history.clear();
    }
}
