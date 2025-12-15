package polarform.content.Block;

import mindustry.type.Category;
import mindustry.type.LiquidStack;
import mindustry.world.Block;
import mindustry.world.draw.DrawDefault;
import mindustry.world.draw.DrawMulti;
import mindustry.world.draw.DrawRegion;
import polarform.graphics.DrawBlades;
import polarform.graphics.DrawRegionStack;
import polarform.graphics.PFx;
import polarform.graphics.PolarPal;
import polarform.type.block.circle.CircleGenerator;
import polarform.type.block.circle.CirclePowerNode;

import static mindustry.type.ItemStack.with;
import static polarform.content.PolarItems.*;
import static polarform.content.PolarLiquids.chlorine;
import static polarform.content.PolarLiquids.naphtha;
import static polarform.util.Consts.s;

public class PolarPowerBlocks {
	public static Block radialNode, chlorineBurner, diffusionTurbine, nitrateReactor;

	public static void load() {
		radialNode = new CirclePowerNode("radial-node"){{
			requirements(Category.power, with(platinum, 4, vanadium, 3));
			researchCost = with(platinum, 5, vanadium, 4);

			health = 20;
			laserRange = 8;
			maxNodes = 12;
			laserColor2 = PolarPal.energyMidlight;
		}};

		chlorineBurner = new CircleGenerator("chlorine-burner"){{
			size = 2;
			requirements(Category.power, with(vanadium, 21, platinum, 14));
			researchCost = with(vanadium, 7, platinum, 3);

			consumeLiquids(new LiquidStack(chlorine, 18/s), new LiquidStack(naphtha, 6/s));

			powerProduction = 200/s;

			generateEffect = PFx.halofrothPlume;
			drawer = new DrawRegionStack(
					"", 0f,
					"-rotor", 540/s,
					"-rotor", -540/s,
					"-top", 0f);

		}};

		diffusionTurbine = new CircleGenerator("diffusion-turbine"){{
			size = 3;
			requirements(Category.power, with(vanadium, 15, platinum, 25, galvanizedSubunit, 40));
			researchCost = with(vanadium, 60, platinum, 100, galvanizedSubunit, 200);

			consumeLiquid(naphtha, 108/s);
			consumeItem(soot, 1);
			itemDuration = 2/3f * s;

			powerProduction = 50/s;

			generateEffect = PFx.sootPlume;
			effectChance = 0.05f;
			drawer = new DrawMulti(
					new DrawDefault(),
					new DrawBlades("-blade", 6, -240/s),
					new DrawRegion("-top")
			);
		}};
	}
}
