package project1;

public class Pair implements Comparable<Pair>{
	private String string;
	private int line;
	
	public Pair(String string, int line) {
		super();
		this.string = string;
		this.line = line;
	}
	
	public String getString() {
		return string;
	}
	
	public void setString(String string) {
		this.string = string;
	}
	
	public int getLine() {
		return line;
	}
	
	public void setLine(int line) {
		this.line = line;
	}
	
	public void printPair () {
		System.out.println(this.string+ " " + this.line);
	}

	@Override
	public int compareTo(Pair arg0) {
		if ( this.string.compareToIgnoreCase(arg0.string) < 0) {
			return -1;
		} else if ( this.string.compareToIgnoreCase(arg0.string) > 0){
			return 1;
		} else {
			return 0;
		}
		
	}
}
