package polarform.util;

public class Consts {
	public static float px = 0.25f, s = 60;
	public static int rot(int rot, int delta){
		return (rot + delta) % 4;
	}
}
