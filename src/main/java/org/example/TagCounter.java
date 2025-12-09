package org.example;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.net.URL;
import java.util.*;

public class TagCounter {

    public static Map<String, Integer> gather(URL link) throws Exception {
        Map<String, Integer> result = new HashMap<>();

        Document doc = Jsoup.connect(link.toString())
                .userAgent("Mozilla/5.0")
                .get();

        for (Element tag : doc.getAllElements()) {
            String tagName = tag.tagName();

            if (!tagName.startsWith("#")) {
                String formatted = "<" + tagName + ">";
                result.put(formatted, result.getOrDefault(formatted, 0) + 1);
            }
        }

        return result;
    }

    public static void printByFrequency(URL webUrl) throws Exception {
        Map<String, Integer> collected = gather(webUrl);

        collected.entrySet().stream()
                .sorted((x, y) -> Integer.compare(y.getValue(), x.getValue()))
                .forEach(entry ->
                        System.out.println(entry.getKey() + " => " + entry.getValue())
                );
    }
}
