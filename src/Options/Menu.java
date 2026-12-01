package Options;
import javax.swing.*;

import Order.Order;


import java.awt.*;
import java.awt.event.*;
public class Menu extends JFrame {
	private JButton itemButton;
	private JButton orderButton;
	public Menu() {
		super("Menu");
		JPanel p = new JPanel(new GridLayout(2, 1));
		
		
		JButton itemButton = new JButton("Item");
		itemButton.setBounds(0,0,100,200);
		itemButton.setFont(new Font("Courier",Font.BOLD,50));
		itemButton.setForeground(Color.blue);
		itemButton.setActionCommand("Item");
		getContentPane().add(itemButton);
		
		JButton orderButton = new JButton("Order");
		orderButton.setBounds(0,0,100,200);
		orderButton.setFont(new Font("Courier",Font.BOLD,50));
		orderButton.setForeground(Color.red);
		orderButton.setActionCommand("Item");
		getContentPane().add(orderButton);
		
		
		p.add(itemButton);
		p.add(orderButton);
		p.setBackground(Color.yellow);
		add(p, BorderLayout.CENTER);
		
		itemButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (e.getSource()==itemButton) {
					Options a = new Options();
					a.setVisible(true);
				}
			}
		});
		orderButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (e.getSource()==orderButton) {
					Order r = new Order();
					r.setVisible(true);
			}
		}
	});
		setSize(500,500);
		setResizable(false);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}
	public static void main(String[] args) {
		Menu f = new Menu();
	}
	
}
	


	



