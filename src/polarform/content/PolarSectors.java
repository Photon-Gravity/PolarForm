package polarform.content;

import mindustry.type.SectorPreset;

import static polarform.content.PolarPlanets.fullera;

public class PolarSectors {
	public static SectorPreset descent;

	public static void load(){
		descent = new SectorPreset("descent", fullera, 30);
		descent.alwaysUnlocked = true;
		descent.captureWave = 2;

	}
}
