package polarform.type.block.distribution;

import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.util.Eachable;
import mindustry.entities.units.BuildPlan;
import mindustry.gen.Building;
import mindustry.type.Liquid;
import mindustry.world.blocks.liquid.LiquidBlock;
import mindustry.world.meta.BlockGroup;

import static polarform.util.Consts.rot;

public class LiquidPriorityGate extends LiquidBlock {
	float liquidPadding = 0.5f;
	TextureRegion arrowRegion, arrowInvRegion;
	public LiquidPriorityGate(String name) {
		super(name);
		rotate = true;
		rotateDraw = false;
		underBullets = true;
		update = true;
		hasLiquids = true;
		group = BlockGroup.liquids;
		unloadable = false;
		noUpdateDisabled = true;
	}

	@Override
	public void load() {
		super.load();
		arrowRegion = Core.atlas.find(name + "-arrow");
		arrowInvRegion = Core.atlas.find(name + "-arrow-inv");
	}


	@Override
	public void drawPlanRegion(BuildPlan plan, Eachable<BuildPlan> list) {
		super.drawPlanRegion(plan, list);
		Draw.rect(region, plan.x*8, plan.y*8);
		Draw.rect(plan.rotation < 2 ? arrowRegion : arrowInvRegion, plan.x*8, plan.y*8, plan.rotation * 90);
	}

	@Override
	public TextureRegion[] icons() {
		return new TextureRegion[]{region, arrowRegion};
	}

	public class PriorityGateBuild extends LiquidBuild {

		@Override
		public boolean acceptLiquid(Building source, Liquid liquid) {
			return team == source.team && (liquids.currentAmount() < 0.2f || liquid == liquids.current()) && liquids.currentAmount() < liquidCapacity && source != nearby(rotation) && (source == nearby(rot(rotation, 2)) || liquids.currentAmount() < liquidCapacity/2f);
		}

		@Override
		public void draw() {
			Draw.rect(bottomRegion, x, y);

			if(liquids.currentAmount() > 0.001f){
				drawTiledFrames(size, x, y, liquidPadding, liquids.current(), liquids.currentAmount() / liquidCapacity);
			}

			Draw.rect(region, x, y);
			Draw.rect(rotation < 2 ? arrowRegion : arrowInvRegion, x, y, rotation * 90);
		}

		@Override
		public void updateTile(){
			if(liquids.currentAmount() > 0.01f){
				dumpLiquid(liquids.current());
			}
		}
		@Override
		public void handleLiquid(Building source, Liquid liquid, float amount) {
			if(liquids.currentAmount() < 0.01f || liquids.current() == liquid){
				liquids.add(liquid, Math.min(liquidCapacity - liquids.currentAmount(), amount));
			}
		}
	}
}
