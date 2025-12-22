package polarform.content.Block;

import arc.graphics.Color;
import mindustry.gen.Sounds;
import mindustry.type.Category;
import mindustry.type.LiquidStack;
import mindustry.world.Block;
import mindustry.world.draw.DrawDefault;
import mindustry.world.draw.DrawMulti;
import mindustry.world.draw.DrawRegion;
import polarform.content.PolarSounds;
import polarform.graphics.*;
import polarform.type.block.MulticircleGenerator;
import polarform.type.block.MulticircleReactor;
import polarform.type.block.circle.CircleGenerator;
import polarform.type.block.circle.CirclePowerNode;
import polarform.util.Circles;

import static mindustry.content.Liquids.cryofluid;
import static mindustry.type.ItemStack.with;
import static polarform.content.PolarItems.*;
import static polarform.content.PolarLiquids.*;
import static polarform.util.Consts.px;
import static polarform.util.Consts.s;

public class PolarPowerBlocks {
	public static Block radialNode, chlorineBurner, diffusionTurbine, vanadiumIonChannel, conjunctionExploitationController;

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

			ambientSound = Sounds.smelter;
			ambientSoundVolume *= 2;
			generateEffect = PFx.burningChlorine;
			effectChance = 0.6f;
			drawer = new DrawRegionStack(
					"-bottom", 0f,
					"-rotor", 540/s,
					"", 0f);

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
		vanadiumIonChannel = new MulticircleGenerator("vanadium-ion-channel"){{
			size = 2;
			linkValues = Circles.C4L;
			edgeTiles = Circles.C4E;

			requirements(Category.power, with(acrylic, 109, platinum, 77, vanadium, 65, galvanizedSubunit, 34));
			researchCost = with(acrylic, 1500, galvanizedSubunit, 750, platinum, 1000, vanadium, 1250);

			consumeItem(vanadium, 1);
			itemDuration = 0.5f*s;
			consumeLiquids(new LiquidStack(platinacid, 18/s), new LiquidStack(pyridine, 24/s));


			powerProduction = 1250/s;

			ambientSound = Sounds.spellLoop;
			ambientSoundVolume *= 7f;
			//TODO Drawer
			drawer = new DrawMulti(
					new DrawRegion("-bottom"),
					new DrawSoftMulticolorParticles(new Color[]{PolarPal.vanIon0, PolarPal.vanIon1, PolarPal.vanIon2, PolarPal.vanIon3}),
					new DrawDefault()
			);
		}};

		conjunctionExploitationController = new MulticircleReactor("conjunction-exploitation-controller"){{
			size = 2;
			linkValues = Circles.TOROID7L;
			edgeTiles = Circles.TOROID7E;
			requirements(Category.power, with(vinylComposite, 1)); //TODO fix

			consumePower(500/s);
			consumeLiquid(cryofluid, 12/s); //TODO replace with Freon once its added
			consumeItem(explosiveTrinolCharge);
			itemDuration = 5*s;

			powerProduction = 3000/s;

			ambientSound = PolarSounds.electroblast;
			ambientSoundVolume *= 1.75f;
			drawer = new DrawMulti(
				new DrawOffsetRegion("-bottom"){{x=y=48*px;}},
				new DrawOffsetPlasma(48*px, 48*px, PolarPal.explosiveTrinolCharge, PolarPal.explosiveTrinolChargeMiddark),
				new DrawOffsetRegion(""){{x=y=48*px;}}
			);
		}};
	}
}
