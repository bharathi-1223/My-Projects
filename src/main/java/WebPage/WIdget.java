package WebPage;

public class WIdget implements PageComponent {
	private int rank;
	private String name;

	public WIdget(int rank, String name) {
		super();
		this.rank = rank;
		this.name = name;
	}

	@Override
	public int getRank() {
		return rank;
	}

	public String getNmae() {
		return name;
	}

}
