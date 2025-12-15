package polarform.type.block.distribution;

import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.util.Eachable;
import mindustry.content.Blocks;
import mindustry.entities.units.BuildPlan;
import mindustry.gen.Building;
import mindustry.type.Item;
import mindustry.world.Block;
import mindustry.world.Tile;
import mindustry.world.blocks.distribution.Router;
import mindustry.world.meta.BlockGroup;

import static polarform.util.Consts.rot;

public class PriorityGate extends Block {
	TextureRegion arrowRegion, arrowInvRegion;
	public float speed = 8f;
	public PriorityGate(String name) {
		super(name);
		rotate = true;
		rotateDraw = false;
		underBullets = true;
		update = true;
		hasItems = true;
		group = BlockGroup.transportation;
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
	protected TextureRegion[] icons() {
		return new TextureRegion[]{region, arrowRegion};
	}

	public class PriorityGateBuild extends Building {
		public Item lastItem;
		public Tile lastInput;
		public float time;

		public int counter = 0;

		@Override
		public boolean acceptItem(Building source, Item item) {
			return team == source.team && items.total() < itemCapacity && source != nearby(rotation) && (source == nearby(rot(rotation, 2)) || items.total() < itemCapacity/2f);
		}

		@Override
		public void draw() {
			super.draw();
			Draw.rect(rotation < 2 ? arrowRegion : arrowInvRegion, x, y, rotation * 90);
		}

		@Override
		public void updateTile(){
			if(lastItem == null && items.any()){
				lastItem = items.first();
			}

			if(lastItem != null){
				time += 1f / speed * delta();
				Building target = getTileTarget(lastItem, lastInput, false);

				if(target != null && (time >= 1f || !(target.block instanceof Router || target.block.instantTransfer))){
					getTileTarget(lastItem, lastInput, true);
					target.handleItem(this, lastItem);
					items.remove(lastItem, 1);
					lastItem = null;
				}
			}
		}

		@Override
		public void handleItem(Building source, Item item){
			items.add(item, 1);
			lastItem = item;
			time = 0f;
			lastInput = source.tile();
		}
		public Building getTileTarget(Item item, Tile from, boolean set){
			for(int i = 0; i < proximity.size; i++){
				Building other = proximity.get((i + counter) % proximity.size);
				if(set) counter = ((byte)((counter + 1) % proximity.size));
				if(other.tile == from && from.block() == Blocks.overflowGate) continue;
				if(other.acceptItem(this, item)){
					return other;
				}
			}
			return null;
		}
	}
}
