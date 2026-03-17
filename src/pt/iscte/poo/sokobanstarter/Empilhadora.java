package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.gui.ImageMatrixGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Empilhadora extends GameElement {

	private int energy;
	private int moves;
	private int totalMoves;
	private boolean hasMartelo;

	public Empilhadora(Point2D position) {
		super(position, "Empilhadora_D", 2, false,true);
		this.energy = 100;
		this.moves = 0;
		this.totalMoves = 0;
		this.hasMartelo = false;
	}

	public int getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(int totalMoves) {
		this.totalMoves = totalMoves;
	}

	public void setHasMartelo(boolean hasMartelo) {
		this.hasMartelo = hasMartelo;
	}

	public void setEnergy(int energy) {
		this.energy = energy;
	}

	public void setMoves(int moves) {
		this.moves = moves;
	}

	public int getMoves() {
		return moves;
	}

	public boolean isHasMartelo() {
		return hasMartelo;
	}

	public int getEnergy() {
		return energy;
	}

	public void move() {
		GameEngine eng = GameEngine.getInstance();
		if (getEnergy() <= 0)
			eng.gameOver();
		else {
			ImageMatrixGUI gui = ImageMatrixGUI.getInstance();
			int key = gui.keyPressed();
			Direction direction = Direction.directionFor(key);
			Point2D newPosition = getPosition().plus(direction.asVector());
			Point2D newPosition2 = newPosition.plus(direction.asVector());
			if (isWithinGrid(newPosition)) {
				setImageName("Empilhadora_" + direction.name().charAt(0));
				tryToCollect(eng, newPosition);
				tryToBreak(eng,newPosition);
				tryToPush(eng, newPosition, newPosition2);
				tryToMove(eng, newPosition);
			}
			if (eng.isNextLevel()) {
				eng.nextLevel(getTotalMoves());
			}
		}
	}
	
	private void tryToTeleport(GameElement e,GameEngine eng, Point2D newPosition) {	
		GameElement t;
		if(eng.isTeleport(newPosition) && (t = eng.isTeleportable(newPosition))!=null) {
			Teleporte teleporte = (Teleporte) eng.getElementAt("Teleporte", newPosition);
			teleporte.teleport(e,newPosition);	
		}
	}

	
	
	private void tryToBreak(GameEngine eng, Point2D newPosition) {
		if(!isHasMartelo()) return;
		else {
			Breakable b;
			if ((b = eng.isBreakable(newPosition))!=null) {
				b.destroy(newPosition);
			}
		}
		
	}

	private void tryToMove(GameEngine eng, Point2D newPosition) {
		if (eng.isTransposable(newPosition)) {
			energy--;
			setPosition(newPosition);
			moves++;
			totalMoves++;
			tryToTeleport(this,eng,newPosition);
			inHole(eng, newPosition);
		}
	}

	private void inHole(GameEngine eng, Point2D newPosition) {
		Coverable b;
		if ((b = eng.isCoverable(newPosition))!=null) {
			eng.gameOver();
		}
	}

	private void tryToPush(GameEngine eng, Point2D newPosition, Point2D newPosition2) {
		Pushable p;
		if (getEnergy() < 2)
			return;
		if ((p = eng.isPushable(newPosition)) != null) {
			if (eng.isTransposable(newPosition2)) {
				p.push(newPosition2);
				tryToTeleport((GameElement) p,eng,newPosition2);
				setPosition(newPosition);
				energy = energy - 2;
				moves++;
				totalMoves++;
			}
		}
		if(eng.isBoxInHole())   
			eng.gameOver();
	}

	private void tryToCollect(GameEngine eng, Point2D newPosition) {
		Collectable c;
		if ((c = eng.isCollectable(newPosition)) != null) {
			c.collect(newPosition);
			energy++;
		}
	}

	private boolean isWithinGrid(Point2D newPosition) {
		return newPosition.getX() >= 0 && newPosition.getX() < 10 && newPosition.getY() >= 0 && newPosition.getY() < 10;
	}


}