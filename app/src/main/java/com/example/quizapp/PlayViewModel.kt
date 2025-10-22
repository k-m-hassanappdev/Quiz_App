package com.example.quizapp

import android.icu.text.AlphabeticIndex
import androidx.lifecycle.ViewModel
import com.example.quiz_app.LocalDataSource
import com.example.quiz_app.Quiz

class PlayViewModel : ViewModel() {
    private var quizlist = LocalDataSource.questions
    private var currentIndex = 0
    private var score = 0


    // বর্তমান প্রশ্ন রিটার্ন করবে
    fun getCurrentQuestion() : Quiz{

        return quizlist[currentIndex]
    }

    // পরের প্রশ্ন রিটার্ন করবে, আর যদি শেষ হয় তাহলে null
    fun getNextQuestion() : Quiz?{

        currentIndex++
        return  if (currentIndex< quizlist.size){
            quizlist[currentIndex]
        }else{
            null
        }
    }

    // সঠিক উত্তর চেক করবে
    fun checkAnswer(selectedIndex: Int){

        val currentQuiz = quizlist[currentIndex]

        if (selectedIndex == currentQuiz.correctAnswerIndex){
            score++
        }else{
            score-=1
        }
    }

    // মোট স্কোর রিটার্ন করবে
    fun getScore(): Int{
        return  score
    }
}