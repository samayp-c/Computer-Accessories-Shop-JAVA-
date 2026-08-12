import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class AdminFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private DefaultTableModel dtmProductAdmin;
	private JTable table;
	private JTextField ProdcutAdd1;
	private JTextField ProductAdd2;
	private JTextField ProductAdd3;
	private JTextField ProductAdd4;
	private JTextField ProductAdd6;
	private JTextField ProductAdd7;
	private JTextField ProductAdd8;
	private JTextField ProductAdd9;
	private JTextField ProductAdd5;
	private JTextField ProductAdd10;
	private JLabel ProductInput3;
	private JLabel ProductInput4;
	private JLabel ProductInput5;
	private JLabel ProductInput6;
	private JLabel ProductInput7;
	private JLabel ProductInput8;
	private JLabel ProductInput9;
	private JLabel lblNewLabel;
	private JButton AddProductButton;
	

	/**
	 * Create the frame.
	 */
	public AdminFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(10, 11, 416, 241);
		contentPane.add(tabbedPane);
		
		JPanel panel = new JPanel();
		tabbedPane.addTab("View Products", null, panel, null);
		panel.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 0, 533, 300);
		panel.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		dtmProductAdmin = new DefaultTableModel();
		dtmProductAdmin.setColumnIdentifiers(new Object[] {"Barcode", "Product Category", "Device Type", "Brand", "Colour", "Connectivity", "Quantity in Stock","Original Price", "Retail Price", "Additional Info"});
		table.setModel(dtmProductAdmin);
		table.setBounds(10, 50, 501, 263);
		
		insertDataFromFileAdmin("Stock.txt");
		
		JPanel panel_1 = new JPanel();
		tabbedPane.addTab("Add Product", null, panel_1, null);
		panel_1.setLayout(null);
		
		ProdcutAdd1 = new JTextField();
		ProdcutAdd1.setBounds(95, 11, 96, 20);
		panel_1.add(ProdcutAdd1);
		ProdcutAdd1.setColumns(10);
		
		ProductAdd2 = new JTextField();
		ProductAdd2.setBounds(95, 42, 96, 20);
		panel_1.add(ProductAdd2);
		ProductAdd2.setColumns(10);
		
		ProductAdd3 = new JTextField();
		ProductAdd3.setBounds(95, 73, 96, 20);
		panel_1.add(ProductAdd3);
		ProductAdd3.setColumns(10);
		
		ProductAdd4 = new JTextField();
		ProductAdd4.setBounds(95, 104, 96, 20);
		panel_1.add(ProductAdd4);
		ProductAdd4.setColumns(10);
		
		ProductAdd6 = new JTextField();
		ProductAdd6.setBounds(315, 11, 96, 20);
		panel_1.add(ProductAdd6);
		ProductAdd6.setColumns(10);
		
		ProductAdd7 = new JTextField();
		ProductAdd7.setBounds(315, 42, 96, 20);
		panel_1.add(ProductAdd7);
		ProductAdd7.setColumns(10);
		
		ProductAdd8 = new JTextField();
		ProductAdd8.setBounds(315, 73, 96, 20);
		panel_1.add(ProductAdd8);
		ProductAdd8.setColumns(10);
		
		ProductAdd9 = new JTextField();
		ProductAdd9.setBounds(315, 104, 96, 20);
		panel_1.add(ProductAdd9);
		ProductAdd9.setColumns(10);
		
		ProductAdd5 = new JTextField();
		ProductAdd5.setBounds(95, 135, 96, 20);
		panel_1.add(ProductAdd5);
		ProductAdd5.setColumns(10);
		
		ProductAdd10 = new JTextField();
		ProductAdd10.setBounds(315, 135, 96, 20);
		panel_1.add(ProductAdd10);
		ProductAdd10.setColumns(10);
		
		JLabel ProductInput1 = new JLabel("Barcode:");
		ProductInput1.setBounds(4, 14, 47, 14);
		panel_1.add(ProductInput1);
		
		JLabel ProductInput2 = new JLabel("Proudct Category:");
		ProductInput2.setBounds(4, 45, 91, 14);
		panel_1.add(ProductInput2);
		
		ProductInput3 = new JLabel("Device Type:");
		ProductInput3.setBounds(4, 76, 81, 14);
		panel_1.add(ProductInput3);
		
		ProductInput4 = new JLabel("Brand");
		ProductInput4.setBounds(10, 107, 47, 14);
		panel_1.add(ProductInput4);
		
		ProductInput5 = new JLabel("Colour:");
		ProductInput5.setBounds(10, 138, 47, 14);
		panel_1.add(ProductInput5);
		
		ProductInput6 = new JLabel("Connectivity Type:");
		ProductInput6.setBounds(201, 14, 95, 14);
		panel_1.add(ProductInput6);
		
		ProductInput7 = new JLabel("Quantity:");
		ProductInput7.setBounds(201, 45, 73, 14);
		panel_1.add(ProductInput7);
		
		ProductInput8 = new JLabel("Original Cost:");
		ProductInput8.setBounds(201, 76, 81, 14);
		panel_1.add(ProductInput8);
		
		ProductInput9 = new JLabel("Retail Price:");
		ProductInput9.setBounds(201, 107, 73, 14);
		panel_1.add(ProductInput9);
		
		lblNewLabel = new JLabel("Additional Information:");
		lblNewLabel.setBounds(201, 138, 114, 14);
		panel_1.add(lblNewLabel);
		
		AddProductButton = new JButton("Add Product to Stock");
		AddProductButton.setBounds(132, 179, 164, 34);
		panel_1.add(AddProductButton);
		
		AddProductButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        addProductToFile("stock.txt");
		        insertDataFromFileAdmin("Stock.txt");
		    }
		});
		
		JPanel panel_2 = new JPanel();
		tabbedPane.addTab("Logout", null, panel_2, null);
        panel_2.setBounds(10, 50, 501, 263);

		panel_2.setLayout(null);
		
		JButton LogoutButton1 = new JButton("Logout");
		LogoutButton1.setBounds(146, 72, 111, 48);
		panel_2.add(LogoutButton1);
		
		LogoutButton1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                LogoutAdmin();
            }
        });
		
	}	
		// Goes back to login frame
		private void LogoutAdmin() {
			LoginFrame loginFrame = new LoginFrame();
			loginFrame.setVisible(true);
			dispose();
		}
		
		// Clears the original table (in case a new product has been added) then goes line by line adding 
		// each product and its information under the correct column. 
		public void insertDataFromFileAdmin(String filePath) {
		    // Clear existing data from the table
		    dtmProductAdmin.setRowCount(0);

		    // Read data from the file and insert into the table
		    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
		        String line;
		        while ((line = br.readLine()) != null) {
		            // Split the line by delimiter (assuming it's comma-separated)
		            String[] rowData = line.split(",");
		            
		            // Add a new row to the table with data from the file
		            dtmProductAdmin.addRow(rowData);
		        }
		    } catch (IOException e) {
		        e.printStackTrace();
		    }

		    // Sort the table by the second-to-last column (Retail Price)
		    table.setAutoCreateRowSorter(true);
		    table.getRowSorter().toggleSortOrder(8);
		}	
		
		// Retrieves input values from the text fields, binds them all to variables, goes through a series of
		// validations checks for each input, if all are correct then a new line is added to the stock.txt file
		// with the new product.
		 private void addProductToFile(String filePath) {
			 if (allFieldsHaveInput()) {
		        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
		            String barcode = ProdcutAdd1.getText();
		            String category = ProductAdd2.getText();
		            String deviceType = ProductAdd3.getText();
		            String brand = ProductAdd4.getText();
		            String colour = ProductAdd5.getText();
		            String connectivity = ProductAdd6.getText();
		            String quantity = ProductAdd7.getText();
		            String originalCost = ProductAdd8.getText();
		            String retailPrice = ProductAdd9.getText();
		            String additionalInfo = ProductAdd10.getText();

		            // Check barcode format
		            if (!isValidBarcode(barcode)) {
		                JOptionPane.showMessageDialog(null, "Invalid barcode. Must be 6 numbers", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            // Check if barcode is unique
		            if (!isUniqueBarcode(barcode)) {
		                JOptionPane.showMessageDialog(null, "Barcode already exists in stock. Please enter a unique barcode.", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            // Check category
		            if (!isValidCategory(category)) {
		                JOptionPane.showMessageDialog(null, "Invalid category. Must be 'mouse' or 'keyboard'.", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            // Check device type
		            if (!isValidDeviceType(deviceType)) {
		                JOptionPane.showMessageDialog(null, "Invalid device type. Must be 'gaming', 'standard', or 'flexible'.", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            // Check colour
		            if (!isValidColor(colour)) {
		                JOptionPane.showMessageDialog(null, "Invalid colour. Must be an actual colour.", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            // Check connectivity type
		            if (!isValidConnectivity(connectivity)) {
		                JOptionPane.showMessageDialog(null, "Invalid connectivity type. Must be 'wired' or 'wireless'.", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            // Check quantity
		            if (!isValidQuantity(quantity)) {
		                JOptionPane.showMessageDialog(null, "Invalid quantity. Must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            // Check original cost and retail price
		            if (!isValidPrice(originalCost) || !isValidPrice(retailPrice)) {
		                JOptionPane.showMessageDialog(null, "Invalid price. Must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            // Check additional info
		            if (!isValidAdditionalInfo(additionalInfo)) {
		                JOptionPane.showMessageDialog(null, "Invalid additional information. Must be 'UK', 'US' if its a keyboard, or a number if it is a mouse.", "Error", JOptionPane.ERROR_MESSAGE);
		                return;
		            }

		            writer.write(barcode + ", " + category + ", " + deviceType + ", " + brand + ", " + colour + ", " +
		                    connectivity + ", " + quantity + ", " + originalCost + ", " + retailPrice + ", " +
		                    additionalInfo + System.lineSeparator());

		            clearProductFields();
		        } catch (IOException ex) {
		            ex.printStackTrace();
		        }
		    } else {
		        JOptionPane.showMessageDialog(null, "Please fill in all input fields.", "Error", JOptionPane.ERROR_MESSAGE);
		    }
		}

		 // Clears any previous inputs in the text fields
		 private void clearProductFields() {
		        ProdcutAdd1.setText("");
		        ProductAdd2.setText("");
		        ProductAdd3.setText("");
		        ProductAdd4.setText("");
		        ProductAdd5.setText("");
		        ProductAdd6.setText("");
		        ProductAdd7.setText("");
		        ProductAdd8.setText("");
		        ProductAdd9.setText("");
		        ProductAdd10.setText("");
		    }
		
		 // Checks all fields have an input 
		 private boolean allFieldsHaveInput() {
			    return !ProdcutAdd1.getText().isEmpty() && !ProductAdd2.getText().isEmpty() && !ProductAdd3.getText().isEmpty() &&
			            !ProductAdd4.getText().isEmpty() && !ProductAdd5.getText().isEmpty() && !ProductAdd6.getText().isEmpty() &&
			            !ProductAdd7.getText().isEmpty() && !ProductAdd8.getText().isEmpty() && !ProductAdd9.getText().isEmpty() &&
			            !ProductAdd10.getText().isEmpty();
			}
		 
		 //Checks inputs are digits 0-89 
		 private boolean isValidBarcode(String barcode) {
			    return barcode.matches("\\d{6}");
			}

		//Checks the barcode doesn't already exist in stock by checking through the original table 
		 private boolean isUniqueBarcode(String barcode) {
		     for (int row = 0; row < dtmProductAdmin.getRowCount(); row++) {
		         String existingBarcode = dtmProductAdmin.getValueAt(row, 0).toString();
		         if (existingBarcode.equals(barcode)) {
		             return false;
		         }
		     }
		     return true;
		 }
			
		//Checks product category is "keyboard" or "mouse". Only two given in the table so assuming they are the only available types
		// of category
		private boolean isValidCategory(String category) {
		    return category.equalsIgnoreCase("mouse") || category.equalsIgnoreCase("keyboard");
		}
		
		
		//Checks device type is the 3 listed below, as with above validation check, only 3 in the original text file
		// so assuming they are the only 3 possible options
		private boolean isValidDeviceType(String deviceType) {
		    return deviceType.equalsIgnoreCase("gaming") || deviceType.equalsIgnoreCase("standard") || deviceType.equalsIgnoreCase("flexible");
		}
		
		
		//Checks the colour input has no digits in it, assuming no colour would have a number in its name
		private boolean isValidColor(String colour) {
		    return !colour.matches(".*\\d.*");
		}
		
		
		//Checks connectivity type is one of the two options
		private boolean isValidConnectivity(String connectivity) {
		    return connectivity.equalsIgnoreCase("wired") || connectivity.equalsIgnoreCase("wireless");
		}
		
		//Checks quantity input are digits only 0-9
		private boolean isValidQuantity(String quantity) {
		    return quantity.matches("\\d+");
		}
		
		//Price can only be digits in this case, so checks digits before and after the decimal point are numbers from 0-9
		private boolean isValidPrice(String price) {
		    return price.matches("\\d+(\\.\\d+)?");
		}
		
		//Checks additional info is either uk, us or a number, again assuming only possible options
		// Doesn't specifically check that it has to be a keyboard for uk, us or a mouse for a number but 
		// Hopefully the error message makes that clear which belongs to which.
		private boolean isValidAdditionalInfo(String additionalInfo) {
		    return additionalInfo.equalsIgnoreCase("UK") || additionalInfo.equalsIgnoreCase("US") || additionalInfo.matches("\\d+");
		}
	 
		 
}
