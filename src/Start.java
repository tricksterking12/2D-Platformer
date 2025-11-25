import com.sun.tools.javac.Main;

import java.awt.*;
import java.lang.Math;
import java.util.List;
import java.util.Scanner;


public class Start {

    //Window info
    public static int xMax;
    public static int yMax;
    public static int xScale;
    public static int yScale;

    public enum GameState{
        MENU,
        In_Game
    }

    public static void main(String[] args) {

        //TODO:
        //      call Player.harmed with arg of type
        //      World Gen
        //      Follow the player or make complicated single screen world


        //screen settings
        xMax = (int) (1600 * 0.5);
        yMax = (int)  (900 * 0.5);
        xScale = 100;
        yScale = 50;
        final int FPS = 20;

        //make screen
        StdDraw.setCanvasSize(xMax, yMax);
        StdDraw.setXscale(-xScale, xScale);
        StdDraw.setYscale(-yScale, yScale);
        StdDraw.enableDoubleBuffering();

        //Create gameState object and start in menu
        GameState currentState = GameState.MENU;

        //create world
        World world = new World();

        //Create Menu
        Menu menu = new Menu();

        //Game loop to run until state is dead
        while (true) {

            StdDraw.clear();

            //Run Menu
            if (currentState == GameState.MENU) {
                //tell menu to run
                menu.updateMenu();
                menu.draw();

                //make sure menu loaded
                if (menu.isFinished()) {

                    //collect world path
                    String worldPath = menu.getResult();

                    try {
                        //get world
                        world.loadLevel(worldPath);
                    } catch (Exception e) {
                        System.err.println("Failed to load level: " + e.getMessage());
                        System.exit(404);
                    }

                    //set status to In game
                    currentState = GameState.In_Game;
                }
            }

            //otherwise draw world
            else if (currentState == GameState.In_Game) {
                world.update();
                world.draw();
            }

            //Show Frame
            StdDraw.show();

            //Delay
            StdDraw.pause(1000 / FPS);
        }

/*

        //Create Scanner For Inputs
        Scanner In = new Scanner(System.in);

        //prompt user for world and loop 5 errors allowed
        for (int i = 0; i < 5; i++) {

            System.out.format("""
                    Would you like to load a world or generate a new one?
                    (new / load):\t""");
            String worldDecision = In.next();

            boolean inputHandled = false;

            if (worldDecision.equals("load")) {

                //get World String
                System.out.print("What is the world you want to play? ");
                String worldFilePath = In.next();

                try {
                    //get world
                    world.loadLevel(worldFilePath);
                    inputHandled = true;
                } catch (Exception e) {
                    System.err.println("Failed to load level: " + e.getMessage());
                }

            } else if (worldDecision.equals("new")) {
                //call world gen
                world.generateNewLevel();
                inputHandled = true;
            } else {
                //error bad input loop back
                System.out.println("Bad input");
            }
            if (inputHandled) {
                break;
            }
        }

        //Close Scanner
        In.close();

        //Out if closed due to errors
        if (!world.isLevelLoaded()) {
            System.out.println("Errored 5 times, quiting program");
            System.exit(400);
        }

*/
    }
}