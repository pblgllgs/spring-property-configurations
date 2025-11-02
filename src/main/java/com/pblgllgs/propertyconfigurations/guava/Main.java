package com.pblgllgs.propertyconfigurations.guava;

import com.google.common.base.CharMatcher;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        Table<String, String, Integer> universityCourseSeats = HashBasedTable.create();
        universityCourseSeats.put("Computer Science", "CS101", 30);
        universityCourseSeats.put("Computer Science", "CS102", 35);
        universityCourseSeats.put("Mathematics", "MA101", 25);

        System.out.println(universityCourseSeats.get("Computer Science", "CS102")); // Outputs 30


        ImmutableMap<Object, Object> food = ImmutableMap.builder()
                .put("Fruit", "Apple")
                .put("Dessert", "Waffle")
                .put("Veggies", "Spinach")
                .put("Dairy Product", "Cheese")
                .build();
        String result = Joiner.on(",")
                .withKeyValueSeparator("::")
                .join(food);
        System.out.println(result);

        String sample1 = "Opera refers to a dramatic art form, originating in Europe";
        CharMatcher matcher = CharMatcher.anyOf("aeiou");
        int result2 = matcher.countIn(sample1);
        System.out.println(result2);
        String input = " hello world ";
        String output = CharMatcher.is(' ').trimAndCollapseFrom(input, '-');
        System.out.println(output);

        String sample2 = "Opera refers to a dramatic art form, " +
                "originating in Europe in which the emotional " +
                "content is conveyed to the audience as much " +
                "through music, both vocal and instrumental, " +
                "as it is through the lyrics. By contrast, " +
                "in musical theater an actor’s dramatic performance is primary, " +
                "and the music plays a lesser role. The drama in opera " +
                "is presented using the primary elements of theater " +
                "such as scenery, costumes, and acting. However, the " +
                "words of the opera, or libretto are sung rather " +
                "than spoken. The singers are accompanied by a " +
                "musical ensemble ranging from a small instrumental " +
                "ensemble to a full symphonic orchestra.";

        Multiset<Character> letters = sample2.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> !c.equals(' '))
                .collect(Collectors.toCollection(HashMultiset::create));
        System.out.println(letters);


        String sample3 = "Opera refers to a dramatic art form, " +
                "originating in Europe in which the emotional " +
                "content is conveyed to the audience as much " +
                "through music, both vocal and instrumental, " +
                "as it is through the lyrics. By contrast, " +
                "in musical theater an actor’s dramatic performance is primary, " +
                "and the music plays a lesser role. The drama in opera " +
                "is presented using the primary elements of theater " +
                "such as scenery, costumes, and acting. However, the " +
                "words of the opera, or libretto are sung rather " +
                "than spoken. The singers are accompanied by a " +
                "musical ensemble ranging from a small instrumental " +
                "ensemble to a full symphonic orchestra.";

        List<String> words = Arrays.stream(sample3.split(" "))
                .collect(Collectors.toList());
        Multimap<Character, String> wordWithFirstLetter = Multimaps.index(words,w -> w.charAt(0));
        System.out.println(wordWithFirstLetter);

        BiMap<Character, String> wordsWithMaxLengthPerChar = Arrays.stream(sample3.split(" "))
                .collect(Collectors.toMap(x -> x.charAt(0), x -> x, (a, b) -> {
                    if (a.length() > b.length())
                        return a;
                    else
                        return b;
                }, HashBiMap::create));
        String maxLengthWordWithGivenLetter = wordsWithMaxLengthPerChar.get('b');
        System.out.println(maxLengthWordWithGivenLetter);


        List<String> words1 = Arrays.stream(sample3.split(" "))
                .map(String::toLowerCase)
                .distinct()
                .collect(Collectors.toList());

        words1.sort(Ordering.natural());

        Ordering<String> customOrdering = Ordering.natural()
                .reverse()
                .onResultOf(getLength())
                .compound(Ordering.natural());
        words1.sort(customOrdering);
    }
    private static Function<String,Integer> getLength(){
        return new Function<String, Integer>() {
            public Integer apply(String word) {
                return word.length();
            }
        };
    }
}
