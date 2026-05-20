package keshav.in.RobustReader;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReadandWrite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the name of file you want to read");
        String fileName = sc.next();
        try(FileReader reader = new FileReader(fileName)){
            int read;
            while ( (read = reader.read())!=-1){
                System.out.print ((char)read) ;
            }

        }catch (IOException ex){
            System.out.printf(" file no t found %s ", ex.getMessage());
        }
    }
}
