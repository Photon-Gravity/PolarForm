package polarform.type.block.distillation;

import arc.util.Nullable;
import mindustry.type.Item;
import mindustry.type.Liquid;
import mindustry.type.LiquidStack;

public class Distillate {
	public @Nullable Item itemProduct;
	public int itemTime;
	public @Nullable LiquidStack liquidProduct;
	public float osmoticPower;

	private static final float POWER_PER_ITEM = 50f, POWER_PER_LIQUID = 25f/6f;

	public Distillate(Item itemProduct, int itemTime, Liquid liquidProduct, float liquidRate, float osmoticPower){
		this.itemProduct = itemProduct;
		this.itemTime = itemTime;
		this.liquidProduct = new LiquidStack(liquidProduct, liquidRate);
		this.osmoticPower = osmoticPower;
	}

	public Distillate(Item itemProduct, int itemTime, float osmoticPower){
		this(itemProduct, itemTime, null, 0, osmoticPower);
	}

	public Distillate(Item itemProduct, int itemTime){
		this(itemProduct, itemTime, POWER_PER_ITEM/itemTime);
	}

	public Distillate(Liquid liquidProduct, float liquidRate, float osmoticPower){
		this(null, 0, liquidProduct, liquidRate, osmoticPower);
	}

	public Distillate(Liquid liquidProduct, float liquidRate){
		this(liquidProduct, liquidRate, POWER_PER_LIQUID * liquidRate);
	}
}
