import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Menu {

    //List of buttons
    private final List<Button> mainScreenButtons;
    private final List<Button> settingsScreenButtons;
    private final List<Button> worldSelectionButtons;

    private String resultPath = null; //path for entered world path
    private final StringBuilder textInput = new StringBuilder();  //Var for text input
    private boolean mousePressLastFrame =false;

    //Game states
    private enum MenuState {
        MAIN,
        GETTING_CUSTOM_PATH,
        WORLD_SELECTION,
        SETTINGS,
        GENERATING_WORLD
    }

    //Start the menu in MAIN
    private MenuState currentMenuState = MenuState.MAIN;

    //Constructor
    public Menu () {

        //construct a list to store buttons
        mainScreenButtons = new ArrayList<>();
        settingsScreenButtons = new ArrayList<>();

        //Define buttons
        Button loadButton = new Button("Load World", -40, 2.5, 80, 15);
        Button newButton = new Button("New World", -40, -17.5, 80, 15);

        //add buttons to specific screen
        mainScreenButtons.add(loadButton);
        mainScreenButtons.add(newButton);

        //Dynamic buttons for found worlds
        this.worldSelectionButtons =new ArrayList<>();
        File worldDir = new File("worldsave");

        //search for yml and YAML files
        File[] worldFiles = worldDir.listFiles((dir, name) ->
                name.toLowerCase().endsWith(".yml") ||
                name.toLowerCase().endsWith(".yaml"));

        //dynamic button formating
        double buttonY = 35;
        double buttonSpacing = 12;

        if (worldFiles != null) {
            for (int i = 0; i < worldFiles.length; i++) {

                //get string for each world
                String fileName = worldFiles[i].getName();

                //create a button for each
                Button worldSelectionBtn = new Button(fileName, -60, buttonY - (i * buttonSpacing), 120, 10);
                this.worldSelectionButtons.add(worldSelectionBtn);

            }
        }

        Button customPathBtn = new Button("Enter Custom Path: ", -60, buttonY - (worldSelectionButtons.size() * buttonSpacing), 120, 10);
        this.worldSelectionButtons.add(customPathBtn);
    }

    public void updateMenu(){

        //prevents double input
        boolean isMouseClicked = StdDraw.isMousePressed() && !this.mousePressLastFrame;

        //Identify menu state
        switch (currentMenuState) {
            case MAIN:
                updateMain(isMouseClicked);
                break;
            case WORLD_SELECTION:
                updateWorldSelection(isMouseClicked);
                break;
            case GETTING_CUSTOM_PATH:
                updateGettingPath();
                break;
            case GENERATING_WORLD:
                updateGenerating_World();
                break;
            case SETTINGS:
                updateSettings(isMouseClicked);
                break;
        }

        this.mousePressLastFrame = StdDraw.isMousePressed();
    }

    //calls dedicated submethod for drawling specific page
    public void draw() {

        //Identify menu state
        switch (currentMenuState) {
            case MAIN:
                drawMainPage();
                break;
            case WORLD_SELECTION:
                drawWorldSelection();
                break;
            case GETTING_CUSTOM_PATH:
                drawGetting_PathPage();
                break;
            case GENERATING_WORLD:
                drawGenerating_WorldPage();
                break;
            case SETTINGS:
                drawSettingsPage();
                break;
        }

    }

    public boolean isFinished() {
        return resultPath != null;
    }

    public String getResult() {
        return resultPath;
    }


    //Helper Methods for each menu screen

    //MAIN
    private void updateMain(boolean isMouseClicked) {
        //check if mouse is clicked if it was in a button
        if (isMouseClicked) {
            for (Button button : mainScreenButtons) {
                if (button.contains(StdDraw.mouseX(), StdDraw.mouseY())) {

                    //identify button pressed based on text within button
                    switch (button.getText()) {
                        case "Load World":
                            this.currentMenuState = MenuState.WORLD_SELECTION;
                            break;
                        case "New World":
                            System.out.println("New World Button Was Pressed, WIP");
                            break;

                    }

                }
            }
        }
    }
    private void drawMainPage() {

        //iterate through buttons
        for (Button button : mainScreenButtons) {
            button.draw();
        }
    }

    //World Selection
    private void updateWorldSelection(boolean isMouseClicked) {

        //Check mouse
        if (isMouseClicked) {
            for (Button button : worldSelectionButtons) {
                if (button.contains(StdDraw.mouseX(), StdDraw.mouseY())) {

                    //identify button pressed based on text within button
                    switch (button.getText()) {
                        case "Enter Custom Path: ":
                            this.currentMenuState = MenuState.GETTING_CUSTOM_PATH;

                            //clear input screen
                            this.textInput.setLength(0);

                            break;
                        default:
                            this.resultPath = "worldsave/" + button.getText();
                            break;
                    }
                    //exit loop once input was found
                    break;
                }
            }
        }
    }
    private void drawWorldSelection() {

        StdDraw.setPenColor(Color.WHITE);

        //Print Screen Title
        StdDraw.text(0, 45, "Select a World");

        //Dynamic Buttons Drawling
        for (Button button : worldSelectionButtons) {
            button.draw();
        }

    }

    //Getting Path
    private void updateGettingPath() {

        //collect keystrokes
        if (StdDraw.hasNextKeyTyped()) {
            char key = StdDraw.nextKeyTyped();
            if (key == '\n' || key == '\r') {

                //exit case for when enter is pressed
                this.resultPath = textInput.toString();

            } else if (key == '\b' && !textInput.isEmpty()) {

                //backspace condition
                textInput.deleteCharAt(textInput.length() -1);

            } else {
                textInput.append(key);
            }
        }
    }
    private void drawGetting_PathPage() {

        StdDraw.text(0, 10, "Enter World File Path: ");
        StdDraw.rectangle(0, -5, 80, 10);
        StdDraw.text(0, -5, textInput.toString());
    }

    //SETTINGS
    private void updateSettings(boolean isMouseClicked) {}
    private void drawSettingsPage() {}

    //World Gen
    private void updateGenerating_World() {}
    private void drawGenerating_WorldPage() {}
}
