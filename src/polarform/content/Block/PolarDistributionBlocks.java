package polarform.content.Block;

import arc.struct.Seq;
import mindustry.entities.units.BuildPlan;
import mindustry.input.Placement;
import mindustry.type.Category;
import mindustry.world.Block;
import mindustry.world.blocks.distribution.Duct;
import mindustry.world.blocks.distribution.ItemBridge;
import polarform.type.block.circle.CircleBridge;
import polarform.type.block.circle.CirclePriorityGate;
import polarform.type.block.circle.CircleRouter;

import static mindustry.type.ItemStack.with;
import static polarform.content.PolarItems.*;

public class PolarDistributionBlocks {
    public static Block archedDuct, cyclicSplitter, archBridge, cyclicPrioritizer;

    public static void load() {
        archedDuct = new Duct("arched-duct"){
            @Override
            public void init(){
                super.init();
                bridgeReplacement = archBridge;
            }

            @Override
            public void handlePlacementLine(Seq<BuildPlan> plans){
                if(bridgeReplacement == null) return;

                Placement.calculateBridges(plans, (ItemBridge)bridgeReplacement);
            }
            {
                requirements(Category.distribution, with(platinum, 1, vanadium, 1));
                researchCost = with(platinum, 4, vanadium, 4);
        }};

        cyclicSplitter = new CircleRouter("cyclic-splitter"){{
            health = 20;
            requirements(Category.distribution, with(platinum, 2, vanadium, 2));
            researchCost = with(platinum, 12, vanadium, 12);
        }};

//		cyclicValve = new CircleOverflowGate("cyclic-valve"){{
//			health = 20;
//			requirements(Category.distribution, with( gold, 4));
//		}};
//
//		reverseCyclicValve = new CircleOverflowGate("reverse-cyclic-valve"){{
//			health = 20;
//			invert = true;
//			requirements(Category.distribution, with( gold, 3, bismuth, 1));
//		}};

        archBridge = new CircleBridge("arch-bridge"){{
            health = 20;
            range = 4;
            hasPower = false;
            requirements(Category.distribution, with(platinum, 4, vanadium, 3));
            researchCost = with(platinum, 16, vanadium, 12);
        }};

        cyclicPrioritizer = new CirclePriorityGate("cyclic-prioritizer"){{
            speed = 5f;
            health = 40;
            itemCapacity = 8;
            requirements(Category.distribution, with(vanadium, 1, platinum, 2, acrylic, 3));
            researchCost = with(vanadium, 10, platinum, 20, acrylic, 30);
        }};
    }
}
