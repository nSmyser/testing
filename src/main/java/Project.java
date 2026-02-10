import java.io.IOException;

public class Project {
    static void main(String[] args) {
        String inFile = "";
        String outFile = "";

        System.out.println("Calling the program...");
        if (args.length > 0){
             System.out.println("Success: Paramter(s) passed");
             inFile = args[0];
             if (args.length > 1){
                 outFile = args[1];
             } else{
                 outFile = args[0];
             }
            System.out.printf("Infile: %s, Outfile: %s%n", inFile, outFile);
        } else{
            System.out.printf("Failure: You must pass a parameter");
            System.exit(status 1);
        }

        //Parameters validated...
        Path sourcePath = Paths.get(first "input/" + inFile);
        Path destinationPath = Paths.get(first "output/" + outFile);

        try{
            Files.copy(sourcePath, destinationPath);
        } catch (IOException e){
            throw new RuntimeException(e);
        }

        System.out.println("Project completed successfully");
        System.exit(status 0);
    }
}
