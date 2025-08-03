import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.Border;

public class SwingBurgerShop extends JFrame{
	private JLabel lblTitle;
	private JLabel lblIcet;
	
	public static final Color orange = Color.ORANGE;
	
	private JButton btnPlaceOrderForm;
	private JButton btnSearchOrderForm;
	private JButton btnViewOrderForm;
	private JButton btnUpdateOrderForm;
	private JButton btnBestCustomerForm;
	private JButton btnSearchCustomerForm;
	private JButton btnExit;
	
	private CustomerCollection customerCollection;
	
	private static class RoundedBorder implements Border{

    private int radius;

    RoundedBorder(int radius){
        this.radius = radius;
    }
    public Insets getBorderInsets(Component c){
        return new Insets(this.radius+1, this.radius+1, this.radius+2, this.radius);
    }
    public boolean isBorderOpaque(){
        return true;
    }
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        g.drawRoundRect(x, y, width-1, height-1, radius, radius);
    }
}

	public SwingBurgerShop(){
		setSize(750,500);
		setTitle("Burger Shop");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		
		customerCollection=new CustomerCollection();
		
		////// Left Panel ///////
		JPanel homePanel=new JPanel();
		homePanel.setBackground(Color.WHITE);
		homePanel.setPreferredSize(new Dimension(300,400));
		homePanel.setLayout(new BoxLayout(homePanel, BoxLayout.Y_AXIS));
		
		///////// Label Title //////////
		lblTitle=new JLabel("Welcome to Burgers");
		lblTitle.setFont(new Font("",1,20));
		lblTitle.setForeground(orange);
		lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
		homePanel.setPreferredSize(new Dimension(300, 400));
		lblTitle.setBorder(BorderFactory.createEmptyBorder(20,20,0,0));
		lblTitle.setVerticalAlignment(JLabel.TOP);
		
		////////// Insert Image ///////////
		ImageIcon icon=new ImageIcon("burger.jpg");
		Image originalImage=icon.getImage();
		Image resizedImage=originalImage.getScaledInstance(200,250,Image.SCALE_SMOOTH);
		ImageIcon resizedIcon=new ImageIcon(resizedImage);		
		
		lblTitle.setIcon(resizedIcon);
		lblTitle.setHorizontalTextPosition(SwingConstants.CENTER);
		lblTitle.setVerticalTextPosition(SwingConstants.TOP);
		lblTitle.setIconTextGap(40);
		
		/////// iCET Label //////
		lblIcet=new JLabel("@iCET");
		lblIcet.setFont(new Font("",1,14));
		lblIcet.setForeground(Color.GRAY);
		lblIcet.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Box labelBox=Box.createVerticalBox();
		labelBox.add(Box.createVerticalStrut(20));
		labelBox.add(lblTitle);

		labelBox.add(Box.createVerticalStrut(50));
		labelBox.add(lblIcet);
		
		homePanel.add(labelBox,new GridBagConstraints());
		
		add(homePanel, BorderLayout.WEST);
	
		////// Right Panel (button panel) ///////	
		JPanel buttonPanel=new JPanel();
		buttonPanel.setBackground(Color.LIGHT_GRAY);
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
		buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		buttonPanel.add(Box.createVerticalGlue());
		
		/////////// Place Order /////////////
		btnPlaceOrderForm=new JButton("Place Order");
		btnPlaceOrderForm.setFont(new Font("",1,14)); 
		btnPlaceOrderForm.setBackground(new Color(220,76,100));
		btnPlaceOrderForm.setForeground(Color.WHITE);
		btnPlaceOrderForm.setBorder(new RoundedBorder(5));
		btnPlaceOrderForm.setContentAreaFilled(false);
		btnPlaceOrderForm.setOpaque(true);
		btnPlaceOrderForm.setMaximumSize(new Dimension(180, 30));
		btnPlaceOrderForm.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttonPanel.add(Box.createVerticalStrut(10));
		add("Center", buttonPanel);
		
		btnPlaceOrderForm.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new PlaceOrderForm(customerCollection).setVisible(true);
			}
		});
		buttonPanel.add(Box.createVerticalStrut(10));
		buttonPanel.add(btnPlaceOrderForm);
		
		/////////// Search Order /////////////
		btnSearchOrderForm=new JButton("Search");
		btnSearchOrderForm.setFont(new Font("",1,14));
		btnSearchOrderForm.setBackground(new Color(220,76,100));
		btnSearchOrderForm.setForeground(Color.WHITE);
		btnSearchOrderForm.setBorder(new RoundedBorder(5));;
		btnSearchOrderForm.setMaximumSize(new Dimension(180, 30));
		btnSearchOrderForm.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttonPanel.add(Box.createVerticalStrut(10));
		
		btnSearchOrderForm.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new SearchCustomerForm(customerCollection).setVisible(true);
			}
		});
		buttonPanel.add(Box.createVerticalStrut(10));
		buttonPanel.add(btnSearchOrderForm);
		
		/////////// View Order /////////////
		btnViewOrderForm=new JButton("View Orders");
		btnViewOrderForm.setFont(new Font("",1,14));
		btnViewOrderForm.setBackground(new Color(220,76,100));
		btnViewOrderForm.setForeground(Color.WHITE);
		btnViewOrderForm.setBorder(new RoundedBorder(5));;
		btnViewOrderForm.setMaximumSize(new Dimension(180, 30));
		btnViewOrderForm.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttonPanel.add(Box.createVerticalStrut(10));
		
		btnViewOrderForm.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new ViewOrderForm(customerCollection).setVisible(true);
			}
		});
		buttonPanel.add(Box.createVerticalStrut(10));
		buttonPanel.add(btnViewOrderForm);
		
		//////// Update Order ////////
		btnUpdateOrderForm=new JButton("Update Order Details");
		btnUpdateOrderForm.setFont(new Font("",1,14));
		btnUpdateOrderForm.setBackground(new Color(220,76,100));
		btnUpdateOrderForm.setForeground(Color.WHITE);
		btnUpdateOrderForm.setBorder(new RoundedBorder(5));;
		btnUpdateOrderForm.setMaximumSize(new Dimension(180, 30));
		btnUpdateOrderForm.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttonPanel.add(Box.createVerticalStrut(10));
		
		btnUpdateOrderForm.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new UpdateOrderForm(customerCollection).setVisible(true);
			}
		});
		buttonPanel.add(Box.createVerticalStrut(10));
		buttonPanel.add(btnUpdateOrderForm);
		
		//////// Search Best Customer ////////
		btnBestCustomerForm=new JButton("Search Best Customer");
		btnBestCustomerForm.setFont(new Font("",1,14));
		btnBestCustomerForm.setBackground(new Color(220,76,100));
		btnBestCustomerForm.setForeground(Color.WHITE);
		btnBestCustomerForm.setBorder(new RoundedBorder(5));;
		btnBestCustomerForm.setMaximumSize(new Dimension(180, 30));
		btnBestCustomerForm.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttonPanel.add(Box.createVerticalStrut(10));
		
		btnBestCustomerForm.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new SearchBestCustomerForm(customerCollection).setVisible(true);
			}
		});
		buttonPanel.add(Box.createVerticalStrut(10));
		buttonPanel.add(btnBestCustomerForm);
		
		//////// Search Customer ////////
		btnSearchCustomerForm=new JButton("Search Customer");
		btnSearchCustomerForm.setFont(new Font("",1,14));
		btnSearchCustomerForm.setBackground(new Color(220,76,100));
		btnSearchCustomerForm.setForeground(Color.WHITE);
		btnSearchCustomerForm.setBorder(new RoundedBorder(5));;
		btnSearchCustomerForm.setMaximumSize(new Dimension(180, 30));
		btnSearchCustomerForm.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttonPanel.add(Box.createVerticalStrut(10));
		
		btnSearchCustomerForm.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new SearchCustomerForm(customerCollection).setVisible(true);
			}
		});
		buttonPanel.add(Box.createVerticalStrut(10));
		buttonPanel.add(btnSearchCustomerForm);
		
		buttonPanel.add(Box.createVerticalStrut(30));
		
		/////// Exit ////////
		btnExit=new JButton("Exit");
		btnExit.setFont(new Font("",1,14));
		btnExit.setBackground(new Color(220,76,100));
		btnExit.setForeground(Color.WHITE);
		btnExit.setBorder(new RoundedBorder(5));
		btnExit.setMaximumSize(new Dimension(100, 30));
		btnExit.setAlignmentX(Component.LEFT_ALIGNMENT);
		buttonPanel.add(Box.createVerticalStrut(10));
		
		JPanel exitButtonPanel=new JPanel();
		exitButtonPanel.setLayout(new BoxLayout(exitButtonPanel, BoxLayout.X_AXIS));
		exitButtonPanel.setBackground(Color.LIGHT_GRAY);
		exitButtonPanel.add(Box.createHorizontalStrut(300));
		exitButtonPanel.add(btnExit);
		exitButtonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		
		buttonPanel.add(exitButtonPanel, BorderLayout.SOUTH);
		
		btnExit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				System.exit(0);
			}
		});
		buttonPanel.add(Box.createVerticalStrut(25));

	}
	public static void main(String args[]){
		new SwingBurgerShop().setVisible(true);
	}	
}



