// import all of Jsoup parts
import org.jsoup.Jsoup;
import org.jsoup.nodes.*;
import org.jsoup.helper.*;
import org.jsoup.parser.*;
import org.jsoup.safety.*;
import org.jsoup.select.*;

// the jsoup needs a exceptions
import java.io.IOException;

//array list for fun
import java.util.ArrayList;

public class webCrawler{
	public static void main(String[] args) throws IOException{
		ArrayList<String> html = new ArrayList<>();
		html.add("https://en.wikipedia.org/wiki/Main_Page");//starter page

		//connecting to a page

		Document doc = Jsoup.connect(html.get(0)).get();
		

		//search for links


		//save links

		//visit links

		//saved visited links

		//reroll

	}
}