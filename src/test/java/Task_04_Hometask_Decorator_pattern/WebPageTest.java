package Task_04_Hometask_Decorator_pattern;

import WebPage.WIdget;
import WebPage.WebPage;

public class WebPageTest {

	public static void main(String[] args) {
		
		// create widgets
		
		WIdget widget1= new WIdget(1, "search name");
		WIdget widget2= new WIdget(2,"form filling ");
		WIdget widget3= new WIdget(3, "contact details");
		
		//mobile page
		WebPage mobile= new WebPage(10, "MOBILE");
		mobile.addComponent(widget1);
		mobile.addComponent(widget2);
		
		//desktop
		WebPage desktop= new WebPage(20, "desktop");
		desktop.addComponent(widget1);
		desktop.addComponent(widget2);
		desktop.addComponent(widget3);
		
		
		System.out.println("Mobile page rank: "+mobile.getRank());
		
		System.out.println("desktop page rank: "+desktop.getRank());

	}

}
