package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.utils.Point2D;

public class Caixote extends GameElement implements Pushable {

	public Caixote(Point2D position) {
		super(position, "Caixote",4,false,true);
	}

	@Override
	public void push(Point2D newPosition) {
		GameEngine eng = GameEngine.getInstance();
		Coverable c;
		if((c = eng.isCoverable(newPosition))!= null)  {	
			if(eng.isTransposable(newPosition))  {	
				setPosition(newPosition);
			}
			GameElement e = eng.getElementAt("Caixote", newPosition);
			eng.remove(e);
			return;
		}
		if(eng.isTransposable(newPosition))  {	
			setPosition(newPosition);
		}
		
	}
	
}
