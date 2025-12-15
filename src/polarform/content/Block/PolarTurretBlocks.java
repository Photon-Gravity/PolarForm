package polarform.content.Block;

import mindustry.content.Fx;
import mindustry.entities.bullet.MissileBulletType;
import mindustry.entities.pattern.ShootBarrel;
import mindustry.gen.Sounds;
import mindustry.graphics.Pal;
import mindustry.type.Category;
import mindustry.world.Block;
import mindustry.world.draw.DrawTurret;
import polarform.graphics.PolarPal;
import polarform.type.block.circle.CircleItemTurret;

import static mindustry.type.ItemStack.with;
import static polarform.content.PolarItems.*;
import static polarform.util.Consts.px;
import static polarform.util.Consts.s;

public class PolarTurretBlocks {
    public static Block track;

    public static void load() {
        track = new CircleItemTurret("track"){{
            health = 1300;
            requirements(Category.turret, with(platinum, 45, vanadium, 51, galvanizedSubunit, 12));

            outlineColor = PolarPal.outline;
            size = 3;

            reload = 1.5f * s;
            shootSound = Sounds.missileSmall;
            range = 320f;

            shoot = new ShootBarrel() {{
                shotDelay = 5;
                shots = 3;
                barrels = new float[]{
                        -11 * px, 0, 0,
                        0, 0, 0,
                        11 * px, 0, 0,
                };
            }};
            ammo(platinum, new MissileBulletType(2, 25){{
                        frontColor = PolarPal.platinumLight;
                        backColor = PolarPal.platinumMidlight;
                        trailColor = Pal.accent;

                        homingPower = 0.1f;
                        homingRange = 96*px;

                        lifetime = 160f;

                        width = 8;
                        height = 8;

                        trailWidth = 2;
                        trailLength = 4;

                        trailEffect = Fx.airBubble;
                    }},
                    galvanizedSubunit, new MissileBulletType(2, 35){{
                        frontColor = PolarPal.galvanizedSubunitLight;
                        backColor = PolarPal.galvanizedSubunitMidlight;
                        trailColor = Pal.accent;

                        homingPower = 0.1f;
                        homingRange = 96*px;

                        lifetime = 160f;
                        reloadMultiplier = 1.5f;

                        width = 8;
                        height = 8;

                        trailWidth = 2;
                        trailLength = 4;

                        trailEffect = Fx.airBubble;
                    }});

            drawer = new DrawTurret("circular-");
        }};
    }
}
