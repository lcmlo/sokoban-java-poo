package pt.iscte.poo.sokobanstarter;

import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import pt.iscte.poo.gui.ImageMatrixGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Point2D;


// Note que esta classe e' um exemplo - nao pretende ser o inicio do projeto, 
// embora tambem possa ser usada para isso.
//
// No seu projeto e' suposto haver metodos diferentes.
// 
// As coisas que comuns com o projeto, e que se pretendem ilustrar aqui, sao:
// - GameEngine implementa Observer - para  ter o metodo update(...)  
// - Configurar a janela do interface grafico (GUI):
//        + definir as dimensoes
//        + registar o objeto GameEngine ativo como observador da GUI
//        + lancar a GUI
// - O metodo update(...) e' invocado automaticamente sempre que se carrega numa tecla
//
// Tudo o mais podera' ser diferente!

public class GameEngine implements Observer {

	// Dimensoes da grelha de jogo
	public static final int GRID_HEIGHT = 10;
	public static final int GRID_WIDTH = 10;
	private static final int NUM_LEVELS = 7;

	private static GameEngine INSTANCE; // Referencia para o unico objeto GameEngine (singleton)
	private ImageMatrixGUI gui; // Referencia para ImageMatrixGUI (janela de interface com o utilizador)
	private List<GameElement> list; // Lista de gameElements
	private Empilhadora bobcat; // Referencia para a empilhadora
	private int level = 0;
	private String name;

	// Construtor - neste exemplo apenas inicializa uma lista de ImageTiles
	private GameEngine() {
		list = new ArrayList<>();
	}

	public String getName() {
		return name;
	}

	public void setName() {
		this.name = gui.askUser("Introduza o seu username");
	}

	// Implementacao do singleton para o GameEngine
	public static GameEngine getInstance() {
		if (INSTANCE == null)
			return INSTANCE = new GameEngine();
		return INSTANCE;
	}

	// Inicio
	public void start() {

		gui = ImageMatrixGUI.getInstance(); // 1. obter instancia ativa de ImageMatrixGUI
		gui.setSize(GRID_HEIGHT, GRID_WIDTH); // 2. configurar as dimensoes
		gui.registerObserver(this); // 3. registar o objeto ativo GameEngine como observador da GUI
		gui.go(); // 4. lancar a GUI

		readLevel(level,0);
		setName();

		gui.setStatusMessage("Level: " + getLevel() + " -Player: " + getName() + " -Moves: " + getBobcat().getMoves()
				+ " -Energy: " + getBobcat().getEnergy() + " -TotalMoves: " + getBobcat().getTotalMoves());
	}

	// O metodo update() e' invocado automaticamente sempre que o utilizador carrega
	// numa tecla
	// no argumento do metodo e' passada uma referencia para o objeto observado
	// (neste caso a GUI)
	@Override
	public void update(Observed source) {

		int key = gui.keyPressed(); // obtem o codigo da tecla pressionada

		if (key == KeyEvent.VK_UP || key == KeyEvent.VK_DOWN || key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_LEFT) // se
																														// a
																														// tecla
																														// for
																														// uma
																														// das
																														// setas,
																														// manda
																														// a
																														// empilhadora
																														// mover
			getBobcat().move();

		gui.setStatusMessage("Level: " + getLevel() + " -Player: " + getName() + " -Moves: " + getBobcat().getMoves()
				+ " -Energy: " + getBobcat().getEnergy() + " -TotalMoves: " + getBobcat().getTotalMoves());
		gui.update(); // redesenha a lista de ImageTiles na GUI,
						// tendo em conta as novas posicoes dos objetos
	}

	public int getLevel() {
		return level;
	}

	public void readLevel(int level, int totalMoves) {
		int x = 0;
		int y = 0;
		try {
			File f = new File("levels/level" + level + ".txt");
			Scanner s = new Scanner(f);
			while (s.hasNextLine()) {
				String line = s.nextLine();
				char[] caracteres = line.toCharArray();
				for (int i = 0; i < caracteres.length; i++) {
					if (caracteres[i] == 'E') {
						add(GameElement.createElement(' ', new Point2D(x, y)));
						bobcat = (Empilhadora) GameElement.createElement(caracteres[i], new Point2D(x++, y));
						add(getBobcat());
						bobcat.setTotalMoves(totalMoves);
					} else {
						add(GameElement.createElement(' ', new Point2D(x, y)));
						add(GameElement.createElement(caracteres[i], new Point2D(x++, y)));
					}
				}
				x = 0;
				y++;
			}
			s.close();
		} catch (FileNotFoundException e) {
			System.err.println("File not found");
		}
	}

	public void add(GameElement e) {
		list.add(e);
		gui.addImage(e);
	}

	public void remove(GameElement e) {
		list.remove(e);
		gui.removeImage(e);
	}

	public GameElement getElementAt(String name, Point2D newPosition) {
		for (GameElement gameElement : list) {
			if (gameElement.getName().equals(name) && gameElement.getPosition().equals(newPosition))
				return gameElement;
		}
		return null;
	}

	public boolean contains(char c, Point2D newPosition) {
		GameElement e = GameElement.createElement(c, newPosition);
		if (list.contains(e))
			return true;
		return false;
	}

	public boolean isNextLevel() {
		for (GameElement gameElement : list) {
			if (gameElement.getName().equals("Alvo")) {
				if (!gameElement.hasBox(gameElement.getPosition()))
					return false;
			}
		}
		return true;
	}

	public boolean isBoxInHole() {  
		int cont=0;
		for (GameElement gameElement : list) {
			if (gameElement.getName().equals("Buraco") && gameElement.hasBox(gameElement.getPosition())) {
				cont++;
			}
		}
		if(!hasEnoughBoxes(cont)) return true;
		return false;
	}

