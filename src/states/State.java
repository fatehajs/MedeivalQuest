package states;

import Main.Game;

public class State {

    public static int state;
    protected Game game;
    public State(Game game){
        this.game=game;
    }
    public Game getGame(){
        return game;
    }
}
