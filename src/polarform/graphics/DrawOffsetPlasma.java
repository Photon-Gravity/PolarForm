package polarform.graphics;

import arc.graphics.Blending;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.math.Mathf;
import arc.util.Time;
import arc.util.Tmp;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.world.draw.DrawPlasma;
import polarform.util.Consts;

public class DrawOffsetPlasma extends DrawPlasma {
	float xOff = 0;
	float yOff = 0;

	Color glow, glowFaint;

	public DrawOffsetPlasma(float xOff, float yOff, Color glow, Color glowFaint){
		super();
		this.xOff = xOff;
		this.yOff = yOff;
		this.glow = glow;
		this.glowFaint = glowFaint;
	}

	@Override
	public void drawLight(Building build){
		Drawf.light(build.x+xOff, build.y+yOff, (110f + Mathf.absin(5, 5f)) * build.warmup(), Tmp.c1.set(glowFaint).lerp(glow, Mathf.absin(7f, 0.2f)), 0.8f * build.warmup());
	}

	@Override
	public void draw(Building build){
		Draw.blend(Blending.additive);
		for(int i = 0; i < regions.length; i++){
			float r = ((float)regions[i].width * regions[i].scl() - 3f + Mathf.absin(Time.time, 2f + i * 1f, 5f - i * 0.5f));

			Draw.color(plasma1, plasma2, (float)i / regions.length);
			Draw.alpha((0.3f + Mathf.absin(Time.time, 2f + i * 2f, 0.3f + i * 0.05f)) * build.warmup());
			Draw.rect(regions[i], build.x + xOff, build.y + yOff, r, r, build.totalProgress() * (12 + i * 8f * Consts.phi));
		}
		Draw.color();
		Draw.blend();
	}
}
