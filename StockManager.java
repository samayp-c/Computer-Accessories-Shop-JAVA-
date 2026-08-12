import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class StockManager {
        private Map<Integer, Double> originalCosts;

        public StockManager(String filePath) {
            originalCosts = new HashMap<>();
            loadOriginalCosts(filePath);
        }

        private void loadOriginalCosts(String filePath) {
            try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] rowData = line.split(",");
                    if (rowData.length >= 8) { // Ensure the line has enough columns
                        int barcode = Integer.parseInt(rowData[0].trim());
                        double originalCost = Double.parseDouble(rowData[7].trim());
                        originalCosts.put(barcode, originalCost);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public double getOriginalCost(int barcode) {
            return originalCosts.getOrDefault(barcode, 0.0);
        }
    }