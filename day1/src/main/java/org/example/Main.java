package org.example;

import java.util.*;

public class Main {

    private static final String FILE_PATH = "/input.txt";

    public static void main(String[] args) {

        final HashMap<Integer,Integer> map = generateFreqMap(parseInput());
        final List<Integer> sortedList = sortByFrequency(map);
        final List<Integer> mostFreq = getFirstN(sortedList.reversed(), 3);
        final List<Integer> leastFreq = getFirstN(sortedList, 3);

        System.out.printf("Part 1: %s%n", product(mostFreq));
        System.out.printf("Part 2: %s%n", product(leastFreq));
    }

    private static int[] parseInput() {
        var in = Main.class.getResourceAsStream(FILE_PATH);
        if (in == null) {
            throw new IllegalStateException(FILE_PATH + " not found on classpath");
        }

        List<Integer> values = new ArrayList<>();
        try (Scanner reader = new Scanner(in)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (!line.isEmpty()) {
                    values.add(Integer.parseInt(line));
                }
            }
        }
        return values
                .stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }

    private static List<Integer> sortByFrequency(HashMap<Integer,Integer> map) {
        return map.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .map(Map.Entry::getKey)
                .toList();
    }

    private static HashMap<Integer,Integer> generateFreqMap(int[] inputList) {
        final HashMap<Integer,Integer> map = new HashMap<>();

        for (int i : inputList) {
            map.merge(i, 1, Integer::sum);
        }
        return map;
    }

    private static List<Integer> getFirstN(List<Integer> list, int n) {
        return list
                .stream()
                .limit(n)
                .toList();
    }

    private static int product(List<Integer> vals) {
        int product = vals.getFirst();
        for (int i = 1; i < 3; i++) {
            product = product * vals.get(i);
        }
        return product;
    }
}