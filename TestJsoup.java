import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;

public class TestJsoup {
    public static void main(String[] args) throws IOException {
       String html = "<p>An <a href='https://example.com/'><b>example</b></a> link.</p>";
Document doc = Jsoup.parse(html);
Element link = doc.select("a").first();

String text = doc.body().text(); // "An example link"
String linkHref = link.attr("href"); // "https://example.com/"
String linkText = link.text(); // "example""

String linkOuterH = link.outerHtml(); 
    // "<a href="https://example.com"><b>example</b></a>"
String linkInnerH = link.html(); // "<b>example</b>"
System.out.println(linkText);
    }
}


