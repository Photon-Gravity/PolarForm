package polarform.type.block.distillation;

import mindustry.Vars;
import polarform.content.PolarStat;
import polarform.type.block.MulticircleCrafter;

public class MulticircleDistillationBase extends MulticircleCrafter {
	public Distillate[] distillates;

	public MulticircleDistillationBase(String name) {
		super(name);
		rotate = false;
	}

	@Override
	public void setStats() {
		super.setStats();
		stats.add(PolarStat.distillateGas, PolarStat.distillateGas(distillates));
	}

	public class MulticircleDistilationBaseBuild extends MultiBlockCrafterBuild implements DistilleryBase{
		public int columnX = -1, columnY = -1;

		@Override
		public void update() {
			super.update();
			if(columnX > -1 && columnY > -1 && !(Vars.world.build(columnX, columnY) instanceof CircleDistillationColumn.CircleDistillationColumnBuild)){
				columnX = columnY = -1;
			}
		}

		@Override
		public void updateEfficiencyMultiplier() {
			super.updateEfficiencyMultiplier();

			if(columnX > -1 && columnY > -1 && Vars.world.build(columnX, columnY) instanceof CircleDistillationColumn.CircleDistillationColumnBuild column){
				if (!column.shouldWork){
					efficiency = 0;
				}
			}
		}

		@Override
		public Distillate getDistillate(int i){
			return i < distillates.length ? distillates[i] : null;
		}

		@Override
		public void setModulePos(int tileX, int tileY) {
			columnX = tileX;
			columnY = tileY;
		}

		@Override
		public float getEfficiency() {
			return efficiency();
		}

		@Override
		public boolean canConnect() {
			return columnX == -1 && columnY == -1;
		}
	}
}
