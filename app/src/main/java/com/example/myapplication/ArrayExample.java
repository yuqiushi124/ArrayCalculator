package com.example.myapplication;

import android.util.Log;

public class ArrayExample {

    private int[] arrayA;
    private int[] arrayB;

    private int max;
    private int min;

    private int sum, difference, product;
    private float division;

    public ArrayExample(int[] array1, int[] array2){
        this.arrayA = array1;
        this.arrayB = array2;
    }

    private void findMax(){
        this.max = this.arrayA[0];
        for(int value:this.arrayA){
            if(value > this.max){
                Log.d("ArrayExample.findMax", "value: " + value + " Max:" + this.max);
                this.max = value;
            }
        }
    }

    private void findMin(){
        this.min = this.arrayB[0];
        for(int value:this.arrayB){
            if(value < this.min){
                this.min = value;
            }
        }
    }

    private void sum(){
        this.sum = this.max + this.min;
    }

    private void different(){
        this.difference = this.max - this.min;
    }

    private void multiply(){
        this.product = this.max * this.min;
    }

    private void divide(){
        this.division = (float)this.max / (float)this.min;
    }

    public void displayResult(){
        this.findMin();
        this.findMax();
        this.sum();
        this.different();
        this.multiply();
        this.divide();
        System.out.println("Max is " + this.max);
        System.out.println("Min is " + this.min);
        System.out.println("Sum is " + this.sum);
        System.out.println("Difference is " + this.difference);
        System.out.println("Product is " + this.product);
        System.out.printf("Division result is %.2f %.1f",this.division, this.division);

    }

    public String getResult(){
        this.findMin();
        this.findMax();
        this.sum();
        this.different();
        this.multiply();
        this.divide();

        String result = "";
        result += "Max is " + this.max + "; ";
        result += "Min is " + this.min;


        return result;
    }
}

