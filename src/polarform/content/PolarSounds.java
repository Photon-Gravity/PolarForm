package polarform.content;

import arc.audio.Sound;
import mindustry.Vars;

public class PolarSounds {
	public static Sound dissolveLoop, electroblast;
	public static void load(){
		dissolveLoop = Vars.tree.loadSound("dissolveLoop");
		electroblast = Vars.tree.loadSound("electroblast");
	}
}
