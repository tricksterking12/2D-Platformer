import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Menu {

    //List of buttons
    private final List<Button> mainScreenBtn;
    private final List<Button> settingsScreenBtn;
    private final List<Button> worldSelectionBtn;
    private final List<Button> deathScreenBtn;

    private String resultPath = null; //path for entered world path
    private final StringBuilder textInput = new StringBuilder();  //Var for text input
    private boolean mousePressLastFrame = false;

    //Game states
    public enum MenuState {
        MAIN,
        GETTING_CUSTOM_PATH,
        WORLD_SELECTION,
        SETTINGS,
        GENERATING_WORLD,
        DEATH_SCREEN
    }

    //Start the menu in MAIN
    private MenuState currentMenuState = MenuState.MAIN;

    //Constructor
    public Menu() {

        //construct a list to store buttons
        mainScreenBtn = new ArrayList<>();
        settingsScreenBtn = new ArrayList<>();
        deathScreenBtn = new ArrayList<>();

        //button formating
        double mainBtnStartPosY = 15;
        double mainBtnStartPosX = -40;
        double mainBtnWidth = 80;
        double mainBtnHeight = 15;
        double mainBtnSpacing = 2.5 + mainBtnHeight;

        //Define buttons

        //main
        Button mainLoadBtn = new Button("Load World", Button.type.Push, mainBtnStartPosX, mainBtnStartPosY, mainBtnWidth, mainBtnHeight);
        Button mainNewBtn = new Button("New World", Button.type.Push, mainBtnStartPosX, mainBtnStartPosY - (1 * mainBtnSpacing), mainBtnWidth, mainBtnHeight);
        Button mainSettingsBtn = new Button("Settings", Button.type.Push, mainBtnStartPosX, mainBtnStartPosY - (2 * mainBtnSpacing), mainBtnWidth, mainBtnHeight);
        Button mainExitBtn = new Button("Exit", Button.type.Push, mainBtnStartPosX, mainBtnStartPosY - (3 * mainBtnSpacing), mainBtnWidth, mainBtnHeight);

        //settings
        Button settingsBtn1 = new Button("Button 1", Button.type.Push, -40, 20, 35, 15);
        Button settingsBtn2 = new Button("Button 2", Button.type.Push, 5, 20, 35, 15);
        Button settingsBtn3 = new Button("Button 3", Button.type.Push, -40, 0, 35, 15);
        Button settingsBtn4 = new Button("Button 4", Button.type.Push, 5, 0, 35, 15);
        Button settingsBackBtn = new Button("Back", Button.type.Push, -40, -40, 80, 15);

        //death screen
        Button deathScrExitBtn = new Button("Exit", Button.type.Push, -40, -40, 80, 15);


        //add buttons to specific screen

        //main
        mainScreenBtn.add(mainLoadBtn);
        mainScreenBtn.add(mainNewBtn);
        mainScreenBtn.add(mainSettingsBtn);
        mainScreenBtn.add(mainExitBtn);

        //settings
        settingsScreenBtn.add(settingsBtn1);
        settingsScreenBtn.add(settingsBtn2);
        settingsScreenBtn.add(settingsBtn3);
        settingsScreenBtn.add(settingsBtn4);
        settingsScreenBtn.add(settingsBackBtn);

        //death screen
        deathScreenBtn.add(deathScrExitBtn);


        //Load World Menu Settings
        //Dynamic buttons for found worlds
        this.worldSelectionBtn = new ArrayList<>();
        
        //Use YamlManager to find worlds
        YamlManager yamlManager = new YamlManager();
        List<String> worldFiles = yamlManager.listSaveFile("worldsave");

        //dynamic button formating
        double buttonY = 35;
        double buttonSpacing = 12;

        if (worldFiles != null) {
            for (int i = 0; i < worldFiles.size(); i++) {

                //get string for each world
                String fileName = worldFiles.get(i);

                //create a button for each
                Button worldSelectionBtn = new Button(fileName, Button.type.Push, -60, buttonY - (i * buttonSpacing), 120, 10);
                this.worldSelectionBtn.add(worldSelectionBtn);


            }
        }

        //Add constant buttons to Load screen (with formatting)
        Button customPathBtn = new Button("Enter Custom Path: ", Button.type.Push, -60, buttonY - (worldSelectionBtn.size() * buttonSpacing), 120, 10);
        Button backBtn = new Button("Back", Button.type.Push, -60, buttonY - (worldSelectionBtn.size() * buttonSpacing + (buttonSpacing + worldSelectionBtn.size())), 120, 10);
        this.worldSelectionBtn.add(customPathBtn);
        this.worldSelectionBtn.add(backBtn);
    }

    //default menu update
    public void updateMenu() {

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
            case DEATH_SCREEN:
                updateDeathScreen(isMouseClicked);
                break;
        }

        this.mousePressLastFrame = StdDraw.isMousePressed();
    }

    //forced state change update
    public void updateMenu(MenuState inputState) {
        currentMenuState = inputState;
        updateMenu();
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
            case DEATH_SCREEN:
                drawDeathScreen();
                break;
        }

    }

    public boolean isFinished() {
        return resultPath != null;
    }

    public String getResult() {
        return resultPath;
    }

    private Button checkBtn(boolean isMouseClicked) {

        if (isMouseClicked) {
            List<Button> buttonList = null;

            //decide what list of buttons based on screen
            switch (currentMenuState) {
                case MAIN -> buttonList = mainScreenBtn;
                case SETTINGS -> buttonList = settingsScreenBtn;
                case WORLD_SELECTION -> buttonList = worldSelectionBtn;
                case DEATH_SCREEN -> buttonList = deathScreenBtn;
                case GENERATING_WORLD -> buttonList = null;
                case GETTING_CUSTOM_PATH -> buttonList = null;
                case null, default -> System.out.println("this button does not exist at " + currentMenuState);
            }

            if (buttonList != null) {

                //iterate through list to check position
                for (Button button : buttonList) {

                    if (button.contains(StdDraw.mouseX(), StdDraw.mouseY())) {
                        return button;
                    }
                }
            }
        }
        return null;
    }

    public MenuState getCurrentMenuState() {
        return currentMenuState;
    }


    //Helper Methods for each menu screen

    //MAIN
    private void updateMain(boolean isMouseClicked) {
        //check if mouse is clicked if it was in a button
        Button btn = checkBtn(isMouseClicked);

        if (btn == null) {
            return;
        }

        //identify button pressed based on text within button
        switch (btn.getText()) {
            case "Load World":
                this.currentMenuState = MenuState.WORLD_SELECTION;
                break;
            case "New World":
                System.out.println("New World Button Was Pressed, WIP");
                break;
            case "Settings":
                this.currentMenuState = MenuState.SETTINGS;
                break;
            case "Exit":
                System.exit(0);
                break;

        }

    }
    private void drawMainPage() {

        //iterate through buttons
        for (Button button : mainScreenBtn) {
            button.draw();
        }
    }

    //World Selection
    private void updateWorldSelection(boolean isMouseClicked) {

        Button btn = checkBtn(isMouseClicked);

        if (btn == null) {
            return;
        }

        //identify button pressed based on text within button
        switch (btn.getText()) {
            case "Enter Custom Path: ":
                this.currentMenuState = MenuState.GETTING_CUSTOM_PATH;
                //clear input screen
                this.textInput.setLength(0);
                break;
            case "Back":
                this.currentMenuState = MenuState.MAIN;
                break;
            default:
                this.resultPath = "worldsave/" + btn.getText();
                break;
        }

    }
    private void drawWorldSelection() {

        StdDraw.setPenColor(Color.WHITE);

        //Print Screen Title
        StdDraw.text(0, 45, "Select a World");

        //Dynamic Buttons Drawling
        for (Button button : worldSelectionBtn) {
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
                textInput.deleteCharAt(textInput.length() - 1);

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
    private void updateSettings(boolean isMouseClicked) {

        Button btn = checkBtn(isMouseClicked);

        if (btn == null) {
            return;
        }

        //identify button pressed based on text within button
        switch (btn.getText()) {
            case "Button 1":
                //does something
                break;
            case "Button 2":
                //does something
                break;
            case "Button 3":
                //does something
                break;
            case "Button 4":
                //does something
                break;
            case "Back":
                this.currentMenuState = MenuState.MAIN;
                break;
        }

    }
    private void drawSettingsPage() {

        StdDraw.setPenColor(Color.WHITE);

        //Print Screen Title
        StdDraw.text(0, 45, "Settings");

        //Button Drawling
        for (Button button : settingsScreenBtn) {
            button.draw();
        }

    }

    //World Gen
    private void updateGenerating_World() {
    }
    private void drawGenerating_WorldPage() {
    }

    //Death Screen
    private void updateDeathScreen(boolean isMouseClicked) {

        Button btn = checkBtn(isMouseClicked);

        if (btn == null) {
            return;
        }

        switch (btn.getText()) {
            case "":
                break;
            case "Exit":
                System.exit(0);
                break;
        }

    }
    private void drawDeathScreen() {

        //red background
        StdDraw.setPenColor(Color.RED);
        StdDraw.filledRectangle(0, 0, 100, 50);


        StdDraw.setPenColor(Color.WHITE);

        //Print Screen Title
        StdDraw.text(0, 45, "You Died");

        //Button Drawling
        for (Button button : deathScreenBtn) {
            button.draw();
        }

        StdDraw.picture(0, 10, "data/deadPlayer.png", 50, 50, 0);


    }
}

