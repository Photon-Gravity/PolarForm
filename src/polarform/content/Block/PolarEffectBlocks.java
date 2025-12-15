package polarform.content.Block;

import mindustry.type.Category;
import mindustry.world.Block;
import polarform.content.PolarUnits;
import polarform.type.block.circle.CircleCoreBlock;

import static mindustry.type.ItemStack.with;
import static polarform.content.PolarItems.*;

public class PolarEffectBlocks {
    public static Block coreOrigin;

    public static void load() {
        coreOrigin = new CircleCoreBlock("core-origin"){{
            size = 3;
            health = 750;
            requirements(Category.effect, with(platinum, 1000, vanadium, 875, galvanizedSubunit, 100));

            unitType = PolarUnits.operand;
            itemCapacity = 6000;
            alwaysUnlocked = true;
        }};
    }
}
