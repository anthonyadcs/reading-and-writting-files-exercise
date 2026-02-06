import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        List<String> products = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\antho\\Desktop\\file-reading-exercise\\src\\source_file.csv"))) {
            String line = br.readLine();

            while(line != null){
                String[] arr = line.split(",");

                String item = arr[0] + "," + String.format("%.2f", Double.parseDouble(arr[1]) * Integer.parseInt(arr[2]));
                products.add(item);

                line = br.readLine();
            }

            System.out.println(products);
        } catch (IOException e){
            System.out.println("Reading file error: " + e.getMessage());
        }

        try(BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\antho\\Desktop\\file-reading-exercise\\out\\summary.csv"))){
            for(String product : products){
                bw.write(product);
                bw.newLine();
            }
        } catch (IOException e){
            System.out.println("Writing file error: " + e.getMessage());
        }
    }
}