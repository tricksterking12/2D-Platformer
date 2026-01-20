public class Start {

    //Window info
    public static int xMax;
    public static int yMax;
    public static int xScale;
    public static int yScale;

    public enum GameState{
        MENU,
        IN_GAME,
        DEAD
    }

    public static void main(String[] args) {

        //TODO:
        //      World Gen
        //      Follow the player or make complicated single screen world


        //screen settings
        xMax = (int) (1600 * 0.5);
        yMax = (int)  (900 * 0.5);
        xScale = 100;
        yScale = 50;

        //make screen
        StdDraw.setCanvasSize(xMax, yMax);
        StdDraw.setXscale(-xScale, xScale);
        StdDraw.setYscale(-yScale, yScale);
        StdDraw.enableDoubleBuffering();

        //Create gameState object and start in menu
        GameState currentState = GameState.MENU;

        //create world
        World world = new World(Config.FPS);

        //Create Menu
        Menu menu = new Menu();

        //Create audio
        Audio audio = new Audio();

        //load in all audio
        audio.load("game_theme", "/data/audio/game.wav");
        audio.load("menu_theme", "/data/audio/menu.wav");
        audio.load("death_theme", "/data/audio/death.wav");


        //Game loop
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
                    currentState = GameState.IN_GAME;
                }
            }

            //draw world
            else if (currentState == GameState.IN_GAME) {
                world.update();
                world.draw();
            }

            //death screen
            else if (currentState == GameState.DEAD) {

                menu.updateMenu(Menu.MenuState.DEATH_SCREEN);
                menu.draw();

            }

            audio.updateState(currentState, menu.getCurrentMenuState());

            //Show Frame
            StdDraw.show();

            //Delay
            StdDraw.pause(1000 / Config.FPS);

            //check if game over
            if (!world.isRunning()) {
                currentState = GameState.DEAD;
            }
        }
    }


}