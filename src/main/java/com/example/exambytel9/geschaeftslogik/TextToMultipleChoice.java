package com.example.exambytel9.geschaeftslogik;

import java.util.ArrayList;

public class TextToMultipleChoice {


    String multipleChoice;

    public TextToMultipleChoice(String multipleChoice){
        this.multipleChoice = multipleChoice;
    }


    public ArrayList<String> getMultipleChoice(){

        ArrayList<String> listChoices = new ArrayList<>();

        if(multipleChoice == null || multipleChoice.isEmpty()){
            return listChoices;
        }

        for (String item : multipleChoice.split(",")) {
            listChoices.add(item);
        }

        return listChoices;


    }


}
