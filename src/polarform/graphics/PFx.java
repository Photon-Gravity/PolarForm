package polarform.graphics;

import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.math.geom.Vec2;
import mindustry.entities.Effect;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;

import static arc.graphics.g2d.Draw.alpha;
import static arc.graphics.g2d.Draw.color;
import static mindustry.content.Fx.rand;
import static polarform.util.Consts.*;

public class PFx {
	public static Vec2 v = new Vec2();

	public static Effect
	halofrothPlume = new Effect(36*s, e -> {
		color(PolarPal.halofroth, PolarPal.halofrothDark, e.fin());


		float z = Draw.z();
		Draw.z(111);

		rand.setSeed(e.id);
		float len = rand.random(4f) + 44f;

		e.scaled(e.lifetime * rand.random(0.3f, 1f), b -> {
			alpha(b.fout() * 0.8f);
			v.trns(45, len * b.fin());
			Fill.circle(e.x + v.x, e.y + v.y, 3f * b.fin() + 0.5f + Math.min(b.fin() * 8, 1));
		});
		Draw.z(z);
	}),
	burningChlorine = new Effect(4*s, e-> {
		rand.setSeed(e.id);
		float p = rand.random(-1f, 1f);
		float len = 24f - 4 * Math.abs(p);

		float t = 2f * e.fin()*(1 - Math.abs(2*p/3)) + Math.abs(2*p/3) - 0.25f;
		float z = Draw.z();

		Draw.z(111);
		if(t > 1f){
			color(PolarPal.halofrothDark);
			//Draw.z(111);
		} else if(t > 0.666f){
			color(PolarPal.halofroth, PolarPal.halofrothDark, (t-0.666f) * 3);
			//Draw.z(111);
		} else if( t > 0.5f) {
			color(Pal.darkFlame, PolarPal.halofroth, (t-0.5f) * 6);
			//Draw.z(112);
		} else if (t > 0.333f) {
			color(Pal.lightFlame, Pal.darkFlame, (t-0.333f)*6);
			//Draw.z(113);
		} else {
			color(PolarPal.chlorine, Pal.lightFlame, Math.max(0, t*3));
			//Draw.z(114);
		}

		e.scaled(e.lifetime * rand.random(0.3f, 1f), b -> {
			alpha(b.fout() * 0.5f);
			v.trns(135, len * b.fin());
			Fill.circle(e.x + v.x + b.fin() * b.fin() * 8f + 2f * p - 5f, e.y + v.y + b.fin() * b.fin() * 8f + 2f * p + 5f, 2f * b.fin() * b.fin() + 1.5f + Math.min(b.fin(), 1));
		});
		Draw.z(z);
	}),
	halofrothVent = new Effect(140f, e -> {
		color(PolarPal.halofroth, PolarPal.halofrothDark, e.fin());

		alpha(e.fslope() * 0.78f);

		float length = 3f + e.finpow() * 10f;
		rand.setSeed(e.id);
		for(int i = 0; i < rand.random(3, 5); i++){
			v.trns(rand.random(360f), rand.random(length));
			Fill.circle(e.x + v.x, e.y + v.y, rand.random(1.2f, 3.5f) + e.fslope() * 1.1f);
		}
	}).layer(Layer.darkness - 1),
	sootPlume = new Effect(10*s, e -> {
		color(PolarPal.soot, Color.valueOf("000000"), e.fin());

		float z = Draw.z();
		Draw.z(111);

		rand.setSeed(e.id);
		float len = rand.random(4f) + 22f;
		float r = rand.random(360);
		float xOff = 27*px * (float)Math.cos(r);
		float yOff = 27*px * (float)Math.sin(r);

		e.scaled(e.lifetime * rand.random(0.3f, 1f), b -> {
			alpha(b.fout() * 0.8f);
			v.trns(45, len * b.fin());
			Fill.circle(e.x + v.x + xOff, e.y + v.y + yOff, 3f * b.fin() + 1f + Math.min(b.fin() * 8, 1));
		});
		Draw.z(z);
	});
}
