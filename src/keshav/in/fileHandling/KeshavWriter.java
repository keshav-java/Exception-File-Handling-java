package keshav.in.fileHandling;

import javax.imageio.IIOException;
import java.io.FileWriter;
import java.io.IOException;

public class KeshavWriter {
    public static void main(String[] args) {
        String fileName ="java.txt";
        try(   FileWriter writer = new FileWriter(fileName);) {

            writer.write("this is best java course");
            for (int i=0; i<10;i++){
                writer.write("*");
            }
            writer.flush();
            System.out.println("witten  success");
        }catch ( IOException e){
            System.out.printf("exception occur %s",e.getMessage());
        }
    }
}
