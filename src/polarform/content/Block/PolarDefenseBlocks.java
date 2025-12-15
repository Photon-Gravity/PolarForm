package polarform.content.Block;

import mindustry.type.Category;
import mindustry.world.Block;
import polarform.type.block.circle.BlockerPole;

import static mindustry.type.ItemStack.with;
import static polarform.content.PolarItems.platinum;

public class PolarDefenseBlocks {
    public static Block platinumBlockerPole, platinumBlockerPillar;

    public static void load() {
        platinumBlockerPole = new BlockerPole("platinum-blocker-pole"){{
            size = 1;
            health = 400;
            requirements(Category.defense, with(platinum, 15));
        }};

        platinumBlockerPillar = new BlockerPole("platinum-blocker-pillar"){{
            size = 2;
            health = 1600;
            requirements(Category.defense, with(platinum, 60));
        }};
    }
}
