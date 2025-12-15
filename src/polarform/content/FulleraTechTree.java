package polarform.content;

import arc.struct.ObjectFloatMap;
import arc.struct.Seq;
import mindustry.game.Objectives;
import mindustry.type.Item;
import polarform.content.Block.PolarEffectBlocks;

import static mindustry.Vars.content;
import static mindustry.content.TechTree.*;
import static polarform.content.Block.PolarCraftingBlocks.*;
import static polarform.content.Block.PolarDistributionBlocks.*;
import static polarform.content.Block.PolarLiquidBlocks.*;
import static polarform.content.Block.PolarPowerBlocks.*;
import static polarform.content.Block.PolarProductionBlocks.*;
import static polarform.content.PolarItems.*;
import static polarform.content.PolarLiquids.*;

public class FulleraTechTree {
	public static void load() {

		var costMultipliers = new ObjectFloatMap<Item>();
		for(var item : content.items()) costMultipliers.put(item, 1f);


		Seq<Objectives.Objective> fulleraSector = Seq.with(new Objectives.OnPlanet(PolarPlanets.fullera));

		PolarPlanets.fullera.techTree = nodeRoot("@planet.polar-form-fullera.name", PolarEffectBlocks.coreOrigin, true, () -> {
			node(cavitationDrill, Seq.with(new Objectives.Research(siphon)), () -> {

			});

			node(archedDuct, Seq.with(new Objectives.Research(cavitationDrill)), () -> {
				node(cyclicSplitter, () -> {
					node(cyclicPrioritizer, () -> {

					});
				});
				node(archBridge, () -> {

				});
			});

			node(fluidTube, Seq.with(new Objectives.Research(halogenDome)), () -> {
				node(fluidAqueduct, () -> {

				});
				node(fluidBulb, () -> {
					node(fluidGauge, () -> {

					});
				});
				node(vacuumPump, () -> { //remember to lock this behind sector #2

				});
			});

			node(halogenDome, fulleraSector, () -> {
				node(chlorineBurner, () -> {
					node(diffusionTurbine, Seq.with(new Objectives.Produce(soot)), () -> {

					});
					node(radialNode, () -> {

					});
					node(siphon, () -> {

					});
				});
			});

			node(halogenicReactionBasin, Seq.with(new Objectives.Research(siphon)), () -> {
				node(galvanizer, () -> {
					node(tarBoiler, Seq.with(new Objectives.Produce(tar)), () -> {
						node(vanadoceneSynthesizer, () -> {

						});
						node(pyrolysisChamber, () -> {

						});
						node(acroleicPolymerizer, () -> {
							node(exchangeThermolysisVessel, () -> {
								node(explosiveFrother, () -> {

								});
							});
						});
					});
					node(fractionationColumn, Seq.with(new Objectives.Produce(tar)), () -> {

					});
				});
				node(aromaticCatalyzer, () -> {

				});
			});

			nodeProduce(vanadium, () -> {
				nodeProduce(platinum, () -> {
					nodeProduce(naphtha, () -> {
						nodeProduce(aroma, () -> {

						});
					});
					nodeProduce(chlorine, () -> {
						nodeProduce(platinacid, () -> {

						});
					});
					nodeProduce(galvanizedSubunit, () -> {
						nodeProduce(tar, () -> {
							nodeProduce(soot, () -> {});
							nodeProduce(vanadocene, () -> {});
							nodeProduce(acetone, () -> {
								nodeProduce(acrylic, () -> {

								});
							});
							nodeProduce(pyridine, () -> {
								nodeProduce(nitride, () -> {
									nodeProduce(explosiveTrinolCharge, () -> {

									});
									nodeProduce(vinylComposite, () -> {

									});
								});
								nodeProduce(ethylene, () -> {

								});
							});
						});
					});
				});
			});
		});
	}
}
