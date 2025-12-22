package polarform.type.block;

import mindustry.game.Team;
import mindustry.world.Tile;
import polarform.util.PlaceCheck;

public class MulticircleGenerator extends MultiBlockGenerator {
	public int[] edgeTiles;

	public MulticircleGenerator(String name) {
		super(name);
		squareSprite = false;
		solid = true;
		rotate = false;
	}

	@Override
	public boolean canPlaceOn(Tile tile, Team team, int rotation) {
		return super.canPlaceOn(tile, team, rotation) && PlaceCheck.unobstructedTiles(tile.x, tile.y, edgeTiles);
	}

	@Override
	public void drawPlace(int x, int y, int rotation, boolean valid) {
		PlaceCheck.drawCrossesList(x, y, edgeTiles);
		super.drawPlace(x, y, rotation, valid);
	}
}
