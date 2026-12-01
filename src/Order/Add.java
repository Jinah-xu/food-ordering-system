package Order;
import java.awt.*;
import javax.swing.*;
import Options.Options;

import java.awt.event.*;
public class Add extends JFrame{
	private JTextField menunameField;
	private JTextField menupriceField;
	private JTextField menuquantityField;
	private JButton backButton;
	private JButton addButton;
	public static String item;
	public static String price;
	public static String quantity;
	static int i = 0;
	public Add() {
		super("Add Menu");
		setBounds(0,0,500,350);
		JPanel p = new JPanel();
		
		p.setLayout(new GridLayout(3,1));
		
		JLabel menunameLabel = new JLabel();
		menunameLabel.setFont(new Font("Courier",Font.BOLD,15));
		menunameLabel.setText(" Menu Name ");
		menunameField = new JTextField(10);
		p.add(menunameLabel);
		p.add(menunameField);
		
		JLabel menupriceLabel = new JLabel();
		menupriceLabel.setFont(new Font("Courier",Font.BOLD,15));
		menupriceLabel.setText(" Menu Price ");
		menupriceField = new JTextField(10);
		p.add(menupriceLabel);
		p.add(menupriceField);
		
		JLabel menuquantityLabel = new JLabel();
		menuquantityLabel.setFont(new Font("Courier",Font.BOLD,15));
		menuquantityLabel.setText(" Menu Quantity ");
		menuquantityField = new JTextField(10);
		p.add(menuquantityLabel);
		p.add(menuquantityField);
		
		add(p, BorderLayout.CENTER);
		
		JPanel btp = new JPanel();
		backButton = new JButton("Back");
		backButton.setForeground(Color.red);
		addButton = new JButton("Add");
		addButton.setForeground(Color.blue);
		btp.add(backButton);
		btp.add(addButton);
		add(btp, BorderLayout.SOUTH);
		
		backButton.addActionListener(new ButtonListener());
		addButton.addActionListener(new ButtonListener());
		setResizable(false);
		setVisible(true);
		setSize(500,500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}
	public class ButtonListener implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			if(i == 0) {
			item = menunameField.getText();
			Order.or.setText(item);
			price = menupriceField.getText();
			Order.mi.setText(price);
			quantity = menuquantityField.getText();
			Order.mq.setText(quantity);

			}
						
			if(i == 1) { 
				item = menunameField.getText();
				Order.or1.setText(item);
				price = menupriceField.getText();
				Order.mp1.setText(price);
				quantity = menuquantityField.getText();
				Order.mq1.setText(quantity);	
			}
			if(i == 2) { 
				item = menunameField.getText();
				Order.or2.setText(item);
				price = menupriceField.getText();
				Order.mp2.setText(price);
				quantity = menuquantityField.getText();
				Order.mq2.setText(quantity);	
			}
			if(i == 3) { 
				item = menunameField.getText();
				Order.or3.setText(item);
				price = menupriceField.getText();
				Order.mp3.setText(price);
				quantity = menuquantityField.getText();
				Order.mq3.setText(quantity);	
			}
			if(i == 4) { 
				item = menunameField.getText();
				Order.or4.setText(item);
				price = menupriceField.getText();
				Order.mp4.setText(price);
				quantity = menuquantityField.getText();
				Order.mq4.setText(quantity);	
			}
			if(i == 5) { 
				item = menunameField.getText();
				Order.or5.setText(item);
				price = menupriceField.getText();
				Order.mp5.setText(price);
				quantity = menuquantityField.getText();
				Order.mq5.setText(quantity);	
			}
			if(i == 6) { 
				item = menunameField.getText();
				Order.or6.setText(item);
				price = menupriceField.getText();
				Order.mp6.setText(price);
				quantity = menuquantityField.getText();
				Order.mq6.setText(quantity);	
			}
			if(i == 7) { 
				item = menunameField.getText();
				Order.or7.setText(item);
				price = menupriceField.getText();
				Order.mp7.setText(price);
				quantity = menuquantityField.getText();
				Order.mq7.setText(quantity);	
			}
			if(i == 8) { 
				item = menunameField.getText();
				Order.or8.setText(item);
				price = menupriceField.getText();
				Order.mp8.setText(price);
				quantity = menuquantityField.getText();
				Order.mq8.setText(quantity);	
			}
			if(i == 9) { 
				item = menunameField.getText();
				Order.or9.setText(item);
				price = menupriceField.getText();
				Order.mp9.setText(price);
				quantity = menuquantityField.getText();
				Order.mq9.setText(quantity);	
			}
			if(i == 10) { 
				item = menunameField.getText();
				Order.or10.setText(item);
				price = menupriceField.getText();
				Order.mp10.setText(price);
				quantity = menuquantityField.getText();
				Order.mq10.setText(quantity);	
			}
			if (e.getSource() == backButton) {
				Options a = new Options();
				a.setVisible(true);
			}
			else if (e.getSource() == addButton) {
				menunameField.setText("  ");
				menupriceField.setText("  ");
				menuquantityField.setText("  ");
				Order r = new Order();
				r.setVisible(true);
				i +=1;
			}

			repaint();
		}
	}
	public static void main (String [] args) {
			Add f = new Add();
			
		
	}

}

