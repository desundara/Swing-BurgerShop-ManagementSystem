import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.Border;

public class ViewOrderForm extends JFrame{
	private JLabel lblTitle;
	private JLabel lblIcet;
	
	public static final Color orange=Color.ORANGE;
	
	private JButton btnDeliveredOrderForm;
	private JButton btnPreparingOrderForm;
	private JButton btnCancelOrderForm;
	private JButton btnUpdateOrderForm;
	private JButton btnExit;

	private CustomerCollection customerCollection;
	
	private static class RoundedBorder implements Border{

    private int radius;

    RoundedBorder(int radius){
        this.radius=radius;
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

	public ViewOrderForm(CustomerCollection customerCollection){
		this.customerCollection=customerCollection;
		setSize(750,400);
		setTitle("View Orders");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.customerCollection=customerCollection;
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		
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
		lblTitle.setIconTextGap(10);
		
		/////// iCET Label //////
		lblIcet=new JLabel("@iCET");
		lblIcet.setFont(new Font("",1,14));
		lblIcet.setForeground(Color.GRAY);
		lblIcet.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Box labelBox=Box.createVerticalBox();
		labelBox.add(lblTitle);
		labelBox.add(Box.createVerticalStrut(20));
		labelBox.add(lblIcet);
		
		homePanel.add(labelBox,new GridBagConstraints());
		
		add(homePanel, BorderLayout.WEST);
	
		////// Right Panel (button panel) ///////	
		JPanel rightPanel=new JPanel();
		rightPanel.setBackground(Color.LIGHT_GRAY);
		rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
		rightPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		JLabel lblTitle=new JLabel("View Details");
		lblTitle.setFont(new Font("",1,30));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setBackground(new Color(220,76,100));
		lblTitle.setOpaque(true);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
		lblTitle.setMaximumSize(new Dimension(500, 50));

		rightPanel.add(lblTitle);
		rightPanel.add(Box.createVerticalStrut(20));
		
		/////////// Delivered Order /////////////
		btnDeliveredOrderForm=new JButton("Delivered Orders");
		btnDeliveredOrderForm.setFont(new Font("",1,14)); 
		btnDeliveredOrderForm.setBackground(new Color(220,76,100));
		btnDeliveredOrderForm.setForeground(Color.WHITE);
		btnDeliveredOrderForm.setBorder(new RoundedBorder(5));
		btnDeliveredOrderForm.setContentAreaFilled(false);
		btnDeliveredOrderForm.setOpaque(true);
		btnDeliveredOrderForm.setMaximumSize(new Dimension(180, 30));
		btnDeliveredOrderForm.setAlignmentX(Component.CENTER_ALIGNMENT);
		rightPanel.add(Box.createVerticalStrut(10));
		add("Center", rightPanel);
		
		btnDeliveredOrderForm.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new DeliveredOrderForm(customerCollection).setVisible(true);
			}
		});
		rightPanel.add(Box.createVerticalStrut(10));
		rightPanel.add(btnDeliveredOrderForm);
		
		/////////// Processing Order /////////////
		btnPreparingOrderForm=new JButton("Processing Orders");
		btnPreparingOrderForm.setFont(new Font("",1,14));
		btnPreparingOrderForm.setBackground(new Color(220,76,100));
		btnPreparingOrderForm.setForeground(Color.WHITE);
		btnPreparingOrderForm.setBorder(new RoundedBorder(5));;
		btnPreparingOrderForm.setMaximumSize(new Dimension(180, 30));
		btnPreparingOrderForm.setAlignmentX(Component.CENTER_ALIGNMENT);
		rightPanel.add(Box.createVerticalStrut(10));
		
		btnPreparingOrderForm.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new PreparingOrderForm(customerCollection).setVisible(true);
			}
		});
		rightPanel.add(Box.createVerticalStrut(10));
		rightPanel.add(btnPreparingOrderForm);
		
		/////////// Cancelled Order /////////////
		btnCancelOrderForm=new JButton("Cancelled Orders");
		btnCancelOrderForm.setFont(new Font("",1,14));
		btnCancelOrderForm.setBackground(new Color(220,76,100));
		btnCancelOrderForm.setForeground(Color.WHITE);
		btnCancelOrderForm.setBorder(new RoundedBorder(5));;
		btnCancelOrderForm.setMaximumSize(new Dimension(180, 30));
		btnCancelOrderForm.setAlignmentX(Component.CENTER_ALIGNMENT);
		rightPanel.add(Box.createVerticalStrut(10));
		
		btnCancelOrderForm.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new CancelledOrderForm(customerCollection).setVisible(true);
			}
		});
		rightPanel.add(Box.createVerticalStrut(10));
		rightPanel.add(btnCancelOrderForm);
		
		rightPanel.add(Box.createVerticalStrut(30));
		/////// Exit ////////
		btnExit=new JButton("Exit");
		btnExit.setFont(new Font("",1,14));
		btnExit.setBackground(new Color(220,76,100));
		btnExit.setForeground(Color.WHITE);
		btnExit.setBorder(new RoundedBorder(5));
		btnExit.setMaximumSize(new Dimension(100, 30));
		btnExit.setAlignmentX(Component.LEFT_ALIGNMENT);
		rightPanel.add(Box.createVerticalStrut(10));
		
		JPanel exitButtonPanel=new JPanel();
		exitButtonPanel.setLayout(new BoxLayout(exitButtonPanel, BoxLayout.X_AXIS));
		exitButtonPanel.setBackground(Color.LIGHT_GRAY);
		exitButtonPanel.add(Box.createHorizontalStrut(300));
		exitButtonPanel.add(btnExit);
		exitButtonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		
		rightPanel.add(exitButtonPanel, BorderLayout.SOUTH);
		
		btnExit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();
			}
		});
		rightPanel.add(Box.createVerticalStrut(25));

	}
	public static void main(String args[]){
		
	}	
}
