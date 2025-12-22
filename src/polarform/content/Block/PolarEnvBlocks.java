package polarform.content.Block;

import mindustry.content.StatusEffects;
import mindustry.world.Block;
import mindustry.world.blocks.environment.*;
import polarform.content.PolarAttr;
import polarform.content.PolarLiquids;
import polarform.graphics.PFx;
import polarform.graphics.PolarCacheLayer;

import static polarform.content.PolarItems.*;
import static polarform.content.PolarLiquids.tar;

public class PolarEnvBlocks {
	public static Block
		frailanite, denseFrailanite, sparseFrailanite, frailaniteWall, frailaniteBoulder,
		halocarbon, halocarbonVent, halocarbonWall, halocarbonBoulder,
		halodilute, halodiluteWall,
		graphenite, sparseGraphenite, grapheniteWall, grapheniteChunk, grapheniteDiamondChunk, grapheniteBoulder,

		bitumenFloor, bitumenWall, bitumenBoulder,


		vanadiumOre, platinumOre,
		moissaniteFloor, moissaniteWall,

		tarLake, platinacidLake
		;
	public static void load(){
		frailanite = new Floor("frailanite"){{
			variants = 5;
		}};
		denseFrailanite = new Floor("dense-frailanite"){{
			variants = 5;
			blendGroup = frailanite;
		}};

		sparseFrailanite = new Floor("sparse-frailanite"){{
			variants = 5;
			blendGroup = frailanite;
		}};

		frailaniteWall = new StaticWall("frailanite-wall"){{
			variants = 5;
			sparseFrailanite.asFloor().wall = this;
			frailanite.asFloor().wall = this;
			denseFrailanite.asFloor().wall = this;
		}};

		frailaniteBoulder = new Prop("frailanite-boulder"){{
			variants = 5;
			sparseFrailanite.asFloor().decoration = this;
			frailanite.asFloor().decoration = this;
			denseFrailanite.asFloor().decoration = this;
		}};

		halocarbon = new Floor("halocarbon"){{
			variants = 5;
		}};

		halocarbonVent = new SteamVent("halocarbon-vent"){{
			variants = 3;
			blendGroup = parent = halocarbon;
			attributes.set(PolarAttr.chlorine, 1f);
			effect = PFx.halofrothVent;
		}};

		halocarbonWall = new StaticWall("halocarbon-wall"){{
			variants = 5;
			halocarbon.asFloor().wall = this;
		}};

		halocarbonBoulder = new Prop("halocarbon-boulder"){{
			variants = 5;
			halocarbon.asFloor().decoration = this;
		}};

		halodilute = new Floor("halodilute"){{
			variants = 5;
		}};

		halodiluteWall = new StaticWall("halodilute-wall"){{
			variants = 5;
			halodilute.asFloor().wall = this;
		}};

		graphenite = new Floor("graphenite"){{
			variants = 5;
		}};

		sparseGraphenite = new Floor("sparse-graphenite"){{
			variants = 5;
			blendGroup = graphenite;
		}};

		grapheniteWall = new StaticWall("graphenite-wall"){{
			variants = 5;
			sparseGraphenite.asFloor().wall = this;
			graphenite.asFloor().wall = this;
		}};

		grapheniteChunk = new TallBlock("graphenite-chunk"){{
			variants = 5;
			shadowAlpha = 0f;
		}};

		grapheniteDiamondChunk = new TallBlock("graphenite-diamond-chunk"){{
			variants = 5;
			shadowAlpha = 0f;
		}};

		grapheniteBoulder = new Prop("graphenite-boulder"){{
			variants = 5;
			sparseGraphenite.asFloor().decoration = this;
			graphenite.asFloor().decoration = this;
		}};

		bitumenFloor = new Floor("bitumen-floor"){{
			variants = 5;
		}};

		bitumenWall = new StaticWall("bitumen-wall"){{
			variants = 5;
			bitumenFloor.asFloor().wall = this;
		}};

		bitumenBoulder = new Prop("bitumen-boulder"){{
			variants = 5;
			bitumenFloor.asFloor().decoration = this;
		}};

		vanadiumOre = new OreBlock("vanadium-ore"){{
			itemDrop = vanadium;
			variants = 4;
		}};

		platinumOre = new OreBlock("platinum-ore"){{
			itemDrop = platinum;
			variants = 4;
		}};

		moissaniteFloor = new Floor("moissanite-floor"){{
			variants = 5;
			itemDrop = moissanite;
		}};

		moissaniteWall = new StaticWall("moissanite-wall"){{
			variants = 5;
			moissaniteFloor.asFloor().wall = this;
		}};

		tarLake = new Floor("tar-lake"){{
			variants = 0;
			liquidDrop = tar;
			speedMultiplier = 0.5f;
			status = StatusEffects.tarred;
			isLiquid = true;
			drownTime = 200f;
			cacheLayer = PolarCacheLayer.tarLayer;
		}};
		platinacidLake = new Floor("platinacid-lake"){{
			variants = 0;
			liquidDrop = PolarLiquids.platinacid;
			speedMultiplier = 0.5f;
			isLiquid = true;
			drownTime = 0.01f; //instakill
			cacheLayer = PolarCacheLayer.platinacidLayer;
		}};
	}
}
