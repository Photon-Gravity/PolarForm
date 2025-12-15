package polarform.type.block.circle;

import mindustry.game.Team;
import mindustry.world.Tile;
import mindustry.world.blocks.defense.Wall;
import polarform.util.PlaceCheck;

public class BlockerPole extends Wall {
	public BlockerPole(String name) {
		super(name);
		squareSprite = false;
		solid = true;
	}

	@Override
	public boolean canPlaceOn(Tile tile, Team team, int rotation) {
		return super.canPlaceOn(tile, team, rotation) && PlaceCheck.unobstructedRect(tile.x, tile.y, size);
	}

	@Override
	public void drawPlace(int x, int y, int rotation, boolean valid) {
		PlaceCheck.drawCrossesRect(x, y, size);
		super.drawPlace(x, y, rotation, valid);
	}
}
