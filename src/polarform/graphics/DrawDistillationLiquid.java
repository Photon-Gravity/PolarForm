package polarform.graphics;

import arc.Core;
import arc.graphics.g2d.TextureRegion;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.world.Block;
import mindustry.world.draw.DrawBlock;
import polarform.type.block.distillation.CircleDistillationColumn;

public class DrawDistillationLiquid extends DrawBlock {
	public TextureRegion liquid;

	@Override
	public void draw(Building build){
		if(!(build instanceof CircleDistillationColumn.CircleDistillationColumnBuild column) || column.liquidProduct == null) return;

		Drawf.liquid(liquid, build.x, build.y, build.liquids.get(column.liquidProduct) / build.block.liquidCapacity, column.liquidProduct.color);
	}

	@Override
	public void load(Block block){
		liquid = Core.atlas.find(block.name + "-liquid");
	}
}
