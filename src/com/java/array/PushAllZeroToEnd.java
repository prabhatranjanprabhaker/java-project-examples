package com.java.topic.array;
import java.util.Arrays;

/*
You are given an integer array of size N .
You have to push all zeroes to the end of the array and  order of rest of the elements remains same .
 */
public class PushAllZeroToEnd {

    public static void main(String[] args) {
        int[] arr = {0, 2, 4, 0, 9, 8, 0, 12};
        movetozero(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void movetozero(int[] arr){
        int position = 0;
        // first move all non-zero element to the front
        for (int i=0; i < arr.length; i++){
            if(arr[i] != 0){
                arr[position++] = arr[i];
            }
        }
        //fill remaining positions with zeroes
        while(position < arr.length){
            arr[position++] = 0;
        }
    }
}
