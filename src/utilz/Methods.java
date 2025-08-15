package utilz;

import Main.Game;

public class Methods {
    public static boolean CanMoveHere(float x,float y,float width,float height,int[][] lvlData ){
        if(!IsSolid(x,y,lvlData))
            if(!IsSolid(x+width,y+height,lvlData))
                if(!IsSolid(x+width,y,lvlData))
                 if(!IsSolid(x,y+height,lvlData))
                     return true;
        return false;
    }
    private static boolean IsSolid(float x, float y, int[][] lvlData){
        int maxWidth=lvlData[0].length*Game.tilesSize;
        if(x<0 || x>= maxWidth)
            return true;
        if (y<0|| y>= Game.gameHeight)
            return true;
        float xIndex=x/Game.tilesSize;
        float yIndex =y/Game.tilesSize;
         int value = lvlData[(int) yIndex][(int)xIndex];
         if(value>=48 || value <0 || value!=11)
             return true;
         return false;
    }
}
