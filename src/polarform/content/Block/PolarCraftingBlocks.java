package polarform.content.Block;

import mindustry.gen.Sounds;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.type.LiquidStack;
import mindustry.world.Block;
import mindustry.world.draw.*;
import polarform.content.PolarSounds;
import polarform.graphics.*;
import polarform.type.block.MulticircleCrafter;
import polarform.type.block.circle.CircleCrafter;
import polarform.type.block.distillation.CircleDistillationColumn;
import polarform.type.block.distillation.Distillate;
import polarform.type.block.distillation.MulticircleDistillationBase;
import polarform.util.Circles;

import static mindustry.type.ItemStack.with;
import static polarform.content.PolarItems.*;
import static polarform.content.PolarLiquids.*;
import static polarform.util.Consts.px;
import static polarform.util.Consts.s;

public class PolarCraftingBlocks {
	public static Block halogenicReactionBasin, galvanizer, tarBoiler, fractionationColumn, acroleicPolymerizer, vanadoceneSynthesizer, pyrolysisChamber, aromaticCatalyzer, exchangeThermolysisVessel, explosiveFrother;

	public static void load() {
		halogenicReactionBasin = new CircleCrafter("halogenic-reaction-basin"){{
			size = 2;
			requirements(Category.crafting, with(platinum, 10, vanadium, 17));
			researchCost = with(platinum, 20, vanadium, 34);

			hasLiquids = true;

			consumeItem(platinum, 1);
			consumeLiquids(new LiquidStack(chlorine, 6/s), new LiquidStack(naphtha, 12/s));
			consumePower(35/s);

			craftTime = 1*s;

			outputLiquid = new LiquidStack(platinacid, 12/s);

			ambientSound = PolarSounds.dissolveLoop;
			drawer = new DrawMulti(
					new DrawRegion("-bottom"),
					new DrawLiquidTile(naphtha, 9*px),
					new DrawLiquidTile(platinacid, 9*px),
					new DrawRegion("-rotor", 180/s, true),
					new DrawLiquidTile(chlorine, 9*px),
					new DrawDefault()
			);
		}};

		galvanizer = new CircleCrafter("galvanizer"){{
			size = 3;
			requirements(Category.crafting, with(platinum, 27, vanadium, 23));
			researchCost = with(platinum, 45, vanadium, 38);

			hasLiquids = true;

			consumeItem(vanadium, 2);
			consumeLiquid(platinacid, 18/s);
			consumePower(75/s);

			craftTime = 1.333f*s;

			outputItem = new ItemStack(galvanizedSubunit, 2);

			drawer = new DrawMulti(
					new DrawRegion("-bottom"),
					new DrawCultivator(){{bottomColor = PolarPal.outline; plantColor = PolarPal.platinacidDark; plantColorLight = PolarPal.platinacid; radius=6f; sides = 20; }},
					new DrawDefault()
			);
		}};

		tarBoiler = new MulticircleDistillationBase("tar-boiler"){{
			size = 2;
			requirements(Category.crafting, with(platinum, 45, vanadium, 30, galvanizedSubunit, 39));
			researchCost = with(platinum, 126, vanadium, 73, galvanizedSubunit, 63);
			linkValues = Circles.C4L;
			edgeTiles = Circles.C4E;

			itemCapacity = 30;

			consumeLiquid(tar, 72/s);
			consumePower(65/s);
			craftTime = 2 * s;

			distillates = new Distillate[]{
					new Distillate(vanadocene, 12/s),
					new Distillate(acetone, 36/s),
					new Distillate(pyridine, 24/s),
			};
			outputItems = new ItemStack[]{
					new ItemStack(soot, 3)
			};

			ambientSound = Sounds.steam;
			drawer = new DrawMulti(
					new DrawRegion("-bottom"),
					new DrawLiquidTile(tar),
					new DrawDefault()
			);
		}};

		fractionationColumn = new CircleDistillationColumn("fractionation-column"){{
			size = 3;
			requirements(Category.crafting, with(platinum, 27, vanadium, 19, galvanizedSubunit, 17));
			researchCost = with(platinum, 54, vanadium, 38, galvanizedSubunit, 34);
			liquidCapacity = 120;

			ambientSound = Sounds.none;
			drawer = new DrawMulti(
					new DrawDefault(),
					new DrawDistillationLiquid()
			);
		}};

		acroleicPolymerizer = new MulticircleCrafter("acroleic-polymerizer"){{
			size = 3;
			linkValues = Circles.C5L;
			edgeTiles = Circles.C5E;
			requirements(Category.crafting, with(platinum, 39, vanadium, 45, galvanizedSubunit, 27));
			researchCost = with(platinum, 78, vanadium, 97, galvanizedSubunit, 63);
			rotate = false;
			itemCapacity = 24;

			consumePower(125/s);
			consumeLiquids(
					new LiquidStack(acetone, 54/s),
					new LiquidStack(naphtha, 36/s),
					new LiquidStack(vanadocene, 24/s)
			);
			consumeItem(vanadium, 1);
			craftTime = 1.5f * s;

			outputItem = new ItemStack(acrylic, 6);

			drawer = new DrawMulti(
					new DrawRegion("-bottom"),
					new DrawPart("-extrude", 13*px, 0, x -> (x/s) % 1),
					new DrawUnboundedLiquid(vanadocene){{padLeft=padTop=-13*px;padBottom=padRight=69*px;}},
					new DrawDefault()
			);
		}};

		vanadoceneSynthesizer = new CircleCrafter("vanadocene-synthesizer"){{
			size = 2;
			requirements(Category.crafting, with(vanadium, 10, galvanizedSubunit, 15, platinum, 10));
			researchCost = with(vanadium, 35, galvanizedSubunit, 45, platinum, 20);

			consumePower(40/s);
			consumeLiquids(
					new LiquidStack(chlorine, 6/s),
					new LiquidStack(naphtha, 12/s)
			);
			consumeItem(vanadium, 1);
			craftTime = 1*s;

			outputLiquid = new LiquidStack(vanadocene, 12/s);

			drawer = new DrawMulti(
					new DrawRegion("-bottom"),
					new DrawLiquidTile(vanadocene, 8*px),
					new DrawRegionStack("", 0f, "-rotor", 270/s, "-top", 0f)
			);
		}};
		pyrolysisChamber = new CircleCrafter("pyrolysis-chamber"){{
			size = 3;
			requirements(Category.crafting, with(acrylic, 37, galvanizedSubunit, 20, platinum, 44));
			researchCost = with(acrylic, 132, galvanizedSubunit, 68, platinum, 84);
			itemCapacity = 24;

			consumePower(100/s);
			consumeLiquid(vanadocene,  30/s);
			craftTime = s;

			outputItems = with(vanadium, 2, soot, 6);
			outputLiquid = new LiquidStack(chlorine, 6/s);

			drawer = new DrawMulti(
					new DrawRegion("-bottom"),
					new DrawLiquidTile(vanadocene, 10*px),
					new DrawArcSmelt(),
					new DrawDefault()
			);
		}};

		aromaticCatalyzer = new CircleCrafter("aromatic-catalyzer"){{
			size = 3;
			requirements(Category.crafting, with(vanadium, 49, platinum, 24, acrylic, 56, galvanizedSubunit, 14));
			researchCost = with(vanadium, 77, platinum, 72, acrylic, 101, galvanizedSubunit, 35);

			consumePower(160/s);
			consumeLiquids(new LiquidStack(naphtha, 54/s), new LiquidStack(platinacid, 12/s));
			craftTime = 2*s;

			outputLiquid = new LiquidStack(aroma, 72/s);
			outputItem = new ItemStack(platinum, 1);

			drawer = new DrawMulti(
					new DrawRegion("-bottom"),
					new DrawLiquidTile(naphtha, 17*px),
					new DrawLiquidTile(aroma){{padRight = 84*px; padLeft = 3*px; padTop = padBottom = 34*px;}},
					new DrawLiquidTile(aroma){{padRight = 3*px; padLeft = 84*px; padTop = padBottom = 34*px;}},
					new DrawLiquidTile(aroma){{padTop = 84*px; padBottom = 3*px; padRight = padLeft = 34*px;}},
					new DrawLiquidTile(aroma){{padTop = 3*px; padBottom = 84*px; padRight = padLeft = 34*px;}},
					new DrawRegionStack("-rotor", -270/s, "", 0f)
			);
		}};

		exchangeThermolysisVessel = new CircleCrafter("exchange-thermolysis-vessel"){{
			size = 3;
			requirements(Category.crafting, with(acrylic, 40, galvanizedSubunit, 8, platinum, 14, vanadium, 12));
			researchCost = with(acrylic, 160, galvanizedSubunit, 40, platinum, 42, vanadium, 36);
			rotate = true;
			rotateDraw = false;

			consumeLiquids(new LiquidStack(acetone, 18/s), new LiquidStack(pyridine, 12/s));

			outputLiquids = new LiquidStack[]{new LiquidStack(nitride, 6/s), new LiquidStack(ethylene, 30/s)};
			liquidOutputDirections = new int[]{0, 2};

			ambientSound = Sounds.electricHum;
			drawer = new DrawMulti(
					new DrawDefault(),
					new DrawLiquidOutputs()
			);
		}};

		explosiveFrother = new MulticircleCrafter("explosive-frother"){{
			size = 2;
			linkValues = Circles.C4L;
			edgeTiles = Circles.C4E;
			rotate = false;

			itemCapacity = 24;

			requirements(Category.crafting, with(acrylic, 125, platinum, 67, vanadium, 51, galvanizedSubunit, 38));
			researchCost = with(acrylic, 375, platinum, 133, vanadium, 121, galvanizedSubunit, 53);

			consumeLiquids(new LiquidStack(aroma, 36/s), new LiquidStack(naphtha, 18/s), new LiquidStack(nitride, 12/s));
			consumeItem(acrylic, 2);
			consumePower(400/s);
			craftTime = 3f*s;

			outputItem = new ItemStack(explosiveTrinolCharge, 8);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawAdvCultivator(PolarPal.naphthaMiddark.cpy().mul(0.75f).add(PolarPal.explosiveTrinolChargeMiddark.cpy().mul(0.25f)), PolarPal.naphtha.cpy().mul(0.75f).add(PolarPal.explosiveTrinolCharge.cpy().mul(0.25f)), -28*px, -15*px),
				new DrawAdvCultivator(PolarPal.naphthaMiddark.cpy().mul(0.5f).add(PolarPal.explosiveTrinolChargeMiddark.cpy().mul(0.5f)), PolarPal.naphtha.cpy().mul(0.5f).add(PolarPal.explosiveTrinolCharge.cpy().mul(0.5f)), 0, 32*px),
				new DrawAdvCultivator(PolarPal.naphthaMiddark.cpy().mul(0.25f).add(PolarPal.explosiveTrinolChargeMiddark.cpy().mul(0.75f)), PolarPal.naphtha.cpy().mul(0.25f).add(PolarPal.explosiveTrinolCharge.cpy().mul(0.75f)), 28*px, -15*px),
				new DrawOffsetRegion("-rotor", 180/s, true){{x=-28*px;y=-15*px;}},
				new DrawOffsetRegion("-rotor", -360/s, true){{y=32*px;}},
				new DrawOffsetRegion("-rotor", 540/s, true){{x=28*px;y=-15*px;}},
				new DrawDefault()
			);
		}};
	}
}
