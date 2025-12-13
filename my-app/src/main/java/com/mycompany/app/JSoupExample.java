
package com.mycompany.app;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class JSoupExample {
    public static void main(String[] args) {
        String html = "<html><body><p>Hello!</p></body></html>";
        Document doc = Jsoup.parse(html);
        System.out.println(doc.selectFirst("p").text());
    }
}
