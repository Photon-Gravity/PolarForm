package polarform.content;

import mindustry.ai.types.BuilderAI;
import mindustry.content.Fx;
import mindustry.entities.bullet.BulletType;
import mindustry.entities.bullet.MissileBulletType;
import mindustry.entities.part.RegionPart;
import mindustry.entities.pattern.ShootAlternate;
import mindustry.gen.Sounds;
import mindustry.gen.UnitEntity;
import mindustry.graphics.Pal;
import mindustry.type.UnitType;
import mindustry.type.Weapon;
import mindustry.type.weapons.RepairBeamWeapon;
import polarform.graphics.PolarPal;

import static mindustry.Vars.tilesize;
import static polarform.util.Consts.px;
import static polarform.util.Consts.s;

public class PolarUnits {
	public static UnitType operand,
	accede, aquiesce, authorize, // generic assault submarines
	etch, embed, engrave, //artillery or railgun crabs  etch weapon offset - 56px
	grid, domain, lattice; //sonargun tanks

	public static void load(){
		operand = new UnitType("operand"){{
			coreUnitDock = true;
			controller = u -> new BuilderAI(true, 10);
			isEnemy = false;
			envDisabled = 0;
			constructor = UnitEntity::create;

			outlineColor = PolarPal.outline;

			range = 60f;
			faceTarget = true;
			targetPriority = -2;
			lowAltitude = false;
			mineFloor = true;
			mineHardnessScaling = false;
			flying = true;
			mineSpeed = 6f;
			mineTier = 1;
			buildSpeed = 1.2f;
			buildRange = 330f;
			drag = 0.2f;
			speed = 2f;
			rotateSpeed = 7f;
			accel = 0.21f;
			itemCapacity = 60;
			health = 300f;
			armor = 1f;
			hitSize = 9f;
			engineSize = 0;
			payloadCapacity = 2f * 2f * tilesize * tilesize;
			pickupUnits = false;
			vulnerableWithPayloads = true;

			fogRadius = 0f;
			targetable = false;
			hittable = false;

			setEnginesMirror(
				new UnitEngine(22*px, -12*px, 2.2f, 315f)
            );

			weapons.add(new RepairBeamWeapon(){{
				widthSinMag = 0.11f;
				reload = 20f;
				x = 0f;
				y = 6.5f;
				rotate = false;
				shootY = 0f;
				beamWidth = 0.7f;
				repairSpeed = 3.1f;
				fractionRepairSpeed = 0.06f;
				aimDst = 0f;
				shootCone = 15f;
				mirror = false;

				targetUnits = false;
				targetBuildings = true;
				autoTarget = false;
				controllable = true;
				laserColor = Pal.accent;
				healColor = Pal.accent;

				bullet = new BulletType(){{
					maxRange = 60f;
				}};
			}});
		}};

		accede = new UnitType("accede"){{
			isEnemy = false;
			envDisabled = 0;
			constructor = UnitEntity::create;

			outlineColor = PolarPal.outline;

			range = 60f;
			faceTarget = false;
			lowAltitude = false;
			mineHardnessScaling = false;
			flying = true;
			buildSpeed = 0;
			drag = 0.2f;
			speed = 1.5f;
			rotateSpeed = 4f;
			accel = 0.21f;
			itemCapacity = 60;
			health = 1500f;
			armor = 1f;
			hitSize = 176 * px;
			engineSize = 0;
			fogRadius = 60f;

			setEnginesMirror(
					new UnitEngine(35*px, -60*px, 4f, 315f)
			);
			engines.add(new UnitEngine(0, -81 * px, 2.2f, 270));

			weapons.add(new Weapon("polar-form-accede-mount"){{
				x = 26 * px;
				y = -6 * px;
				mirror = false;

				rotateSpeed = 2f;
				baseRotation = -90;
				rotationLimit = 90;
				shootCone = 120;
				reload = 0.5f * s;
				rotate = true;
				layerOffset = -1;

				outlineColor = PolarPal.outline;

				recoils = 2;
				recoil = 0;
				shoot = new ShootAlternate(22*px);
				shootSound = Sounds.missileSmall;

				parts.addAll(
						new RegionPart("-barrel-r"){{
							progress = PartProgress.recoil;
							recoilIndex = 1;
							moveY = -8 * px;
						}},
						new RegionPart("-barrel-l"){{
							progress = PartProgress.recoil;
							recoilIndex = 0;
							moveY = -8 * px;
						}}
				);
				bullet = new MissileBulletType(2, 25){{
					frontColor = PolarPal.energyLight;
					backColor = PolarPal.energyMidlight;
					trailColor = Pal.accent;

					homingPower = 0.1f;
					homingRange = 96*px;

					lifetime = 160f;

					width = 8;
					height = 8;

					trailWidth = 2;
					trailLength = 4;

					trailEffect = Fx.airBubble;
				}};
			}},
			new Weapon("polar-form-accede-mount"){{
				x = -26 * px;
				y = -6 * px;
				mirror = false;

				rotateSpeed = 2f;
				baseRotation = 90;
				rotationLimit = 90;
				shootCone = 120;
				reload = 0.5f * s;
				rotate = true;
				layerOffset = -1;

				outlineColor = PolarPal.outline;

				recoils = 2;
				recoil = 0;
				shoot = new ShootAlternate(22*px);
				shootSound = Sounds.missileSmall;

				parts.addAll(
						new RegionPart("-barrel-r"){{
							progress = PartProgress.recoil;
							recoilIndex = 1;
							moveY = -8 * px;
						}},
						new RegionPart("-barrel-l"){{
							progress = PartProgress.recoil;
							recoilIndex = 0;
							moveY = -8 * px;
						}}
				);

				bullet = new MissileBulletType(2, 25){{
					frontColor = PolarPal.energyLight;
					backColor = PolarPal.energyMidlight;
					trailColor = Pal.accent;

					homingPower = 0.1f;
					homingRange = 96*px;

					lifetime = 160f;

					width = 8;
					height = 8;

					trailWidth = 2;
					trailLength = 4;

					trailEffect = Fx.airBubble;
				}};
			}});
		}};
	}
}
