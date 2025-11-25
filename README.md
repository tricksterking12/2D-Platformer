# Java 2D Platformer
<img width="802" height="505" alt="image" src="https://github.com/user-attachments/assets/d40b5859-77eb-4606-a344-8d045eed7cc3" />s

A simple yet robust 2D platformer game engine built in Java using the StdDraw library. This project features a physics engine, a dynamic menu system, and support for custom levels created with YAML.

## Features

*   **Physics Engine:** A custom-built physics engine (`Physics.java`) that handles gravity, acceleration, friction, and jumping.
*   **Collision Detection:** A stable, axis-separated collision model that accurately manages interactions between the player and the environment.
*   **Dynamic Menus:** A graphical menu system (`Menu.java`) that automatically detects and lists available world files from the `worldsave/` directory.
*   **Custom Levels:** Easily create and share your own levels using the simple and human-readable YAML format.
*   **Damage and Hazards:** The game supports different types of objects, including platforms and hazards that can harm the player.

## Getting Started

### Prerequisites

*   Java Development Kit (JDK) 8 or later.
*   The `snakeyaml-2.5.jar` library. This file is included in the project root.

### Installation & Running

1.  **Clone the repository:**
    ```bash
    git clone <your-repository-url>
    ```

2.  **Navigate to the project directory:**
    ```bash
    cd Platformer
    ```

3.  **Compile the code:**
    You will need to include the `snakeyaml-2.5.jar` in your classpath during compilation.

    ```bash
    javac -cp ".;snakeyaml-2.5.jar" src/*.java -d out/production/Platformer
    ```
    *(Note: On macOS/Linux, the classpath separator is `:` instead of `;`)*

4.  **Run the game:**
    ```bash
    java -cp ".;snakeyaml-2.5.jar;out/production/Platformer" Start
    ```

## Controls

*   **A:** Move Left
*   **D:** Move Right
*   **W or Spacebar:** Jump

## Level Creation

You can create your own levels by adding a `.yml` or `.yaml` file to the `worldsave/` directory. The game will automatically detect it.

Here is an example of the YAML structure:

```yaml
metadata:
  name: My Awesome Level
  author: Your Name
  startX: 0
  startY: 10
  description: "A challenging level with spikes!"
obstacles:
  - type: PLATFORM
    x: -50
    y: 0
    w: 100
    h: 5
hazards:
  - type: SPIKE
    x: 10
    y: 5
    w: 5
    h: 5
    damage: 10
```

## Dependencies

*   **StdDraw:** A simple drawing library for Java. Included as `StdDraw.java`.
*   **SnakeYAML:** A Java library for parsing YAML. The required `.jar` file is included in the project.

## License

This project is licensed under the MIT License. See the `LICENSE` file for details.
