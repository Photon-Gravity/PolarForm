package polarform.content.Block;

import mindustry.content.Fx;
import mindustry.gen.Sounds;
import mindustry.type.Category;
import mindustry.type.LiquidStack;
import mindustry.world.Block;
import mindustry.world.draw.*;
import mindustry.world.meta.BlockGroup;
import polarform.content.PolarAttr;
import polarform.type.block.circle.CircleAttributeCrafter;
import polarform.type.block.circle.CircleCrafter;
import polarform.type.block.circle.CircleDrill;

import static mindustry.type.ItemStack.with;
import static polarform.content.PolarItems.platinum;
import static polarform.content.PolarItems.vanadium;
import static polarform.content.PolarLiquids.chlorine;
import static polarform.content.PolarLiquids.naphtha;
import static polarform.util.Consts.px;
import static polarform.util.Consts.s;

public class PolarProductionBlocks {
    public static Block cavitationDrill, siphon, halogenDome;

    public static void load() {
        cavitationDrill = new CircleDrill("cavitation-drill"){{
            size = 2;
            requirements(Category.production, with(vanadium, 15, platinum, 8));
            researchCost = with(vanadium, 10, platinum, 6);

            tier = 1;
            drillTime = 1.75f*s;

            consumePower(50/s);
            liquidBoostIntensity = 1f;

            rotateSpeed = 720/s;
            updateEffect = Fx.airBubble;
        }};

        siphon = new CircleCrafter("siphon"){{
            size = 1;
            requirements(Category.production, with(platinum, 6, vanadium, 4));
            researchCost = with(platinum, 4, vanadium, 3);

            outputLiquid = new LiquidStack(naphtha, 18/s);
            hasLiquids = true;

            drawer = new DrawMulti(
                    new DrawRegion("-bottom"),
                    new DrawLiquidRegion(naphtha),
                    new DrawDefault()
            );
        }};
        halogenDome = new CircleAttributeCrafter("halogen-dome"){{
            requirements(Category.production, with(vanadium, 30, platinum, 24));
            researchCost = with(vanadium, 15, platinum, 12);
            size = 3;
            group = BlockGroup.liquids;

            attribute = PolarAttr.chlorine;
            minEfficiency = 9f - 0.0001f;
            baseEfficiency = 0f;
            displayEfficiency = false;
            boostScale = 1f / 9f;

            itemCapacity = 0;
            liquidCapacity = 75f;
            hasLiquids = true;

            outputLiquid = new LiquidStack(chlorine, 36/s);

            ambientSound = Sounds.spellLoop;
            ambientSoundVolume = 0.06f;
            drawer = new DrawMulti(
                    new DrawRegion("-bottom"),
                    new DrawLiquidTile(chlorine, 9*px),
                    new DrawDefault()
            );
        }};
    }
}
