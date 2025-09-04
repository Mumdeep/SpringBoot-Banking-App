package com.Mum.BasicSpring.demo;

import com.Mum.BasicSpring.demo.game.GamePlayer;
import com.Mum.BasicSpring.demo.game.MarioGame;
import com.Mum.BasicSpring.demo.game.SuperContra;

public class GamingApp{
	public static void main(String[] args) {
		MarioGame mario = new MarioGame();
//		SuperContra contra = new SuperContra();
		GamePlayer player = new GamePlayer(mario);
		player.playGame();
		
	}
}