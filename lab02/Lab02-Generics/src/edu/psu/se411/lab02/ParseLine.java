package edu.psu.se411.lab02;

public class ParseLine implements Transformer<String, Pair<String, Integer>> {

    @Override
    public Pair<String, Integer> transform(String line) {
        String[] parts = line.split(",");
        String name = parts[0].trim();
        int grade = Integer.parseInt(parts[1].trim());
        return Pair.of(name, grade);
    }
}