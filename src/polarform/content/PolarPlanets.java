package polarform.content;

import arc.graphics.Color;
import arc.math.geom.Vec3;
import mindustry.content.Planets;
import mindustry.graphics.g3d.HexMesh;
import mindustry.graphics.g3d.HexSkyMesh;
import mindustry.graphics.g3d.MultiMesh;
import mindustry.graphics.g3d.SunMesh;
import mindustry.maps.generators.PlanetGenerator;
import mindustry.type.Planet;
import mindustry.type.Weather;
import polarform.content.Block.PolarEffectBlocks;
import polarform.graphics.PolarPal;

import static polarform.util.Consts.s;

public class PolarPlanets {
    public static Planet incastelle, fullera;

    public static void load(){
        incastelle = new Planet("incastelle", null,  6f){{
            bloom = true;
            accessible = false;

            meshLoader = () -> new SunMesh(
                    this, 5,
                    5, 0.3, 3, 1.2, 1,
                    1.1f,
                    Color.valueOf("fffcab"),
                    Color.valueOf("fffed7"),
                    Color.valueOf("ffffff"),
                    Color.valueOf("e6fbff"),
                    Color.valueOf("cbf7ff")
            );
        }};

        fullera = new Planet("fullera", incastelle, 1f, 3){{
            generator = new PlanetGenerator() {
                @Override
                public float getHeight(Vec3 vec3) {
                    return 0;
                }

                @Override
                public Color getColor(Vec3 vec3) {
                    return PolarPal.naphtha;
                }
            };
            meshLoader = () -> new HexMesh(this, 5);
            atmosphereColor = Color.valueOf("373131");
            accessible = true;
            alwaysUnlocked = true;

            iconColor = PolarPal.naphtha;
            startSector = 30;

            cloudMeshLoader = () -> new MultiMesh(
                    new HexSkyMesh(this, 0, 0, 0.07F, 5, Color.valueOf("373131"), 1, 0F, 1.0F, 1F),
                    new HexSkyMesh(this, 2, 0.15F, 0.08F, 5, Color.valueOf("5e5858"), 2, 0.42F, 1.0F, 0.43F),
                    new HexSkyMesh(this, 3, 0.2F, 0.09F, 5, Color.valueOf("181111"), 2, 0.42F, 1.0F, 0.43F),
                    new HexSkyMesh(this, 4, 0.25F, 0.1F, 5, Color.valueOf("9a9696"), 2, 0.42F, 1.0F, 0.40F)
            );

            allowLaunchToNumbered = false;
            allowSectorInvasion = false;
            unlockedOnLand.add(PolarEffectBlocks.coreOrigin);
            defaultCore = PolarEffectBlocks.coreOrigin;


            landCloudColor = PolarPal.naphtha;
            ruleSetter = r -> {
                r.weather.add(new Weather.WeatherEntry(PolarWeather.naphthaOcean, 600*s, 600*s, 600*s, 600*s){{always = true;}});
            };

            updateLighting = false;


            itemWhitelist = PolarItems.fulleraItems;
            Planets.serpulo.hiddenItems.addAll(PolarItems.fulleraItems);
            Planets.erekir.hiddenItems.addAll(PolarItems.fulleraItems);
        }};
    }

}
