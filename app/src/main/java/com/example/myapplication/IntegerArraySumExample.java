package com.example.myapplication;

public class IntegerArraySumExample {

    private String arrayStr;
    public IntegerArraySumExample(String arrayStr){
        this.arrayStr = arrayStr;
    }

    public int getSumResult(){
        /*
            SPLIT with ','
            TRANSFER string array to number array // integer.parse, double.parse
            FILTER positive numbers
            SUM positive numbers;
         */

        int sum = 0;
        String[] strings = this.arrayStr.split(",");
        for(String s:strings){
            int v = Integer.parseInt(s);
            if( v > 0 ) {
                sum += v;
            }
        }

        return sum;
    }
}
