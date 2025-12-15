package polarform;

import mindustry.mod.Mod;
import polarform.content.*;
import polarform.content.Block.PolarBlocks;
import polarform.graphics.PolarCacheLayer;

public class PolarMain extends Mod{

    public PolarMain(){

    }

    @Override
    public void loadContent(){
        PolarItems.load();
        PolarLiquids.load();

        PolarUnits.load();

        PolarCacheLayer.load();

        PolarBlocks.load();

        PolarPlanets.load();
        PolarSectors.load();
        PolarWeather.load();

        FulleraTechTree.load();
    }
}
