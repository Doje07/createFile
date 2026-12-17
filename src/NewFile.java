import java.io.File;
import java.io.IOException;

public class NewFile {
    public static void create(String fileType, String fileName) {

        try {
            File file = new File(pointSplit(fileName) + "." + pointSplit(fileType)); // Create File object
            if (file.createNewFile()) {
                IO.print("File created: " + file.getName());
            } else {
                IO.print("File already exists.");
            }
        } catch (IOException e) {
            IO.print("An error occurred.");
            e.printStackTrace();
        }
    }

    private static String pointSplit(String toSplit){ //to make sure no unallowed filetypes can be created
        String[] listPoints = toSplit.split("\\.");
            if(listPoints[0].equals("")) {
                return listPoints[1];
            } else {
                return listPoints[0];
            }
    }
}

