package polarform;

import mindustry.Vars;
import mindustry.game.Schematic;
import mindustry.game.Schematics;
import mindustry.mod.Mod;
import mindustry.world.blocks.storage.CoreBlock;
import polarform.content.Block.PolarBlocks;
import polarform.content.*;
import polarform.content.Block.PolarEffectBlocks;
import polarform.graphics.PolarCacheLayer;

public class PolarMain extends Mod{

    public PolarMain(){

    }

    @Override
    public void loadContent(){
        PolarSounds.load();

        PolarItems.load();
        PolarLiquids.load();

        PolarUnits.load();

        PolarCacheLayer.load();

        PolarBlocks.load();

        PolarPlanets.load();
        PolarSectors.load();
        PolarWeather.load();

        FulleraTechTree.load();

        Schematic coreOrigin = Schematics.readBase64("bXNjaAF4nGNgZmBmZmDJS8xNZeBxzi9KtVLwL8pMz8xj4E5JLU4uyiwoyczPY2BgYMtJTErNKWZgio5lZBAryM9JLNJNyy/K1U0GatLNh+hhYGAEISABAAM3Fow=");
        if(!Vars.schematics.getLoadouts((CoreBlock) PolarEffectBlocks.coreOrigin).contains(coreOrigin)){
            Vars.schematics.getLoadouts((CoreBlock)PolarEffectBlocks.coreOrigin).clear();
            Vars.schematics.getLoadouts((CoreBlock)PolarEffectBlocks.coreOrigin).add(coreOrigin);
        }
    }
}
