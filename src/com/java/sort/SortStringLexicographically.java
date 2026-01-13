package com.java.sort;

import java.util.Arrays;
import java.util.Comparator;

/*
Sort String Lexicographically
Rule: If one String is a complete prefix of another then the longer string comes first
Example -
Input - {bat, batman, apple, app, prabhat, prabhatRanjan}
Output -  {apple, app, batman, bat, prabhatRanjan, prabhat}

Key concept :
1. if a string is a prifix of b then return b.length() - a.length()
2. if b Strign is a prefix of a then return a.length() - b.length()
3. otherwise return - normal lexicographical comparison
 */
public class SortStringLexicographically {

    public static void main(String[] args) {
            String[] arr = {
                    "bat", "batman", "apple", "app", "prabhat", "prabhatRanjan"
            };

            Arrays.sort(arr, new Comparator<String>() {
                @Override
                public int compare(String o1, String o2) {

//                    // If o1 is prefix of o2, longer one first
//                    if (o2.startsWith(o1)) {
//                        return -1;
//                    }
//
//                    // If o2 is prefix of o1, longer one first
//                    if (o1.startsWith(o2)) {
//                        return 1;
//                    }
//
//                    // Otherwise, normal lexicographical order
//                    return o1.compareTo(o2);

                    int minlength = Math.min(o1.length(), o2.length());

                    for (int i = 0; i < minlength; i++) {
                        if(o1.charAt(i) != o2.charAt(i)) {
                            return o1.charAt(i) - o2.charAt(i);
                        }
                    }

                    // if all characters are same, till minlength
                    if(o1.length() != o2.length()){
                        return o2.length() - o1.length(); // longer first
                    }

                    return 0;
                }
            });

            System.out.println(Arrays.toString(arr));
    }
}
