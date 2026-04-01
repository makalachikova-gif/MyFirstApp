package ru.kalachikova.droidquest;

public class Question {

    private int mTextResId;      //Идентификатор вопроса
    private boolean mAnswerTrue; //правильный ответ

    //Конструктор
    public Question(int textResId, boolean answerTrue) {
        mTextResId = textResId;
        mAnswerTrue = answerTrue;
    }

    //Геттеры
    public int getTextResId() {
        return mTextResId;
    }

    public boolean isAnswerTrue() {
        return mAnswerTrue;
    }

    //Сеттеры
    public void setTextResId(int textResId) {
        mTextResId = textResId;
    }

    public void setAnswerTrue(boolean answerTrue) {
        mAnswerTrue = answerTrue;
    }
}
