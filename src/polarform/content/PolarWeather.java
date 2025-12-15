package polarform.content;

import mindustry.type.Weather;
import mindustry.type.weather.ParticleWeather;
import polarform.graphics.PolarPal;

public class PolarWeather {
	public static Weather naphthaOcean;
	public static void load() {
		naphthaOcean = new ParticleWeather("naphtha-ocean"){{
			color = PolarPal.naphtha.cpy().mul(0.5f);
			noiseColor = PolarPal.naphthaMiddark;
			drawNoise = true;
			particleRegion = "particle";
			useWindVector = true;
			sizeMax = 6;
			sizeMin = 4;
			baseSpeed = 0.25f;
			density = 1600;
			opacityMultiplier = 0.666f;
		}};
	}
}