	private boolean hasEnoughBoxes(int cont) {
		List<Caixote> boxes = getBoxes();
		if(boxes.size()-cont >= numAlvos()) return true;
		return false;
	}
	
	public List<Caixote> getBoxes() {
		List<Caixote> listAux = new ArrayList<>();
		for (GameElement gameElement : list) {
			if (gameElement.getName().equals("Caixote"))
				listAux.add((Caixote) gameElement);
		}
		return listAux;
	}
	public int numAlvos() {
		int cont = 0;
		for (GameElement gameElement : list) {
			if (gameElement.getName().equals("Alvo"))
				cont++;
		}
		return cont;
	}

	public void nextLevel(int totalMoves) {
		gui.clearImages();
		list = new ArrayList<>();
		getBobcat().setEnergy(100);
		level++;
		getBobcat().setMoves(0);
		if (getLevel() == NUM_LEVELS)
			gameWon();
		gui.setStatusMessage("Level: " + getLevel() + " -Player: " + getName() + " -Moves: " + getBobcat().getMoves()
				+ " -Energy: " + getBobcat().getEnergy() + " -TotalMoves: " + getBobcat().getTotalMoves());
		readLevel(getLevel(),totalMoves);
	}

	public void gameOver() {
		writeScore();
		gui.setMessage("Game Over");
		gui.dispose();
	}

	public void gameWon() {
		setLevel(NUM_LEVELS);
		writeScore();
		gui.setMessage("Congratulations!");
		gui.dispose();
	}

	public void setLevel(int level) {
		this.level = level;
	}

	private void writeScore() {
	    try {
	        FileWriter fileWriter = new FileWriter("leaderboards/leaderboard.txt", true);
	        Score newScore = new Score(getName(),getLevel() ,bobcat.getTotalMoves());
	        fileWriter.write(newScore + "\n");
	        fileWriter.close();

	        List<Score> sortedScores = sortScores();

	        updateFile(sortedScores);
	    } catch (IOException e) {
	        System.err.println("Erro no update do file");
	    }
	}

	private List<Score> sortScores() {
	    List<Score> linhas = new ArrayList<>();
	    try {
	        Scanner s = new Scanner(new File("leaderboards/leaderboard.txt"));
	        while (s.hasNextLine()) {
	            linhas.add(new Score(s.nextLine()));
	        }
	        linhas.sort(new ComparadorDeScores());
	        s.close();
	    } catch (IOException e) {
	        System.err.println("Error sorting the file");
	    }
	    return linhas;
	}

	private void updateFile(List<Score> sortedScores) {
	    try {
	        FileWriter fileWriter = new FileWriter("leaderboards/leaderboard.txt");
	        int i = 0;
	        for (Score score : sortedScores) {
	        	if(i < 3) {
	        		fileWriter.write(score + "\n");
	        		i++;
	        	} else break;
	        }
	        fileWriter.close();
	    } catch (IOException e) {
	        System.err.println("Error updating the file");
	    }
	}


	public Empilhadora getBobcat() {
		return bobcat;
	}

	public Pushable isPushable(Point2D newPosition) {
		for (GameElement gameElement : list) {
			if (gameElement instanceof Pushable && gameElement.getPosition().equals(newPosition))
				return (Pushable) gameElement;
		}
		return null;
	}

	public Collectable isCollectable(Point2D newPosition) {
		for (GameElement gameElement : list) {
			if (gameElement instanceof Collectable && gameElement.getPosition().equals(newPosition))
				return (Collectable) gameElement;
		}
		return null;
	}

	public Coverable isCoverable(Point2D newPosition) {
		for (GameElement gameElement : list) {
			if (gameElement instanceof Coverable && gameElement.getPosition().equals(newPosition))
				return (Coverable) gameElement;
		}
		return null;
	}

	public Breakable isBreakable(Point2D newPosition) {
		for (GameElement gameElement : list) {
			if (gameElement instanceof Breakable && gameElement.getPosition().equals(newPosition))
				return (Breakable) gameElement;
		}
		return null;
	}

	public GameElement isTeleportable(Point2D newPosition) {
		for (GameElement gameElement : list) {
			if (gameElement.isTeleportable() && gameElement.getPosition().equals(newPosition))
				return gameElement;
		}
		return null;
	}

	public boolean isTransposable(Point2D newPosition) {
		List<GameElement> listAux = elementsAt(newPosition);
		for (GameElement gameElement : listAux) {
			if (!gameElement.getName().equals("Chao") && gameElement.getPosition().equals(newPosition))
				return gameElement.isTransposable();
		}
		return true;
	}

	public List<GameElement> elementsAt(Point2D newPosition) {
		List<GameElement> listAux = new ArrayList<>();
		for (GameElement gameElement : list) {
			if (gameElement.getPosition().equals(newPosition))
				listAux.add(gameElement);
		}
		listAux.sort((g1, g2) -> g2.getLayer() - g1.getLayer());
		return listAux;
	}

	public List<Teleporte> getPortals() {
		List<Teleporte> listAux = new ArrayList<>();
		for (GameElement gameElement : list) {
			if (gameElement.getName().equals("Teleporte"))
				listAux.add((Teleporte) gameElement);
		}
		return listAux;
	}

	public Teleporte getOtherPortal(Point2D newPosition) {
		List<Teleporte> listAux = getPortals();
		for (Teleporte teleporte : listAux) {
			if (!teleporte.getPosition().equals(newPosition))
				return teleporte;
		}
		return null;
	}

	public boolean isTeleport(Point2D newPosition) {
		List<Teleporte> listAux = getPortals();
		for (Teleporte teleporte : listAux) {
			if (teleporte.getPosition().equals(newPosition))
				return true;
		}
		return false;
	}

}
