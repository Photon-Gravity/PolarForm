package polarform.util;

import arc.math.geom.Geometry;
import mindustry.Vars;
import mindustry.graphics.Drawf;
import mindustry.graphics.Pal;

import static polarform.util.Consts.px;

public class PlaceCheck {


	public static void drawCrossesList(int x, int y, int[] posList){
		for(int i=0; i<posList.length; i+=2){
			drawCross(x + posList[i], y + posList[i+1]);
		}
	}

	public static void drawCrossesRect(int x, int y, int s){
		int sidewaysOffset = -(int)Math.floor((s-1)/2f);

		for(int i=0;i<4;i++){
			int xOffset = i == 0 ? (int)Math.ceil((s-1)/2f)+1 : (i == 2 ? sidewaysOffset-1 : 0);
			int yOffset = i == 1 ? (int)Math.ceil((s-1)/2f)+1 : (i == 3 ? sidewaysOffset-1 : 0);

			int sidewaysDirection = i ==0 || i == 2 ? 1 : 0;

			for(int j=0; j < s; j++){
				drawCross(x + xOffset + (j+sidewaysOffset) * Geometry.d4x(sidewaysDirection), y + yOffset + (j+sidewaysOffset) * Geometry.d4y(sidewaysDirection));
			}
		}
	}
	public static void drawCross(int x, int y){

//		Drawf.line(Pal.remove, 8*x+6*px, 8*y+6*px, 8*x-6*px, 8*y-6*px);
//		Drawf.line(Pal.remove, 8*x-6*px, 8*y+6*px, 8*x+6*px, 8*y-6*px);

		boolean placeable = !( Vars.world.tile(x, y) != null && Vars.world.tile(x, y).block() != null && Vars.world.tile(x, y).block().solid);

		Drawf.square(8*x, 8*y, 12*px, 0, placeable ? Pal.accent : Pal.remove);
	}

	public static boolean unobstructedBlock(int x, int y){
		return !(Vars.world.tile(x, y) != null && Vars.world.tile(x, y).block() != null &&  Vars.world.tile(x, y).block().solid);
	}

	public static boolean unobstructedRect(int x, int y, int s){
		int sidewaysOffset = -(int)Math.floor((s-1)/2f);

		for(int i=0;i<4;i++){
			int xOffset = i == 0 ? (int)Math.ceil((s-1)/2f)+1 : (i == 2 ? sidewaysOffset-1 : 0);
			int yOffset = i == 1 ? (int)Math.ceil((s-1)/2f)+1 : (i == 3 ? sidewaysOffset-1 : 0);

			int sidewaysDirection = i ==0 || i == 2 ? 1 : 0;

			for(int j=0; j < s; j++){
				if(!unobstructedBlock(x + xOffset + (j+sidewaysOffset) * Geometry.d4x(sidewaysDirection), y + yOffset + (j+sidewaysOffset) * Geometry.d4y(sidewaysDirection))){
					return false;
				}
			}
		}
		return true;
	}

	public static boolean unobstructedTiles(int x, int y, int[] edgeTiles){
		boolean out = true;
		for(int i=0; i < edgeTiles.length; i+=2){
			out = unobstructedBlock(x + edgeTiles[i], y + edgeTiles[i + 1]);
			if(!out){
				break;
			}
		}
		return out;
	}
}
