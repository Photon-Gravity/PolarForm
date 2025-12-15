package polarform.type.block;

import arc.graphics.g2d.Draw;
import arc.math.geom.Geometry;
import mindustry.graphics.Layer;
import mindustry.world.blocks.liquid.Conduit;

import static mindustry.Vars.tilesize;

public class UnobtrusiveConduit extends Conduit {
	public UnobtrusiveConduit(String name) {
		super(name);
	}

	public class UnobtrusiveConduitBuild extends ConduitBuild {
		@Override
		public void draw() {
			int r = this.rotation;

			//draw extra conduits facing this one for tiling purposes
			Draw.z(Layer.blockUnder);
			for(int i = 0; i < 4; i++){
				if((blending & (1 << i)) != 0){
					int dir = r - i;
					drawAt(x + Geometry.d4x(dir) * tilesize*0.75f, y + Geometry.d4y(dir) * tilesize*0.75f, 0, i == 0 ? r : dir, i != 0 ? SliceMode.bottom : SliceMode.top);
				}
			}

			Draw.z(Layer.blockUnder);

			Draw.scl(xscl, yscl);
			drawAt(x, y, blendbits, r, SliceMode.none);
			Draw.reset();

			if(capped && capRegion.found()) Draw.rect(capRegion, x, y, rotdeg());
			if(backCapped && capRegion.found()) Draw.rect(capRegion, x, y, rotdeg() + 180);
		}
	}
}
