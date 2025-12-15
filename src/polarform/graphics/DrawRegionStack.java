package polarform.graphics;

import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.util.Eachable;
import mindustry.entities.units.BuildPlan;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.world.Block;
import mindustry.world.draw.DrawRegion;

public class DrawRegionStack extends DrawRegion {
	Object[] regionData;
	TextureRegion[] regions;

	public DrawRegionStack(Object... regionData){
		this.regionData = regionData;
		spinSprite = true;
	}
	@Override
	public void load(Block block) {
		super.load(block);
		if((regionData.length & 1) == 1){
			throw new IllegalArgumentException("Incorrect regionData given; odd number of entries.");
		}

		regions = new TextureRegion[regionData.length/2];
		for(int i=0; i<regionData.length;i+=2){
			if(!(regionData[i] instanceof String && regionData[i+1] instanceof Float)){
				throw new IllegalArgumentException("Incorrect regionData given; wrong entry type.");
			}
			regions[i/2] = Core.atlas.find(block.name+regionData[i]);
		}
	}

	@Override
	public void draw(Building build) {
		float z = Draw.z();
		if(layer > 0) Draw.z(layer);
		for(int i=0; i< regionData.length; i+=2){
			if(spinSprite){
				Drawf.spinSprite(regions[i/2], build.x + x, build.y + y, build.totalProgress() * (float)regionData[i+1] + rotation);
			}else{
				Draw.rect(regions[i/2], build.x + x, build.y + y, build.totalProgress() * (float)regionData[i+1] + rotation);
			}
		}
		Draw.z(z);
	}

	@Override
	public void drawPlan(Block block, BuildPlan plan, Eachable<BuildPlan> list){
		if(!drawPlan) return;
		for(int i=0; i< regionData.length; i+=2){
			Draw.rect(regions[i/2], plan.drawx(), plan.drawy());
		}
	}

	@Override
	public TextureRegion[] icons(Block block) {
		return regions;
	}
}
