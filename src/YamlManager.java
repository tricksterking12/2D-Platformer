import org.yaml.snakeyaml.Yaml;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;


public class YamlManager {

    private final Yaml yaml;

    //snake constructor
    public YamlManager() {
        this.yaml = new Yaml();
    }

    public LevelData load(String filePath) throws IOException{
        try (FileReader reader = new FileReader(new File(filePath))) {
            return yaml.loadAs(reader, LevelData.class);
        }
    }

    public void save(World world, String filePath, String name, String author) throws IOException {

        //get current world data
        LevelData dataToSave = new LevelData(name, author, world.getObstacles(), world.getHazards());

        //Write the file
        try (FileWriter writer = new FileWriter(new File(filePath))) {
            yaml.dump(dataToSave, writer);
        }
    }

    //scan and list save directory for world files
    public List<String> listSaveFile(String directoryPath) {

        //create List and File objects
        List<String> fileNames = new ArrayList<>();
        File directory = new File(directoryPath);

        //check if directory exists
        if (directory.exists() && directory.isDirectory()) {

            //list all files
            File[] files=directory.listFiles();

            if (files != null) {
                for (File file : files) {
                    //look for .yaml
                    if (file.isFile() && file.getName().toLowerCase().endsWith(".yaml")) {
                        fileNames.add(file.getName());
                    }
                    //look for .yml
                    if (file.isFile() && file.getName().toLowerCase().endsWith(".yml")) {
                        fileNames.add(file.getName());
                    }
                    //look for .yaml
                    if (file.isFile() && file.getName().toLowerCase().endsWith(".yaml")) {
                        fileNames.add(file.getName());
                    }
                }
            }
        } else {
            System.err.println("Warning: Save Folder not Found");
        }

        return fileNames;

    }
}
