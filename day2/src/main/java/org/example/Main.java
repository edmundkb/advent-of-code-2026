package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {

    private static final String ORDER = "roygbv";

    public static void main(String[] args) {
        final String input = readFile();
        final Map<Character,Integer> freqMap = buildFreqMap(input.toCharArray());
        final Map<Character,Integer> locationMap = buildLocationMap();
        final String maximalOrder = orderMaxxing(freqMap, locationMap);
        final int originalJourney = calculateJourney(locationMap, input);
        final int maxJourney = calculateJourney(locationMap, maximalOrder);

        System.out.printf("Part 1: %s%n", originalJourney);
        System.out.printf("Part 2: %s%n", maxJourney);
    }

    //red (r), orange (o), yellow (y), green (g), blue (b), and violet (v)

    private static Map<Character,Integer> buildLocationMap() {
        final char[] charArray = ORDER.toCharArray();
        Map<Character,Integer> map = new HashMap<>();

        for (int i = 0; i < ORDER.length(); i++) {
            map.put(charArray[i], i+1);
        }
        return map;
    }

    private static int calculateJourney(Map<Character,Integer> map, String input) {
        char[] inputArray = input.toCharArray();
        final int firstStep = map.get(inputArray[0]) - 1;
        int steps = firstStep == 0 ? map.size() : firstStep;

        for (int i = 1; i < input.length(); i++) {
            final int startingVal = map.get(inputArray[i-1]);
            final int nextVal = map.get(inputArray[i]);
            steps = calculateSteps(startingVal, nextVal, steps, map);
        }
        return steps;
    }

    private static Map<Character,Integer> buildFreqMap(char[] input) {
        final Map<Character,Integer> map = new HashMap<>();

        for (char c : input) {
            map.merge(c, 1, Integer::sum);
        }
        return map;
    }

    private static String orderMaxxing(Map<Character,Integer> freqMap, Map<Character,Integer> locationMap) {
        final StringBuilder output = new StringBuilder();
        final char[] order = ORDER.toCharArray();
        char curr = order[0];
        if (!freqMap.containsKey(order[0])) {
            for (int i = order.length - 1; i > 0; i--) {
                if (freqMap.containsKey(order[i])) {
                    curr = order[i];
                }
            }
        }

        int position = locationMap.get(curr) - 1;

        while (!freqMap.isEmpty()) {
            for (int i = 0; i < freqMap.get(curr); i++) {
                output.append(curr);
            }
            freqMap.remove(curr);

            if (position == 0) {
                position = order.length - 1;
            } else {
                for (int i = position - 1; i > 0; i--) {
                    if (freqMap.containsKey(order[i])) {
                        position = i;
                        break;
                    }
                }
            }
            curr = order[position];
        }

        return output.toString();
    }

    private static int calculateSteps(int startingVal, int nextVal, int steps, Map<Character, Integer> map) {
        if (startingVal > nextVal) {
            steps += map.size() - startingVal + nextVal;
        } else if (startingVal < nextVal) {
            steps += nextVal - startingVal;
        } else {
            steps += map.size();
        }
        return steps;
    }

    private static String readFile() {
        File myObj = new File("day2/src/main/resources/input.txt");
        String data = "";
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                data = myReader.nextLine();
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        return data;
    }
}