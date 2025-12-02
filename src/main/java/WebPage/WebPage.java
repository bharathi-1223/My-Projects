package WebPage;

import java.awt.print.Pageable;
import java.util.ArrayList;
import java.util.List;

public class WebPage implements PageComponent {
	int baseRank;
	private String format;
	private List<PageComponent> components;

	public WebPage(int baseRank, String format) {
		super();
		this.baseRank = baseRank;
		this.format = format;
		this.components = new ArrayList<>();
	}

	 public void addComponent(PageComponent component) {
	        components.add(component);
	    }

	    public void removeComponent(PageComponent component) {
	        components.remove(component);
	    }
	@Override
	public int getRank() {
		int totalRank = baseRank;
        for (PageComponent component : components) {
            totalRank += component.getRank();
        }
        return totalRank;
    }
	
	public String getFormat() {
        return format;
    }
}


