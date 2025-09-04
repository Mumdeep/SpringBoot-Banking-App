package com.Mum.BasicSpring.demo.game;

public class GamePlayer {
	MarioGame game;
	
	public GamePlayer(MarioGame game) {
		this.game = game;
	}

	public void playGame() {
		System.out.println("Playing the game : " + game);
		System.out.println();
		game.up();
		game.down();
		game.left();
		game.right();
	}
	
}
