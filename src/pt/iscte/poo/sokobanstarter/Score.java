package pt.iscte.poo.sokobanstarter;

public class Score {
	String name;
	int level;
	int totalMoves;
	
	public Score(String name, int level, int totalMoves) {
		this.name = name;
		this.level = level;
		this.totalMoves = totalMoves;
	}
	public Score(String line) {
		String[] lines = line.split(" ");
		this.name = lines[0];
		this.level = Integer.parseInt(lines[1]);
		this.totalMoves = Integer.parseInt(lines[2]);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public int getTotalMoves() {
		return totalMoves;
	}

	@Override
	public String toString() {
		return name + " " + level + " " + totalMoves;
	}

	public void setTotalMoves(int totalMoves) {
		this.totalMoves = totalMoves;
	}
}
