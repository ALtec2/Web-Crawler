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
		ArrayList<String> visitedPage = new ArrayList<>();
		html.add("https://en.wikipedia.org/wiki/Main_Page");//starter page
		
		int count = 0;
		int listCount = 0;

		//connecting to a page

		Document doc = Jsoup.connect(html.get(0)).get();
		visitedPage.add(html.remove(0));
		while(!(html.isEmpty()&&count != 0)){
			//search for links
			Elements links = doc.select("a[href]");

			//save links
			for(Element link : links){
				html.add(link.absUrl("href"));
				//System.out.println(link.absUrl("href"));
			}

			//remove visited page

			for(String s : html){
				for(String v: visitedPage){
					if(s.equals(v)){
						html.remove(listCount);
						listCount--;
						break;
					}
				}
				listCount ++;
			}
 
			doc = Jsoup.connect(html.get(0)).get();
			visitedPage.add(html.remove(0));
			count++;
			System.out.println(count);
		}

	}
}
