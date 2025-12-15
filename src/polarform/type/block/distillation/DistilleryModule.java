package polarform.type.block.distillation;

public interface DistilleryModule {
	int getOrder();

	void linkTo(DistilleryBase prev);
	void linkTo(DistilleryModule prev);

	void setNextPos(int tileX, int tileY);

	DistilleryBase getLinkedDistiller();

	void communicateShouldWork(boolean shouldWork);
}
