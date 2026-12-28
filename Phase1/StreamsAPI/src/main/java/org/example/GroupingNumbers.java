package org.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GroupingNumbers {

        //input = 45,5,6,5,7,88,101,103,102,101,87,86,8,10,11,9,12,89,90,91
        //output = 5-12,45,86-91,101-103

    public void doProcess()
    {
        List<Integer> randomNumbers = Arrays.asList( 45,5,6,5,7,88,101,103,102,101,87,86,8,10,11,9,12,89,90,91);
        System.out.println("Starting the process....");
        Collections.sort(randomNumbers);
        int start = 0, end = 0;

        for (int i=0;i<randomNumbers.size();i++) {
            int current = randomNumbers.get(i);
            int value = checkSeq(randomNumbers, current+1);
            if (value > 0) {
                if (start == 0)
                    {
                        start = current;
                    }
                    end = value;
            } else {
                if (start > 0 && end > 0) {
                    System.out.println(start + " - " + end);
                }
                start = 0;
                end = 0;
                System.out.println(value);
            }
            }
    }

    public Integer checkSeq(List<Integer> randomNumbers,Integer n)
    {
        return randomNumbers.contains(n) ? n : 0;
    }
}