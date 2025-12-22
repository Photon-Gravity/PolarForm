package polarform.graphics;

import arc.graphics.g2d.Draw;
import arc.util.Eachable;
import mindustry.entities.units.BuildPlan;
import mindustry.world.Block;
import mindustry.world.draw.DrawRegion;

public class DrawOffsetRegion extends DrawRegion {

	public DrawOffsetRegion(String suffix){
		super(suffix);
	}

	public DrawOffsetRegion(String suffix, float rotationSpeed, boolean spinSprite){
		super(suffix, rotationSpeed, spinSprite);
	}

	@Override
	public void drawPlan(Block block, BuildPlan plan, Eachable<BuildPlan> list){
		if(!drawPlan) return;
		Draw.rect(region, plan.drawx() + x, plan.drawy() + y);
	}
}
