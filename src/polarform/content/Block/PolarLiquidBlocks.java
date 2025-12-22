package polarform.content.Block;

import mindustry.type.Category;
import mindustry.world.Block;
import polarform.graphics.PolarPal;
import polarform.type.block.UnobtrusiveConduit;
import polarform.type.block.circle.*;

import static mindustry.type.ItemStack.with;
import static polarform.content.PolarItems.*;
import static polarform.util.Consts.px;
import static polarform.util.Consts.s;

public class PolarLiquidBlocks {
    public static Block vacuumPump, fluidTube, fluidBulb, fluidAqueduct, fluidGauge;

    public static void load() {
        vacuumPump = new CirclePump("vacuum-pump"){{
            size = 2;
            requirements(Category.liquid, with(platinum, 7, vanadium, 11, galvanizedSubunit, 10));
            researchCost = with(platinum, 144, vanadium, 256, galvanizedSubunit, 457);

            pumpAmount = 6/s;
            consumePower(30/s);
        }};

        fluidTube = new UnobtrusiveConduit("fluid-tube"){{
            size = 1;
            requirements(Category.liquid, with(platinum, 1));
            researchCost = with(platinum, 3);

            botColor = PolarPal.outline;

            leaks = false;
            liquidCapacity = 60;
        }};

        fluidBulb = new CircleLiquidRouter("fluid-bulb"){{
            size = 1;
            requirements(Category.liquid, with(platinum, 4));
            researchCost = with(platinum, 12);

            liquidPadding = 3 * px;
            liquidCapacity = 300f;
        }};

        fluidAqueduct = new CircleLiquidBridge("fluid-aqueduct"){{
            size = 1;
            requirements(Category.liquid, with(platinum, 6, vanadium, 1));
            researchCost = with(platinum, 18, vanadium, 3);
            liquidCapacity = 120f;

            range = 4;
        }};

        fluidGauge = new CircleLiquidPriorityGate("fluid-gauge"){{
            size = 1;
            requirements(Category.liquid, with(platinum, 2, galvanizedSubunit, 1, acrylic, 2));
            researchCost = with(platinum, 20, galvanizedSubunit, 10, acrylic, 20);
            liquidCapacity = 60f;
        }};
    }
}
