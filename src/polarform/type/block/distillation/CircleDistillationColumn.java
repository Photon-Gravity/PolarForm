package polarform.type.block.distillation;

import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.math.geom.Geometry;
import arc.util.Time;
import arc.util.Tmp;
import mindustry.Vars;
import mindustry.game.Team;
import mindustry.gen.Building;
import mindustry.graphics.Layer;
import mindustry.type.Liquid;
import mindustry.world.Tile;
import mindustry.world.blocks.production.GenericCrafter;
import multiblock.extend.LinkBlock;
import polarform.util.PlaceCheck;

import static polarform.util.Consts.px;

public class CircleDistillationColumn extends GenericCrafter {
	TextureRegion pipeEnd, pipeEndAlt, pipe, pipeStart;

	public CircleDistillationColumn(String name) {
		super(name);
		squareSprite = false;
		solid = true;
		rotate = true;
		hasLiquids = true;
		drawArrow = true;
		rotateDraw = false;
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

	@Override
	public boolean rotatedOutput(int x, int y){
		return false;
	}

	@Override
	public void load() {
		super.load();
		pipeStart = Core.atlas.find(name + "-pipe-start");
		pipeEnd = Core.atlas.find(name + "-pipe-end");
		pipeEndAlt = Core.atlas.find(name + "-pipe-end-alt");
		pipe = Core.atlas.find(name + "-pipe");
		outputsLiquid = true;
	}

	@Override
	public void setBars() {
		super.setBars();

		removeBar("liquid");

		//replace dynamic output bar with own custom bar
		addLiquidBar((CircleDistillationColumnBuild build) -> build.liquidProduct);
	}

	@Override
	public boolean outputsItems() {
		return true;
	}

	public class CircleDistillationColumnBuild extends GenericCrafterBuild implements DistilleryModule{
		public int linkX = -1, linkY = -1, order = -1, nextX = -1, nextY = -1;
		float progress = 0;

		public Liquid liquidProduct = null;

		boolean shouldWork = true, communicatedShouldWork = true;

		@Override
		public void update() {
			super.update();

			if(nextY > -1 && nextX > -1 && !(Vars.world.build(nextX, nextY) instanceof DistilleryModule)){
				nextX = nextY = -1;
				communicatedShouldWork = true;
			}

			if(linkX > -1 && linkY > -1){ //Linked. Validate link and proceed.
				Building linked = Vars.world.build(linkX, linkY);
				if(linked instanceof LinkBlock.LinkBuild link){
					linked = link.linkBuild;
				}

				//Validate link. If valid, produce output based on efficiency.
				if (linked instanceof DistilleryBase || (linked instanceof DistilleryModule module && module.getOrder() > -1)){
					produceProduct();

				} else { //Invalid link. Reset link values.
					unlink();
				}

				if(linked instanceof DistilleryBase){
					order = 0;
				} else if(linked instanceof DistilleryModule module){
					order = module.getOrder() +1;
				}
			} else { //Not linked. Search for link.
				int offset = (int)Math.floor(block.size/2f) +2;

				int targetX = Geometry.d4x[rotation] * offset + tileX();
				int targetY = Geometry.d4y[rotation] * offset + tileY();

				if(Vars.world.build(targetX, targetY) != null){
					Building target = Vars.world.build(targetX, targetY);

					if(target instanceof LinkBlock.LinkBuild link){
						target = link.linkBuild;
					}

					if(target instanceof DistilleryModule module && module.getOrder() > -1){
						linkTo(module);

					} else if (target instanceof DistilleryBase distiller && distiller.canConnect()){
						linkTo(distiller);
					}
				}
			}
		}

		protected void unlink() {
			if(Vars.world.build(linkX, linkY) != null){
				Building linked = Vars.world.build(linkX, linkY);

				if(linked instanceof LinkBlock.LinkBuild link){
					linked = link.linkBuild;
				}

				if(linked instanceof DistilleryModule module){
					module.communicateShouldWork(false);
				}
			}
			linkX = linkY = order = -1;
		}

		@Override
		public void pickedUp() {
			super.pickedUp();
			unlink();
		}
		@Override
		public DistilleryBase getLinkedDistiller(){
			if(linkX > -1 && linkY > -1){
				Building linked = Vars.world.build(linkX, linkY);
				if(linked instanceof LinkBlock.LinkBuild link){
					linked = link.linkBuild;
				}

				if(linked instanceof DistilleryModule module){
					return module.getLinkedDistiller();
				} else if (linked instanceof DistilleryBase distiller){
					return distiller;
				} else {
					unlink();
					return null;
				}
			}
			return null;
		}

		public void produceProduct(){
			DistilleryBase distiller = getLinkedDistiller();
			if(distiller == null) return;

			Distillate distillate = distiller.getDistillate(order);
			if(distillate == null) return;

			 //check if this should be working
			shouldWork = communicatedShouldWork && (distillate.itemProduct == null || itemCapacity > items.get(distillate.itemProduct)) && (distillate.liquidProduct == null || liquidCapacity > liquids.get(distillate.liquidProduct.liquid) + distillate.liquidProduct.amount);

			if(distillate.liquidProduct != null && shouldWork){ //produce liquid
				liquids.add(distillate.liquidProduct.liquid, Math.min(distillate.liquidProduct.amount * distiller.getEfficiency() * Time.delta, liquidCapacity - liquids.get(distillate.liquidProduct.liquid)));
				liquidProduct = distillate.liquidProduct.liquid;
			}

			if(distillate.itemProduct != null && shouldWork){ //produce liquid
				progress += distiller.getEfficiency() / distillate.itemTime;
				if(progress > 1){
					progress--;
					items.add(distillate.itemProduct, 1);
				}
			}

			//dump outputs
			if(distillate.liquidProduct != null){
				dumpLiquid(distillate.liquidProduct.liquid);
			}
			if(distillate.itemProduct != null){
				dump(distillate.itemProduct);
			}

			//communicate shouldWork
			Building target = Vars.world.build(linkX, linkY);
			if(target instanceof DistilleryModule module){
				module.communicateShouldWork(shouldWork);
			}
		}

		@Override
		public void draw() {
			super.draw();

			if(Vars.world.build(linkX, linkY) != null){
				Building target = Vars.world.build(linkX, linkY);
				if(target instanceof CircleDistillationColumnBuild column){
					drawPipeline(column);
				} else if (target instanceof MulticircleDistillationBase.MulticircleDistilationBaseBuild distiller){
					drawPipeline(distiller);
				}
			}
		}

		public void drawPipeline(Building other){
			float z = Draw.z();
			Draw.z(Layer.blockOver);

			float scl = 8f  * Draw.scl, rot = Mathf.angle(other.x - x, other.y - y);
			float vx = Mathf.cosDeg(rot) * scl, vy = Mathf.sinDeg(rot) * scl;

			int invScl = rot < 45 || rot > 225 ? 1 : -1;
			boolean useAltEnd = rot < 135 || rot > 315;

			Draw.z(Layer.blockOver-0.1f);
			Draw.rect(pipeStart, other.x, other.y, pipeEnd.width * pipeEnd.scl(), pipeEnd.height * pipeEnd.scl() * invScl, rot);
			Draw.z(Layer.blockOver);
			Draw.rect(useAltEnd ? pipeEndAlt : pipeEnd, x, y, pipeEnd.width * pipeEnd.scl(), pipeEnd.height * pipeEnd.scl() * -invScl, rot + 180);

			Lines.stroke(pipe.width * 19 * invScl); // rough guesstimate; correct if wrong.

			Tmp.v1.set(x, y).sub(other.x, other.y).setLength(pipeEnd.width*px/2f).scl(-1f);

			Lines.line(pipe,
					x + Tmp.v1.x,
					y + Tmp.v1.y,
					other.x - Tmp.v1.x,
					other.y - Tmp.v1.y, false);

			Draw.z(z);
		}

		@Override
		public int getOrder() {
			return order;
		}

		@Override
		public void linkTo(DistilleryBase prev) {
			linkX = ((Building)prev).tileX();
			linkY = ((Building)prev).tileY();
			order = 0;

			prev.setModulePos(tileX(), tileY());
		}

		@Override
		public void linkTo(DistilleryModule prev) {
			linkX = ((Building)prev).tileX();
			linkY = ((Building)prev).tileY();
			order = prev.getOrder() + 1;

			prev.setNextPos(tileX(), tileY());
		}

		@Override
		public void setNextPos(int tileX, int tileY) {
			nextX = tileX;
			nextY = tileY;
		}

		@Override
		public void communicateShouldWork(boolean otherShouldWork) {
			communicatedShouldWork = otherShouldWork;

			Building linked = Vars.world.build(linkX, linkY);
			if(linked == null) return;
			if(linked instanceof LinkBlock.LinkBuild link){
				linked = link.linkBuild;
			}
			if(linked instanceof DistilleryModule module) module.communicateShouldWork(communicatedShouldWork);
		}
	}
}