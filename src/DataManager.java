import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class DataManager {

    public static void saveProducts(ArrayList<Product> products) {

        try {
            FileOutputStream file = new FileOutputStream("tavero.dat");

            ObjectOutputStream output = new ObjectOutputStream(file);

            output.writeObject(products);

            output.close();

            System.out.println("TAVERO data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    @SuppressWarnings("unchecked")
    public static ArrayList<Product> loadProducts() {

        try {
            FileInputStream file = new FileInputStream("tavero.dat");

            ObjectInputStream input = new ObjectInputStream(file);

            ArrayList<Product> products =
                    (ArrayList<Product>) input.readObject();

            input.close();

            System.out.println("TAVERO data loaded successfully!");

            return products;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("No saved data found. Starting with default products.");

            return new ArrayList<>();
        }
    }
}
