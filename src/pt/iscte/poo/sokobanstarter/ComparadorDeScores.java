package pt.iscte.poo.sokobanstarter;

import java.util.Comparator;

public class ComparadorDeScores implements Comparator<Score> {

	@Override
	public int compare(Score o1, Score o2) {
		if(o1.getLevel() == o2.getLevel())
			return o1.getTotalMoves() - o2.getTotalMoves();
		else return o2.getLevel() - o1.getLevel();
		
	}

}
