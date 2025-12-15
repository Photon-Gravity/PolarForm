package polarform.content;

import mindustry.gen.Iconc;
import mindustry.ui.ItemDisplay;
import mindustry.ui.LiquidDisplay;
import mindustry.ui.Styles;
import mindustry.world.meta.Stat;
import mindustry.world.meta.StatCat;
import mindustry.world.meta.StatValue;
import polarform.type.block.distillation.Distillate;

import static polarform.util.Consts.s;

public class PolarStat {
	public static Stat distillateGas = new Stat("distillate-gas", StatCat.crafting);


	public static StatValue distillateGas(Distillate[] distillate){
		return table -> {
			table.row();
			table.table(Styles.grayPanel, c -> {
				c.table(Styles.grayPanel, b -> {
					for(int i = distillate.length-1; i >= 0; i--){
						Distillate distil = distillate[i];
						b.table(d-> {
							if(distil.itemProduct != null){
								d.add(new ItemDisplay(distil.itemProduct, 1, distil.itemTime, true)).pad(10f).left();
							} if (distil.liquidProduct != null){
								d.add(new LiquidDisplay(distil.liquidProduct.liquid, distil.liquidProduct.amount*s, true)).pad(10f).left();
							}
						}).left();
						if(distillate.length > 1) b.row();
					}
					b.add("[red]" + Iconc.waves + "[]").fontScale(1.5f).pad(10f).left();
				}).left().growX().pad(5).padBottom(-5).row();
			}).growX().colspan(table.getColumns());
			table.row();
		};
	}
}
