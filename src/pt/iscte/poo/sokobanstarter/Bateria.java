package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.utils.Point2D;

public class Bateria extends GameElement implements Collectable {

	public Bateria(Point2D position) {
		super(position,"Bateria", 3,false,false);
	}

	@Override
	public void collect(Point2D newPosition) {
		GameEngine eng = GameEngine.getInstance();
		GameElement e = eng.getElementAt("Bateria", newPosition);
		Empilhadora bobcat = eng.getBobcat();
		eng.remove(e);
		if (bobcat.getEnergy() + 50 > 100) {
			bobcat.setEnergy(100); 
		} else bobcat.setEnergy(bobcat.getEnergy() + 50);
		
	}


}
