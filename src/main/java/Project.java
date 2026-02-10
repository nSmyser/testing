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
        } else{
            System.out.printf("Infile: %s, Outfile: %s%n", inFile, outFile);
            //System.exit(status: 1);
        }

    }
}
