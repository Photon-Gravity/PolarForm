package polarform.type.block.circle;

import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.math.geom.Geometry;
import arc.util.Time;
import arc.util.Tmp;
import mindustry.core.Renderer;
import mindustry.game.Team;
import mindustry.world.Tile;
import mindustry.world.blocks.liquid.LiquidBlock;
import mindustry.world.blocks.liquid.LiquidBridge;
import polarform.util.PlaceCheck;

import static mindustry.Vars.tilesize;
import static mindustry.Vars.world;
import static polarform.util.Consts.px;

public class CircleLiquidBridge extends LiquidBridge {

	TextureRegion bottomRegion;
	public float liquidPadding = 3 * px;

	public CircleLiquidBridge(String name) {
		super(name);
		squareSprite = false;
		solid = true;
		hasPower = false;
	}

	@Override
	public void load() {
		super.load();

		bottomRegion = Core.atlas.find(name + "-bottom");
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

	public class CircleLiquidBridgeBuild extends LiquidBridgeBuild {
		@Override
		public void draw(){
			Draw.rect(bottomRegion, x, y);

			if(liquids.currentAmount() > 0.001f){
				LiquidBlock.drawTiledFrames(size, x, y, liquidPadding, liquids.current(), liquids.currentAmount() / liquidCapacity);
			}

			Draw.rect(block.region, x, y);

			Tile other = world.tile(link);

			if(!linkValid(tile, other)) return;

			if(Mathf.zero(Renderer.bridgeOpacity)) return;

			int i = relativeTo(other.x, other.y);

			if(pulse){
				Draw.color(Color.white, Color.black, Mathf.absin(Time.time, 6f, 0.07f));
			}

			float warmup = hasPower ? this.warmup : 1f;

			Draw.alpha((fadeIn ? Math.max(warmup, 0.25f) : 1f) * Renderer.bridgeOpacity);

			Draw.rect(endRegion, x, y, i * 90 + 90);
			Draw.rect(endRegion, other.drawx(), other.drawy(), i * 90 + 270);

			Lines.stroke(bridgeWidth);

			Tmp.v1.set(x, y).sub(other.worldx(), other.worldy()).setLength(tilesize/2f).scl(-1f);

			Lines.line(bridgeRegion,
					x + Tmp.v1.x,
					y + Tmp.v1.y,
					other.worldx() - Tmp.v1.x,
					other.worldy() - Tmp.v1.y, false);

			int dist = Math.max(Math.abs(other.x - tile.x), Math.abs(other.y - tile.y)) - 1;

			Draw.color();

			int arrows = (int)(dist * tilesize / arrowSpacing), dx = Geometry.d4x(i), dy = Geometry.d4y(i);

			for(int a = 0; a < arrows; a++){
				Draw.alpha(Mathf.absin(a - time / arrowTimeScl, arrowPeriod, 1f) * warmup * Renderer.bridgeOpacity);
				Draw.rect(arrowRegion,
						x + dx * (tilesize / 2f + a * arrowSpacing + arrowOffset),
						y + dy * (tilesize / 2f + a * arrowSpacing + arrowOffset),
						i * 90f);
			}

			Draw.reset();
		}
	}
}
