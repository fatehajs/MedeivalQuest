package utilz;

import Entities.Fireball;
import Entities.Snake;
import Entities.TreasureBox;
import Main.Game;
import java.awt.Color;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import states.Playing;
import static utilz.Constants.EnemyConstants.snake;

public class LoadSave {
    public static final String PLAYER_ATLAS = "game.png";
    public static final String LEVEL_ATLAS = "main1.png";
    //public static final String LEVEL_ONE_DATA = "level_one_data.png";
    public static final String LevelData = "newlevel.png";
    public static final String playingBg="aly.png";
     public static final String snakeImage="snak.png";
     public static final String treasureboxImage="box.png";
     public static final String heart="heart.png";
     public static final String fireball="fireball.png";
    public static BufferedImage GetSpriteAtlas(String fileName) {
        BufferedImage img = null;
        InputStream is = LoadSave.class.getResourceAsStream("/res/" + fileName);
        if (is == null) {
    System.out.println("Failed to load: " + fileName);
    }

        try {
            img = ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
              is.close();
            } catch (IOException e) {
                e.printStackTrace();

            }
        }
        return img;

    }
   
   public static ArrayList<Snake>GetSnakes(){
      BufferedImage img=GetSpriteAtlas(LevelData);
      ArrayList<Snake>list=new ArrayList<>();
       for (int j = 0; j < img.getHeight(); j++) 
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i,j));
                int red = color.getGreen();
                if (red == snake )
                {list.add(new Snake(i*Game.tilesSize,j*Game.tilesSize));}
               
   }
        return list;
   }
   public static ArrayList<TreasureBox>GetTreasures(){
       ArrayList<TreasureBox>list=new ArrayList<>();
       
          list.add(new TreasureBox(50,290));
           list.add(new TreasureBox(300,290));
          list.add(new TreasureBox(555,180));
           list.add(new TreasureBox(750,350));
            list.add(new TreasureBox(1190,400));
             list.add(new TreasureBox(1380,390));
           list.add(new TreasureBox(1600,120));
            list.add(new TreasureBox(1990,190));
             list.add(new TreasureBox(2600,280));
              list.add(new TreasureBox(3500,150));
               list.add(new TreasureBox(4600,250));
                list.add(new TreasureBox(5850,180));
                list.add(new TreasureBox(6850,300));
                list.add(new TreasureBox(7850,295));
                list.add(new TreasureBox(8150,290));
                list.add(new TreasureBox(8850,230));
                list.add(new TreasureBox(9850,170));
                list.add(new TreasureBox(10850,150));
                list.add(new TreasureBox(11850,220));
                list.add(new TreasureBox(12850,290));
                list.add(new TreasureBox(16850,200));
                list.add(new TreasureBox(19850,200));
                list.add(new TreasureBox(19900,290));
                
          
       return list;
    
   }
   public static int[][] GetLevelData() {
       
        BufferedImage img = GetSpriteAtlas(LevelData);
 int[][] lvlData = new int[img.getHeight()][img.getWidth()];

        for (int j = 0; j < img.getHeight(); j++) 
            for (int i = 0; i < img.getWidth(); i++) {

             
                Color color = new Color(img.getRGB(i,j));
                int red = color.getRed();
                if (red >=48 )
                    red = 0;
                lvlData[j][i] = red;
               // System.out.println("Tile at [" + i + "," + j + "] = " + red);
          }
              
         return lvlData;
    }
  
public static BufferedImage GetFireballImage() {
    return GetSpriteAtlas(fireball);
}
public static ArrayList<Fireball>GetFireballs(Playing playing){
    ArrayList<Fireball>list=new ArrayList<>();
     list.add(new Fireball(800, 250, playing));
      list.add(new Fireball(1200, 250, playing));
       list.add(new Fireball(2000, 250, playing));
        list.add(new Fireball(3500, 250, playing));
         list.add(new Fireball(4900, 250, playing));
          list.add(new Fireball(5500, 250, playing));
           list.add(new Fireball(6300, 250, playing));
            list.add(new Fireball(7900, 250, playing));
             list.add(new Fireball(8400, 250, playing));
              list.add(new Fireball(9000, 250, playing));
               list.add(new Fireball(10600, 250, playing));
                list.add(new Fireball(11700, 250, playing));
                 list.add(new Fireball(12400, 250, playing));
                  list.add(new Fireball(13000, 250, playing));
                   list.add(new Fireball(14400, 250, playing));
                    list.add(new Fireball(17400, 250, playing));
                     list.add(new Fireball(19400, 250, playing));
               
               return list;
}
}