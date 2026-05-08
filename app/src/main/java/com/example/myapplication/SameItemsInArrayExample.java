package com.example.myapplication;

import java.util.ArrayList;

public class SameItemsInArrayExample {
    private String arrayStr1;
    private String arrayStr2;

    public SameItemsInArrayExample(String arrayStr1, String arrayStr2){
        this.arrayStr1 = arrayStr1;
        this.arrayStr2 = arrayStr2;
    }

    public ArrayList<Integer> findSameItems(){
        int[] intArray1 = this.toIntArray(this.arrayStr1);
        int[] intArray2 = this.toIntArray(this.arrayStr2);

        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for(int i:intArray1){
            for(int j: intArray2) {
                if(i == j && !arrayList.contains(i)){
                    arrayList.add(i);
                }
            }
        }

        return arrayList;
    }

    private int[] toIntArray(String s){
        String[] strs1 = s.split(",");
        int[] int1 = new int[strs1.length];
        int j = 0;
        for(String s1: strs1){
            int i = Integer.parseInt(s1);
            int1[j++] = i;
        }

        return int1;
    }
}
