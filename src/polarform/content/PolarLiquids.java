package polarform.content;

import mindustry.type.Liquid;
import polarform.graphics.PolarPal;

public class PolarLiquids {
	public static Liquid naphtha, chlorine, platinacid, tar, vanadocene, pyridine, acetone, aroma, nitride, ethylene;

	public static void load(){
		naphtha = new Liquid("naphtha", PolarPal.naphtha);
		chlorine = new Liquid("chlorine", PolarPal.chlorine);
		platinacid = new Liquid("platinacid", PolarPal.platinacid);

		tar = new Liquid("tar", PolarPal.tar);
		vanadocene = new Liquid("vanadocene", PolarPal.vanadocene);
		pyridine = new Liquid("pyridine", PolarPal.pyridine);
		acetone = new Liquid("acetone", PolarPal.acetone);
		aroma = new Liquid("aroma", PolarPal.aroma);

		nitride = new Liquid("nitride", PolarPal.nitride);
		ethylene = new Liquid("ethylene", PolarPal.ethylene);

		chlorine.gas = true;
		aroma.gas = true;
		nitride.gas = true;
		ethylene.gas = true;
	}
}
