import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Files {
    public static void main(String[] args) {
        // CRUD

        File file = new File("A.txt"); // this will create a new file
        System.out.println(file.getName());
        System.out.println(file.getAbsolutePath());
        System.out.println(file.getPath());

        // this is update
        try {
            FileWriter fw = new FileWriter("A.txt");
            fw.write("sdfsadd");
        } catch (IOException e) {

        }

        try {
            FileReader fr = new FileReader("A.txt");
            int c;
            while ((c = fr.read()) != -1) {
                System.out.println((char) c);
            }
        } catch (FileNotFoundException e) {

            e.printStackTrace();
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader("A.txt"));
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
}