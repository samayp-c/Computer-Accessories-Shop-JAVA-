import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTabbedPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Color;

public class CustomerFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable productTable;
    private DefaultTableModel dtmProduct;
    private JTable table;
    private JTextField textField;
    private JTextField textField_1;
    private List<Product> basket;
    private DefaultTableModel dtmBasket;
    private JTextField Email;
    private JTextField CardNumber;
    private JTextField PinNumber;
    private StockManager stockManager;
    private JTextField EnterBarcodeToSearch;
    private String loggedInUsername;
    private JTextField MouseFilterInput;


    /**
     * Create the frame.
     */
    public CustomerFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 550, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        basket = new ArrayList<>();

        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(10, 11, 516, 341);
        contentPane.add(tabbedPane);

        JPanel panel = 
        		new JPanel();
        tabbedPane.addTab("View products", null, panel, null);
        panel.setLayout(null);

        JScrollPane ViewProductsPanel = new JScrollPane();
        ViewProductsPanel.setBounds(10, 50, 501, 263);
        panel.add(ViewProductsPanel);

        productTable = new JTable();
        ViewProductsPanel.setViewportView(productTable);
        dtmProduct = new DefaultTableModel();
        dtmProduct.setColumnIdentifiers(new Object[]{"Barcode", "Product Category", "Device Type", "Brand", "Colour", "Connectivity", "Quantity in Stock", "Retail Price", "Additional Info"});
        productTable.setModel(dtmProduct);
        
        JLabel BarcodeSearchLabel = new JLabel("Search By Barcode:");
        BarcodeSearchLabel.setBounds(10, 11, 143, 14);
        panel.add(BarcodeSearchLabel);
        
        EnterBarcodeToSearch = new JTextField();
        EnterBarcodeToSearch.setBounds(131, 15, 109, 24);
        panel.add(EnterBarcodeToSearch);
        EnterBarcodeToSearch.setColumns(10);
        
        JButton SearchBarcodeButton = new JButton("Search");
        SearchBarcodeButton.setBounds(6, 26, 89, 23);
        panel.add(SearchBarcodeButton);
        
        MouseFilterInput = new JTextField();
        MouseFilterInput.setBounds(392, 13, 109, 26);
        panel.add(MouseFilterInput);
        MouseFilterInput.setColumns(10);
        
        JLabel MouseFilterLabel = new JLabel("Search By Mouse Button:");
        MouseFilterLabel.setBounds(250, 11, 132, 14);
        panel.add(MouseFilterLabel);
        
        JButton MouseFilterSearchButton = new JButton("Search");
        MouseFilterSearchButton.setBounds(275, 26, 89, 23);
        panel.add(MouseFilterSearchButton);
        
        MouseFilterSearchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                filterMiceByButtons();
            }
        });
        
        SearchBarcodeButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	    try {
        	        // Get the barcode entered by the user and trim it
        	        String barcodeInput = EnterBarcodeToSearch.getText().trim();
        	        System.out.println("Entered barcode: " + barcodeInput);

        	        // Parse the barcode input into an integer
        	        int barcode = Integer.parseInt(barcodeInput);
        	        
        	        // Call the searchByBarcode method
        	        searchByBarcode(barcode);
        	    } catch (NumberFormatException ex) {
        	        JOptionPane.showMessageDialog(null, "Please enter a valid barcode", "Error", JOptionPane.ERROR_MESSAGE);
        	    }
        	}
        });

        insertDataFromFile("Stock.txt");

        JPanel AddToBasketPanel = new JPanel();
        tabbedPane.addTab("Add to Basket", null, AddToBasketPanel, null);
        AddToBasketPanel.setLayout(null);

        JLabel lblNewLabel = new JLabel("Add Item By Barcode");
        lblNewLabel.setBounds(197, 35, 176, 14);
        AddToBasketPanel.add(lblNewLabel);

        textField = new JTextField();
        textField.setBounds(182, 64, 140, 36);
        AddToBasketPanel.add(textField);
        textField.setColumns(10);

        JButton btnNewButton_2 = new JButton("Add to Basket");
        btnNewButton_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addToBasket();
            }
        });
        btnNewButton_2.setBounds(0, 242, 185, 71);
        AddToBasketPanel.add(btnNewButton_2);

        JLabel lblNewLabel_1 = new JLabel("Quantity?");
        lblNewLabel_1.setBounds(229, 111, 113, 14);
        AddToBasketPanel.add(lblNewLabel_1);

        textField_1 = new JTextField();
        textField_1.setColumns(10);
        textField_1.setBounds(182, 136, 140, 36);
        AddToBasketPanel.add(textField_1);
        
        JButton ClearBasket = new JButton("ClearBasket");
        ClearBasket.setBounds(326, 242, 185, 71);
        AddToBasketPanel.add(ClearBasket);
        ClearBasket.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Clear the basket list
                basket.clear();
                // Clear the basket table
                dtmBasket.setRowCount(0);
            }
        });

        JPanel BasketPanel = new JPanel();
        tabbedPane.addTab("Basket", null, BasketPanel, null);
        BasketPanel.setLayout(null);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(0, 0, 511, 313);
        BasketPanel.add(scrollPane);

        table = new JTable();
        scrollPane.setViewportView(table);
        dtmBasket = new DefaultTableModel();
        dtmBasket.setColumnIdentifiers(new Object[]{"Barcode", "Product Category", "Device Type", "Brand", "Colour", "Connectivity", "Quantity in Stock", "Retail Price", "Additional Info"});
        table.setModel(dtmBasket);
        
                
        
		JPanel PaymentPanel = new JPanel();
		tabbedPane.addTab("Payment", null, PaymentPanel, null);

		JButton CreditCardButton = new JButton("Credit Card");
		CreditCardButton.setBounds(377, 2, 134, 60);
		CreditCardButton.addActionListener(new ActionListener() {
    		public void actionPerformed(ActionEvent e) {
    			processCreditCardPayment();
    			insertDataFromFile("Stock.txt");

    		}
		});

        JButton PaypalButton = new JButton("Paypal");
        PaypalButton.setBounds(0, 2, 134, 60);
        PaypalButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		processPayPalPayment();
        		insertDataFromFile("Stock.txt");

        	}
        });
        PaymentPanel.setLayout(null);
        PaymentPanel.add(PaypalButton);
        PaymentPanel.add(CreditCardButton);
        
        Email = new JTextField();
        Email.setBounds(0, 104, 120, 29);
        PaymentPanel.add(Email);
        Email.setColumns(10);
        
        JLabel PaypalHeader = new JLabel("Paypal Email:");
        PaypalHeader.setBounds(0, 73, 107, 20);
        PaymentPanel.add(PaypalHeader);
        
        JLabel CreditCardNum = new JLabel("6-digit Credit Card Number:");
        CreditCardNum.setBounds(334, 73, 167, 20);
        PaymentPanel.add(CreditCardNum);
        
        CardNumber = new JTextField();
        CardNumber.setColumns(10);
        CardNumber.setBounds(377, 104, 134, 29);
        PaymentPanel.add(CardNumber);
        
        JLabel CreditCardPin = new JLabel("3-digit Pin Number:");
        CreditCardPin.setBounds(380, 157, 157, 20);
        PaymentPanel.add(CreditCardPin);
        
        PinNumber = new JTextField();
        PinNumber.setColumns(10);
        PinNumber.setBounds(377, 188, 134, 29);
        PaymentPanel.add(PinNumber);
        
        JLabel lblNewLabel_2 = new JLabel("to your payment choice.");
        lblNewLabel_2.setForeground(new Color(0, 128, 0));
        lblNewLabel_2.setBounds(0, 257, 336, 14);
        PaymentPanel.add(lblNewLabel_2);
        
        JLabel lblNewLabel_3 = new JLabel("After choosing one of the payment types");
        lblNewLabel_3.setForeground(new Color(0, 128, 0));
        lblNewLabel_3.setBounds(0, 217, 296, 14);
        PaymentPanel.add(lblNewLabel_3);
        
        JLabel lblNewLabel_4 = new JLabel("and entering the relevant details, make");
        lblNewLabel_4.setForeground(new Color(0, 128, 0));
        lblNewLabel_4.setBounds(0, 232, 268, 14);
        PaymentPanel.add(lblNewLabel_4);
        
        JLabel lblNewLabel_5 = new JLabel("sure to press the button corresponding");
        lblNewLabel_5.setForeground(new Color(0, 128, 0));
        lblNewLabel_5.setBounds(0, 242, 268, 14);
        PaymentPanel.add(lblNewLabel_5);
        
        JPanel LogoutPanel = new JPanel();
        tabbedPane.addTab("Logout", null, LogoutPanel, null);
        LogoutPanel.setLayout(null);
        
        JButton LogoutButtonCustomer = new JButton("Logout");
        LogoutButtonCustomer.setBounds(186, 100, 136, 63);
        LogoutPanel.add(LogoutButtonCustomer);
        
        LogoutButtonCustomer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                LogoutCustomer();
            }
        });
    }

    
    
    // Logs the customer out the customer frame and takes them back to the Login frame
    private void LogoutCustomer() {
		LoginFrame loginFrame = new LoginFrame();
		loginFrame.setVisible(true);
		dispose();
	}
    
    // Initially clears the table (in case a quantity is changed from buying so new table display is need)
    // Reads the Stock.txt file, going line by line splitting using the "," delimiter, then adds them to 
    // the table dtmProduct, making sure to exclude the originalPrice as requested. Works by copying the 
    // array elements up to original price and after original price, meaning it gets excluded
    public void insertDataFromFile(String filePath) {
        dtmProduct.setRowCount(0);

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] rowData = line.split(",");
                Object[] rowDataWithoutOriginalPrice = new Object[rowData.length - 1];
                System.arraycopy(rowData, 0, rowDataWithoutOriginalPrice, 0, 7); // Copy first 7 elements
                System.arraycopy(rowData, 8, rowDataWithoutOriginalPrice, 7, 2); // Skip 8th element
                dtmProduct.addRow(rowDataWithoutOriginalPrice);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        

        productTable.setAutoCreateRowSorter(true);
        productTable.getRowSorter().toggleSortOrder(7);
    }

    // Takes a barcode input from the user and the quantity they want to add, uses another method
    // to get the product details from the barcode input and changes the quantity accordingly
    // Has validation to check whether quantity wanted to add to basket is sufficient, i.e there is
    // enough in stock. If there is then it is added to basket
    public void addToBasket() {
        try {
            int barcode = Integer.parseInt(textField.getText().trim());
            int quantityToAdd = Integer.parseInt(textField_1.getText().trim());

            Product product = getProductByBarcode(barcode);

            if (product != null) {
                // Update the quantity in the basket based on the current stock quantity
                int newQuantity = getNewQuantity(barcode, getProductRowIndex(barcode));

                // Check if there is enough stock to add to the basket
                if (newQuantity >= quantityToAdd) {
                    // Calculate total quantity of the product already in the basket
                    int totalQuantityInBasket = 0;
                    for (Product p : basket) {
                        if (p.getBarcode() == barcode) {
                            totalQuantityInBasket += p.getQuantityInStock();
                        }
                    }

                    // Calculate the remaining quantity that can be added
                    int remainingQuantity = newQuantity - totalQuantityInBasket;

                    // Check if the quantity to add exceeds the remaining quantity in stock
                    if (quantityToAdd > remainingQuantity) {
                        System.out.println("Quantity to add exceeds remaining quantity in stock!");
                        JOptionPane.showMessageDialog(null, "Quantity exceeds available stock", "Error", JOptionPane.ERROR_MESSAGE);
                        return; // Exit the method if quantity is invalid
                    }

                    // Add the product to the basket
                    boolean found = false;
                    for (Product p : basket) {
                        if (p.getBarcode() == barcode) {
                            p.setQuantityInStock(p.getQuantityInStock() + quantityToAdd);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        String deviceType = dtmProduct.getValueAt(0, 2).toString();
                        String additionalInfo = dtmProduct.getValueAt(0, 8).toString();
                        Product newProduct = new ConcreteProduct(product.getBarcode(), product.getBrand(), product.getColor(), product.getConnectivity(), quantityToAdd, product.getOriginalCost(), product.getRetailPrice(), product.getCategory(), deviceType, additionalInfo);
                        basket.add(newProduct);
                    }
                } else {
                    // Insufficient stock to add to the basket
                    System.out.println("Insufficient stock to add to the basket!");
                    JOptionPane.showMessageDialog(null, "Insufficient stock", "Error", JOptionPane.ERROR_MESSAGE);
                }

                // Update the basket table
                updateBasketTable();
            } else {
                JOptionPane.showMessageDialog(null, "Product not found", "Error", JOptionPane.ERROR_MESSAGE);
                System.out.println("Product not found!");
            }
        } catch (NumberFormatException ex) {
            // Handle case where quantity input is not a number
            JOptionPane.showMessageDialog(null, "Please enter a valid quantity", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Gets the row on which the barcode is stored in the table
    private int getProductRowIndex(int barcode) {
        for (int i = 0; i < dtmProduct.getRowCount(); i++) {
            int currentBarcode = Integer.parseInt(dtmProduct.getValueAt(i, 0).toString().trim());
            if (currentBarcode == barcode) {
                return i;
            }
        }
        return -1; // Return -1 if product not found
    }

    // Searches and retrieves the information of a product from its barcode and creates a new instance of ConcreteProduct
    private Product getProductByBarcode(int barcode) {
        for (int i = 0; i < dtmProduct.getRowCount(); i++) {
            String barcodeStr = dtmProduct.getValueAt(i, 0).toString().trim(); 
            if (barcodeStr.equals("")) {
                continue;
            }
            int barcodeFromTable = Integer.parseInt(barcodeStr); 
            if (barcodeFromTable == barcode) { 
                String brand = dtmProduct.getValueAt(i, 3).toString();
                String color = dtmProduct.getValueAt(i, 4).toString();
                String connectivityStr = dtmProduct.getValueAt(i, 5).toString().toUpperCase().trim(); // Trim and convert to upper case
                ConnectivityType connectivity = null;
                try {
                    connectivity = ConnectivityType.valueOf(connectivityStr);
                } catch (IllegalArgumentException e) {
                    // Handle case where connectivity string doesn't match enum constant exactly
                    if (connectivityStr.equals("WIRED")) {
                        connectivity = ConnectivityType.WIRED;
                    } else if (connectivityStr.equals("WIRELESS")) {
                        connectivity = ConnectivityType.WIRELESS;
                    } else {
                        // Handle other cases or throw an exception
                        System.out.println("Invalid connectivity type: " + connectivityStr);
                    }
                }
                String categoryStr = dtmProduct.getValueAt(i, 1).toString().toUpperCase().trim(); // Trim and convert to upper case
                ProductCategory category = null;
                try {
                    category = ProductCategory.valueOf(categoryStr);
                } catch (IllegalArgumentException e) {
                    // Handle case where category string doesn't match enum constant exactly
                    if (categoryStr.equals("MOUSE")) {
                        category = ProductCategory.MOUSE;
                    } else if (categoryStr.equals("KEYBOARD")) {
                        category = ProductCategory.KEYBOARD;
                    } else {
                        // Handle other cases or throw an exception
                        System.out.println("Invalid product category: " + categoryStr);
                    }
                }
                int quantity = Integer.parseInt(dtmProduct.getValueAt(i, 6).toString().trim());
                double retailPrice = Double.parseDouble(dtmProduct.getValueAt(i, 7).toString());
                // Get device type from the table
                String deviceType = dtmProduct.getValueAt(i, 2).toString();
                // Get additional info from the table
                String additionalInfo = dtmProduct.getValueAt(i, 8).toString();
                return new ConcreteProduct(barcode, brand, color, connectivity, quantity, 0.0, retailPrice, category, deviceType, additionalInfo);
            }
        }
        return null; // Product not found
    }

    // Initially clears the table then iterates through the products in the basket, finds the row of the 
    // product within the table, and retrieves teh corresponding values from the table for the product
    // It then updates the basket table accordingly
    private void updateBasketTable() {
        dtmBasket.setRowCount(0);

        for (Product product : basket) {
            int selectedRow = -1;

            for (int i = 0; i < dtmProduct.getRowCount(); i++) {
                if (Integer.parseInt(dtmProduct.getValueAt(i, 0).toString()) == product.getBarcode()) {
                    selectedRow = i;
                    break;
                }
            }

            if (selectedRow != -1) {
                String deviceType = dtmProduct.getValueAt(selectedRow, 2).toString();
                String additionalInfo = dtmProduct.getValueAt(selectedRow, 8).toString();
                dtmBasket.addRow(new Object[]{product.getBarcode(), product.getCategory(), deviceType, product.getBrand(), product.getColor(), product.getConnectivity(), product.getQuantityInStock(), product.getRetailPrice(), additionalInfo});
            } else {
                // Handle case where product is not found in the product table
                System.out.println("Product not found in the product table.");
            }
        }
    }
   
    // Processes the payment option of paypal, obtains inputs (does error checks) and then creates a reciept
    // based on entered details and displays it. Then updates the stock file accordingly and clears basket
    private void processPayPalPayment() {
        String email = Email.getText().trim();
        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter your PayPal email", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double totalAmount = calculateTotalAmount();
        Address address = getAddress();
        PaymentMethod payPalPayment = new PayPalPayment(totalAmount, address, email); 
        Receipt receipt = payPalPayment.processPayment(totalAmount, address);

        displayReceipt(receipt);

        updateStockFile();
        clearBasket();
        
    }
   
    // Same as above method but for Credit card instead
    private void processCreditCardPayment() {
        String cardNumber = CardNumber.getText().trim();
        String pinNumber = PinNumber.getText().trim();

        if (cardNumber.isEmpty() || pinNumber.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter your credit card information", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double totalAmount = calculateTotalAmount();
        Address address = getAddress();
        PaymentMethod creditCardPayment = new CreditCardPayment(totalAmount, address, cardNumber, pinNumber); // Use ProcessPayment interface
        Receipt receipt = creditCardPayment.processPayment(totalAmount, address);

        displayReceipt(receipt);

        updateStockFile();
        clearBasket();
    }
    
    // Calculates total cost of basket
    private double calculateTotalAmount() {
        double total = 0.0;
        for (Product product : basket) {
            total += product.getRetailPrice() * product.getQuantityInStock();
        }
        return total;
    }
    
    // Updates the stock file accordingly to the new info (in this case will be new quantities)
    private void updateStockFile() {
        String stockFilePath = "Stock.txt";
        StockManager stockManager = new StockManager(stockFilePath);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(stockFilePath))) {
            for (int i = 0; i < dtmProduct.getRowCount(); i++) {
                int barcode = Integer.parseInt(dtmProduct.getValueAt(i, 0).toString().trim());
                int newQuantity = getNewQuantity(barcode, i);
                double originalCost = stockManager.getOriginalCost(barcode);
                double retailPrice = Double.parseDouble(dtmProduct.getValueAt(i, 7).toString().trim());
                String additionalInfo = getAdditionalInfo(i);
                String line = generateStockFileLine(i, barcode, newQuantity, originalCost, retailPrice, additionalInfo);
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Gets the new quantity by subtracting the original quantity with the quantity that was bought (in basket)
    private int getNewQuantity(int barcode, int rowIndex) {
        // Retrieve original quantity from the table model
        int originalQuantity = Integer.parseInt(dtmProduct.getValueAt(rowIndex, 6).toString().trim());
        
        // Get quantity from basket table
        int totalQuantityInBasket = 0;
        for (Product p : basket) {
            if (p.getBarcode() == barcode) {
                totalQuantityInBasket += p.getQuantityInStock();
            }
        }
        
        return originalQuantity - totalQuantityInBasket;
    }
    
    // Retrieves the additional info of every product using the last table column
    private String getAdditionalInfo(int rowIndex) {
        Object additionalInfoObj = dtmProduct.getValueAt(rowIndex, 8);
        // Convert the object to a string and trim any leading or trailing whitespace
        String additionalInfo = additionalInfoObj != null ? additionalInfoObj.toString().trim() : "";
        return additionalInfo;
    }
    
    
    // Adds the new updated values to the stock file, in the original format
    private String generateStockFileLine(int rowIndex, int barcode, int newQuantity, double originalPrice, double retailPrice, String additionalInfo) {
        StringBuilder sb = new StringBuilder();

        sb.append(barcode).append(","); // Barcode
        sb.append(dtmProduct.getValueAt(rowIndex, 1)).append(","); // Product Type
        sb.append(dtmProduct.getValueAt(rowIndex, 2)).append(","); // Category
        sb.append(dtmProduct.getValueAt(rowIndex, 3)).append(","); // Brand
        sb.append(dtmProduct.getValueAt(rowIndex, 4)).append(","); // Color
        sb.append(dtmProduct.getValueAt(rowIndex, 5)).append(","); // Connectivity
        sb.append(newQuantity).append(","); // New Quantity
        sb.append(originalPrice).append(","); // Original Price
        sb.append(retailPrice).append(","); // Retail Price
        sb.append(additionalInfo); // Additional Info

        return sb.toString();
    }
    
    
    // When a customer logs in, it takes the username, then searches through the user accounts text file
    // to obtain the appropriate address to be used in the receipt of payments
    private Address getAddress() {
    	String username = Username.getLoggedInUsername();        
    	String userAccountFilePath = "UserAccounts.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(userAccountFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[1].trim().equals(username)) {
                    String houseNumber = parts[3].trim();
                    String postcode = parts[4].trim();
                    String city = parts[5].trim();
                    return new Address(houseNumber, postcode, city);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Default address if user not found or file reading fails
        return new Address("", "", "");
    }
    
    
    private void clearBasket() {
        basket.clear(); // Clear the basket list
        dtmBasket.setRowCount(0); // Clear the basket table model
    }
    
    private void displayReceipt(Receipt receipt) {
        // Display receipt in ReceiptPanel
        JOptionPane.showMessageDialog(null, receipt.getPaymentDetails(), "Receipt", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Used for filter search by barcode, user enters a barcode then the product matching that will be displayed
    // in an option message pane
    private void searchByBarcode(int barcode) {
        boolean found = false;

        // Iterate through the product table to find the matching barcode
        for (int i = 0; i < dtmProduct.getRowCount(); i++) {
            int tableBarcode = -1;
            try {
                tableBarcode = Integer.parseInt(dtmProduct.getValueAt(i, 0).toString().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Error parsing table barcode at row " + i + ": " + ex.getMessage());
            }
            if (tableBarcode == barcode) {
                String brand = dtmProduct.getValueAt(i, 3).toString();
                String color = dtmProduct.getValueAt(i, 4).toString();
                String connectivity = dtmProduct.getValueAt(i, 5).toString();
                int quantity = -1;
                try {
                    quantity = Integer.parseInt(dtmProduct.getValueAt(i, 6).toString().trim());
                } catch (NumberFormatException ex) {
                    System.out.println("Error parsing table quantity at row " + i + ": " + ex.getMessage());
                }
                double retailPrice = -1.0;
                try {
                    retailPrice = Double.parseDouble(dtmProduct.getValueAt(i, 7).toString());
                } catch (NumberFormatException ex) {
                    System.out.println("Error parsing table retail price at row " + i + ": " + ex.getMessage());
                }
                String category = dtmProduct.getValueAt(i, 1).toString();
                String deviceType = dtmProduct.getValueAt(i, 2).toString();
                String additionalInfo = dtmProduct.getValueAt(i, 8).toString();

                JOptionPane.showMessageDialog(null, "Barcode: " + barcode +
                        "\nBrand: " + brand +
                        "\nColor: " + color +
                        "\nConnectivity: " + connectivity +
                        "\nQuantity: " + quantity +
                        "\nRetail Price: " + retailPrice +
                        "\nProduct Category: " + category +
                        "\nDevice Type: " + deviceType +
                        "\nAdditional Info: " + additionalInfo,
                        "Product Details", JOptionPane.INFORMATION_MESSAGE);

                found = true;
                break;
            }
        }

        // If the barcode is not found, display an error message
        if (!found) {
            JOptionPane.showMessageDialog(null, "Product with barcode " + barcode + " not found", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Same as above but for the other filter, using number of buttons as the input
    private void filterMiceByButtons() {
        String inputText = MouseFilterInput.getText().trim();
        
        if (inputText.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter the button quantity to search.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int buttonQuantity;
        try {
            buttonQuantity = Integer.parseInt(inputText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean found = false;

        // Iterate through the product table to find products with the specified button quantity
        for (int i = 0; i < dtmProduct.getRowCount(); i++) {
            int buttons;
            try {
                buttons = Integer.parseInt(dtmProduct.getValueAt(i, 8).toString().trim());
            } catch (NumberFormatException ex) {
                continue;
            }
            
            if (buttons == buttonQuantity) {
                // Display the product details if found
                int barcode = Integer.parseInt(dtmProduct.getValueAt(i, 0).toString().trim());
                String brand = dtmProduct.getValueAt(i, 3).toString();
                String color = dtmProduct.getValueAt(i, 4).toString();
                String connectivity = dtmProduct.getValueAt(i, 5).toString();
                int quantity = Integer.parseInt(dtmProduct.getValueAt(i, 6).toString().trim());
                double retailPrice = Double.parseDouble(dtmProduct.getValueAt(i, 7).toString());
                String deviceType = dtmProduct.getValueAt(i, 2).toString();
                String additionalInfo = dtmProduct.getValueAt(i, 8).toString();

                JOptionPane.showMessageDialog(null, "Barcode: " + barcode +
                        "\nBrand: " + brand +
                        "\nColor: " + color +
                        "\nConnectivity: " + connectivity +
                        "\nQuantity: " + quantity +
                        "\nRetail Price: " + retailPrice +
                        "\nDevice Type: " + deviceType +
                        "\nAdditional Info: " + additionalInfo,
                        "Product Details", JOptionPane.INFORMATION_MESSAGE);

                found = true;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(null, "No products found with the specified button quantity.", "Information", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}



