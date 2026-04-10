import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class FileComponent {
    public String[] words ={ "Phome","Name","Keyboard","Tail","Headphone"};


    public void  CreateFile(){
        try{

            File file = new File("Answers.txt");
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            }

        }catch (Exception e){
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }


    public String ReadFile(){
        String test  = "";
        try{
            File file = new File("Answers.txt");
            try (Scanner input = new Scanner(file)) {
                while(input.hasNextLine()){
                    String lineInFile = input.nextLine();
                    test =  lineInFile;
                }
            }
        }
        catch (IOException e){
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        return test;
    }


    public void WriteFile(){
        try {
            FileWriter file = new FileWriter("Answers.txt");
            file.write(words[(int) (Math.random() * words.length-1)]);
            file.close();
        }
        catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}