package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.utils.Point2D;

public class Martelo extends GameElement implements Collectable {

	public Martelo(Point2D position) {
		super(position, "Martelo", 1,false,false);
	}

	@Override
	public void collect(Point2D newPosition) {
		GameEngine eng = GameEngine.getInstance();
		GameElement e = eng.getElementAt("Martelo", newPosition);
		eng.remove(e);
		Empilhadora bobcat = eng.getBobcat();
		bobcat.setHasMartelo(true);	
	}

	

}
