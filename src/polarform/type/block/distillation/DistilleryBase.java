package polarform.type.block.distillation;

public interface DistilleryBase {
	Distillate getDistillate(int i);

	void setModulePos(int tileX, int tileY);

	float getEfficiency();

	boolean canConnect();
}
