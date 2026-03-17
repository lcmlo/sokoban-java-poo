package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.utils.Point2D;

public class Palete extends GameElement implements Pushable {

	public Palete(Point2D position) {
		super(position, "Palete", 2,false,true);
	}

	@Override
	public void push(Point2D newPosition) {
		GameEngine eng = GameEngine.getInstance();
		Coverable c;
		if((c = eng.isCoverable(newPosition))!= null)  {	
			c.cover(newPosition);
			if(eng.isTransposable(newPosition))  {	
				setPosition(newPosition);
			}
			GameElement e = eng.getElementAt("Palete", newPosition);
			eng.remove(e);
			return;
		}
		if(eng.isTransposable(newPosition))  {	
			setPosition(newPosition);
		}
		
	}
}
