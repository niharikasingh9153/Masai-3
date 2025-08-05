package com.masai.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApi {
    public void evenNumbers(){
        List<Integer> numbers = Arrays.asList(2, 4, 5, 6, 7);
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(evenNumbers);
    }

}
