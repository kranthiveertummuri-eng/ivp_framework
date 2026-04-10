package utils;

import lombok.ToString;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

@ToString
public class RandomUtil {
    private final int generateCount;

    public RandomUtil(int min, int max) {
        generateCount = (int) (Math.random() * ((max - min) + 1)) + min;
    }

    public static <T> List<T> getRandomSubList(List<T> list, int newSize) {
        list = new ArrayList<>(list);
        Collections.shuffle(list);
        return list.subList(0, newSize);
    }

    public static <T> T getRandomListElement(List<T> list) {
        return list.get(new Random().nextInt(list.size()));
    }

    public static String getRandomString() {
        return RandomStringUtils.randomAlphanumeric(15);
    }

    public static String getRandomString(int size) {
        return RandomStringUtils.randomAlphanumeric(size);
    }

    public Integer getValue() {
        return generateCount;
    }
}