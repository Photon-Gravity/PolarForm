package polarform.graphics;

import mindustry.type.Liquid;
import mindustry.world.Block;
import mindustry.world.draw.DrawLiquidTile;

public class DrawUnboundedLiquid extends DrawLiquidTile {

	public DrawUnboundedLiquid(Liquid liquid) {
		super(liquid);
	}
	@Override
	public void load(Block block) {}
}
