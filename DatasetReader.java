
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DatasetReader {

    public static List<Book> readDataset(String filePath) {
        List<Book> dataset = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
                if (values.length >= 7) {
                    try {
                        String title = values[0].trim().replaceAll("^\"|\"$", "");
                        String author = values[1].trim().replaceAll("^\"|\"$", "");
                        double userRating = Double.parseDouble(values[2].trim());
                        int reviews = Integer.parseInt(values[3].trim());
                        int price = Integer.parseInt(values[4].trim());
                        int year = Integer.parseInt(values[5].trim());
                        String genre = values[6].trim().replaceAll("^\"|\"$", "");
                        dataset.add(new Book(title, author, userRating, reviews, price, year, genre));
                    } catch (NumberFormatException e) {
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return dataset;
    }
}
