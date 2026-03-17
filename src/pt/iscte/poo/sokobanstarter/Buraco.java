package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.utils.Point2D;

public class Buraco extends GameElement implements Coverable {

	public Buraco(Point2D position) {
		super(position,"Buraco", 1,true,false);
	}

	@Override
	public void cover(Point2D newPosition) {
		GameEngine eng = GameEngine.getInstance();
		GameElement e = eng.getElementAt("Buraco", newPosition);
		eng.remove(e);
	}

}
