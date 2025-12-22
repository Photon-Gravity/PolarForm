package polarform.graphics;

import arc.graphics.Blending;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.math.Mathf;
import arc.util.Time;
import mindustry.gen.Building;
import mindustry.world.draw.DrawSoftParticles;

import static polarform.util.Consts.px;

public class DrawSoftMulticolorParticles extends DrawSoftParticles {
	
	Color[] colors;
	float particleHeight = 90*px, particleStartY = -45*px, particleWidth = 18*px, particleStartX = -9*px, randOffset = 9*px;
	public DrawSoftMulticolorParticles(Color[] colors) {
		this.colors = colors;
		particles = 45;
	}
	@Override
	public void draw(Building build){

		if(build.warmup() > 0f && color.a > 0.001f){
			float a = alpha * build.warmup();

			Draw.color(color, a);
			Draw.blend(Blending.additive);

			float base = (Time.time / particleLife);
			rand.setSeed(build.id);
			for(int i = 0; i < particles; i++){
				float fin = (rand.random(1f) + base) % 1f, fout = 1f - fin;
				fin = 1f - fin;
				fout = 1f - fout;

				float yRand = rand.random(-randOffset, randOffset);
				float xOffset = rand.random(particleWidth) + particleStartX;
				float col = fout*(colors.length+1) % 1;
				int colIndex = (int)Math.floor(fout*colors.length);
				if(colIndex >= colors.length){
					Draw.color(colors[colors.length-1]);
				} else if (colIndex == 0){
					Draw.color(colors[0]);
				} else {
					Draw.tint(colors[colIndex-1], colors[colIndex], col);
				}
				float len = particleStartY + particleHeight * particleInterp.apply(fout);
				Draw.alpha(a * (1f - Mathf.curve(fin, 1f - fadeMargin)));
				float r = particleSize * (fin/2+0.5f) * build.warmup()*2f;
				Draw.rect(
						region,
						build.x + xOffset,
						build.y + yRand + len ,
						r, r
				);
			}

			Draw.blend();
			Draw.reset();
		}
	}

}
