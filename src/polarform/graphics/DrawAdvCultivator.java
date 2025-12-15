package polarform.graphics;

import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import arc.util.Time;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.world.Block;
import mindustry.world.draw.DrawCultivator;

public class DrawAdvCultivator extends DrawCultivator {
	float x=0, y=0;
	String suffix = "-cultiv";
	public DrawAdvCultivator(Color color, Color colorLight){
		super();
		bottomColor = PolarPal.outline;
		plantColor = color;
		plantColorLight = colorLight;
	}

	public DrawAdvCultivator(Color color, Color colorLight, float x, float y){
		this(color, colorLight);
		this.x = x;
		this.y = y;
	}

	@Override
	public void draw(Building build){
		Drawf.liquid(middle, build.x+x, build.y+y, build.warmup(), plantColor);

		Draw.color(bottomColor, plantColorLight, build.warmup());

		rand.setSeed(build.pos());
		for(int i = 0; i < bubbles; i++){
			float dx = rand.range(spread), dy = rand.range(spread);
			float life = 1f - ((Time.time / timeScl + rand.random(recurrence)) % recurrence);

			if(life > 0){
				Lines.stroke(build.warmup() * (life + strokeMin));
				Lines.poly(build.x + x + dx, build.y + y + dy, sides, (1f - life) * radius);
			}
		}

		Draw.color();
	}

	@Override
	public void load(Block block){
		middle = Core.atlas.find(block.name + suffix);
	}
}
