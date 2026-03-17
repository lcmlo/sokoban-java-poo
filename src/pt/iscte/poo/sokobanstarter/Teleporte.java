package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.utils.Point2D;

public class Teleporte extends GameElement {

	public Teleporte(Point2D position) {
		super(position, "Teleporte", 2, true,false);
	}

	public void teleport(GameElement e,Point2D newPosition) {
		GameEngine eng = GameEngine.getInstance();
		Teleporte t2 = eng.getOtherPortal(newPosition);
		if(eng.elementsAt(t2.getPosition()).size()==2 ) {
			e.setPosition(t2.getPosition());		
		}
	}
}
