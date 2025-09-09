package game.environment;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.animals.Bear;
import game.animals.Deer;
import game.animals.Wolf;
import game.player.Player;

import java.util.Arrays;
import java.util.List;

public class Earth extends World {
    public Earth(Display display) {
        super(display);
    }

    public void constructWorld() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);

        List<String> map = Arrays.asList(
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................"
        );

        GameMap gameMap = new GameMap("Forest", groundCreator, map);
        this.addGameMap(gameMap);

        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, gameMap.at(1, 1));


        //Add animals
        Deer deer = new Deer();
        Wolf wolf = new Wolf(player);
        Bear bear = new Bear(player);


        //place on map
        gameMap.at(2,3).addActor(deer);
        gameMap.at(6,7).addActor(wolf);
        gameMap.at(5,9).addActor(bear);

        //Add trees
        gameMap.at(2, 2).setGround(new AppleTree());
        gameMap.at(4, 4).setGround(new HazelnutTree());
        gameMap.at(10, 3).setGround(new YewberryTree());

        //place on map



    }
}
