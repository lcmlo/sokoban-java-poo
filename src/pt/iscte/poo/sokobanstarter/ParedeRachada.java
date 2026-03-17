package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.utils.Point2D;

public class ParedeRachada extends GameElement implements Breakable {

	public ParedeRachada(Point2D position) {
		super(position, "ParedeRachada", 1,false,false);
	}

	@Override
	public int getLayer() {
		return 1;
	}

	@Override
	public void destroy(Point2D newPosition) {
		GameEngine eng = GameEngine.getInstance();
		GameElement e = eng.getElementAt("ParedeRachada", newPosition);
		eng.remove(e);
	}

}
