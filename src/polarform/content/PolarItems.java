package polarform.content;

import arc.struct.Seq;
import mindustry.type.Item;
import polarform.graphics.PolarPal;

public class PolarItems {
	public static Item vanadium, platinum, galvanizedSubunit, soot, acrylic, vinylComposite, explosiveTrinolCharge,
	moissanite;

	public static Seq<Item> fulleraItems = new Seq<>();

	public static void load(){
		vanadium = new Item("vanadium", PolarPal.vanadium);
		platinum = new Item("platinum", PolarPal.platinum);
		galvanizedSubunit = new Item("galvanized-subunit", PolarPal.galvanizedSubunit);
		//sulfur = new Item("sulfur", PolarPal.sulfur);
		soot = new Item("soot", PolarPal.soot);
		acrylic = new Item("acrylic", PolarPal.acrylic);
		vinylComposite = new Item("vinyl-composite", PolarPal.vinylComposite);
		explosiveTrinolCharge = new Item("explosive-trinol-charge", PolarPal.explosiveTrinolCharge);

		moissanite = new Item("moissanite", PolarPal.moissanite);
		moissanite.hardness = 10;

		fulleraItems.addAll(vanadium, platinum, galvanizedSubunit, soot, acrylic, vinylComposite, explosiveTrinolCharge, moissanite);
	}
}
