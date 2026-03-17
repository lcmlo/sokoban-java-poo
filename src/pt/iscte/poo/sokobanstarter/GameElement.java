package pt.iscte.poo.sokobanstarter;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class GameElement implements ImageTile {

	private Point2D position;
	private String imageName;
	private int layer;
	private boolean isTransposable;
	private boolean isTeleportable;
	
	
	
	public GameElement(Point2D position, String imageName, int layer, boolean isTransposable, boolean isTeleportable) {
		this.position = position;
		this.imageName = imageName;
		this.layer = layer;
		this.isTransposable = isTransposable;
		this.isTeleportable = isTeleportable;
	}

	public boolean isTeleportable() {
		return isTeleportable;
	}

	public void setTeleportable(boolean isTeleportable) {
		this.isTeleportable = isTeleportable;
	}

	public void setPosition(Point2D position) {
		this.position = position;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public void setLayer(int layer) {
		this.layer = layer;
	}

	public int getLayer() {
		return layer;
	}
	
	public String getName() {
		return imageName;
	}

	public void setTransposable(boolean isTransposable) {
		this.isTransposable = isTransposable;
	}

	public Point2D getPosition() {
		return position;
	}
	
	public boolean isTransposable() {
		return isTransposable;
	}
	
	boolean hasBox(Point2D position) {
		GameEngine eng = GameEngine.getInstance();
		if (eng.getElementAt("Caixote", position) != null)
			return true;
		return false;
	}
	
	public static GameElement createElement(char key, Point2D position) {
		switch (key) {
		case 'E':
			return new Empilhadora(position);
		case 'C':
			return new Caixote(position);
		case 'X':
			return new Alvo(position);
		case 'B':
			return new Bateria(position);
		case '#':
			return new Parede(position);
		case '=':
			return new Vazio(position);
		case 'O':
			return new Buraco(position);
		case 'P':
			return new Palete(position);
		case 'M':
			return new Martelo(position);
		case '%':
			return new ParedeRachada(position);
		case 'T':
			return new Teleporte(position);
		case ' ':
			return new Chao(position);
		}
		return null;
	}



}
