package game.tests;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

import org.junit.Test;

import game.engine.Board;
import game.engine.Constants;
import game.engine.Role;
import game.engine.dataloader.DataLoader;
import game.engine.monsters.Dasher;
import game.engine.monsters.Monster;

public class LapBonusTests {

	private int energyAfterMove(int start, int roll) throws Exception {
		Board board = new Board(DataLoader.readCards());
		Board.setStationedMonsters(new ArrayList<Monster>());
		board.initializeBoard(DataLoader.readCells());

		Monster player = new Dasher("Player", "", Role.SCARER, 300);
		Monster opponent = new Dasher("Opponent", "", Role.LAUGHER, 300);
		player.setPosition(start);
		opponent.setPosition(50);

		board.moveMonster(player, roll, opponent);
		return player.getEnergy();
	}

	@Test
	public void wrappingAroundGivesTheBonus() throws Exception {
		// 96 + 2*3 lands on cell 2, a normal cell here
		assertEquals(300 + Constants.LAP_BONUS, energyAfterMove(96, 3));
	}

	@Test
	public void normalMoveGivesNoBonus() throws Exception {
		assertEquals(300, energyAfterMove(10, 2));
	}
}
