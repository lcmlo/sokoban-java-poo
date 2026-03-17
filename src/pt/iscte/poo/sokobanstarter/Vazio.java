package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.utils.Point2D;

public class Vazio extends GameElement {

	public Vazio(Point2D position) {
		super(position,"Vazio",0,false,false);
	}

	@Override
	public int getLayer() {
		return 0;
	}

}
