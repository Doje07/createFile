
public class Main {
    public static void main(String[] args) {
        IO.print("Please enter Filename");
        String fileName = IO.stringInput();
        IO.print("Please enter Filetype");
        String fileType = IO.stringInput();
        NewFile.create(fileType, fileName);
    }
}