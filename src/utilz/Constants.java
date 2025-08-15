package utilz;

import Main.Game;

public class Constants {
   public static class EnemyConstants{ 
    public static final int snake=0;
    
        public static final int idle=0;
        public static final int running=1;
         public static final int attack=2;
         public static final int hit=3;
         public static final int dead=4;
         
         public static final int snake_width_dif=94;
         public static final int snake_height_dif=94;
         
         public static final int snake_width=(int)(snake_width_dif*0.5);
         public static final int snake_height=(int)(snake_height_dif*0.6);
         public static final int snakeOffsetX=(int)(27*Game.scale);
         public static final int snakeOffsetY=(int)(9*Game.scale);
         
         
         public static int GetSpriteAmount(int enemyType,int enemyState) {
          switch(enemyType){
              case snake:
                  switch(enemyState){
                      case idle:
                          return 12;
                      case running:
                          return 12;
                      case attack:
                          return 7;
                      case hit:
                          return 7;
                      case dead:
                      return 6;
                      default:
                          return 1;  
              }
             
          } 
          
         return 1;
         }
}
    
    public static class Directions{
        public static final int LEFT=0;
        public static final int RIGHT=1;
        public static final int UP=2;
        public static final int DOWN=3;
    }
    public static class PlayerConstants{
        public static final int IDLE=0;
        public static final int RUNNING=1;
         public static final int JUMP=2;
         public static final int GROUND=3;
         public static final int ATTACK=4;


         public static int getSpriteAmount( int player_action){
             switch(player_action){
                 case RUNNING:
                 return 3;
                 case IDLE:
                 return 3;
                 case JUMP:
                 return 7;
                 case ATTACK:
                 return 10;
                 case GROUND:
                 default:
                     return 1;

             }
         }

    }
}
