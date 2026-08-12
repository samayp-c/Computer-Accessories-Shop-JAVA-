import java.awt.EventQueue;
import java.awt.event.ActionEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtUserLogin;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginFrame frame = new LoginFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton UserButton1Admin = new JButton("User 1");
		UserButton1Admin.setBounds(172, 55, 199, 53);
		contentPane.add(UserButton1Admin);
		
		JButton UserButton1Customer = new JButton("User 2");
		UserButton1Customer.setBounds(172, 135, 199, 53);
		contentPane.add(UserButton1Customer);
		
		JButton UserButton2Customer = new JButton("User 3");
		UserButton2Customer.setBounds(172, 216, 200, 53);
		contentPane.add(UserButton2Customer);
		
		JButton UserButton3Customer = new JButton("User 4");
		UserButton3Customer.setBounds(172, 299, 200, 53);
		contentPane.add(UserButton3Customer);
		
		txtUserLogin = new JTextField();
		txtUserLogin.setHorizontalAlignment(SwingConstants.CENTER);
		txtUserLogin.setText("User Login");
		txtUserLogin.setBounds(211, 11, 117, 36);
		contentPane.add(txtUserLogin);
		txtUserLogin.setColumns(10);
		
		UserButton1Admin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				openAdminFrame();
			}
		});
		
		UserButton1Customer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	Username.setLoggedInUsername("user2");
                openCustomerFrame();
            }
        });

        UserButton2Customer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	Username.setLoggedInUsername("user3");
                openCustomerFrame();
            }
        });

        UserButton3Customer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	Username.setLoggedInUsername("user4");
                openCustomerFrame();
            }
        });
	}
	
	private void openCustomerFrame() {
        // Create and display the CustomerFrame
        CustomerFrame customerFrame = new CustomerFrame();
        customerFrame.setVisible(true);
        // Close the LoginFrame
        dispose();
    }
	
	private void openAdminFrame() {
		AdminFrame adminFrame = new AdminFrame();
		adminFrame.setVisible(true);
		dispose();
	}
}
