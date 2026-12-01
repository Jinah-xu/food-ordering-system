package Order;

import javax.swing.*;

import Receipt.Timer;

import java.awt.*;
import java.awt.event.*;
public class Order extends JPanel {
	private JButton backButton;
	private JButton orderButton;
	public static JLabel or = new JLabel();
	public static JLabel mi = new JLabel();
	public static JLabel mq = new JLabel();
	public static JLabel or1 = new JLabel();
	public static JLabel mp1 = new JLabel();
	public static JLabel mq1 = new JLabel();
	public static JLabel or2 = new JLabel();
	public static JLabel mp2 = new JLabel();
	public static JLabel mq2 = new JLabel();
	public static JLabel or3 = new JLabel();
	public static JLabel mp3 = new JLabel();
	public static JLabel mq3 = new JLabel();
	public static JLabel or4 = new JLabel();
	public static JLabel mp4 = new JLabel();
	public static JLabel mq4 = new JLabel();
	public static JLabel or5 = new JLabel();
	public static JLabel mp5 = new JLabel();
	public static JLabel mq5 = new JLabel();
	public static JLabel or6 = new JLabel();
	public static JLabel mp6 = new JLabel();
	public static JLabel mq6 = new JLabel();
	public static JLabel or7 = new JLabel();
	public static JLabel mp7 = new JLabel();
	public static JLabel mq7 = new JLabel();
	public static JLabel or8 = new JLabel();
	public static JLabel mp8 = new JLabel();
	public static JLabel mq8 = new JLabel();
	public static JLabel or9 = new JLabel();
	public static JLabel mp9 = new JLabel();
	public static JLabel mq9 = new JLabel();
	public static JLabel or10 = new JLabel();
	public static JLabel mp10 = new JLabel();
	public static JLabel mq10 = new JLabel();
	public Order()  {
		JFrame f = new JFrame();
		setBounds(0,0,500,350);
		JPanel p = new JPanel();
		JPanel p1 = new JPanel();
		
		p.setLayout(new GridLayout());
		
		JLabel nameLabel = new JLabel();
		nameLabel.setFont(new Font("Courier",Font.BOLD,12));
		nameLabel.setText(" Name ");
		nameLabel.add(or);
		p.add(nameLabel);
		
		
		JLabel priceLabel = new JLabel();
		priceLabel.setFont(new Font("Courier",Font.BOLD,12));
		priceLabel.setText(" Price ");
		priceLabel.add(mi);
		p.add(priceLabel);
		
		JLabel quantityLabel = new JLabel();
		quantityLabel.setFont(new Font("Courier",Font.BOLD,12));
		quantityLabel.setText(" Quantity ");
		quantityLabel.add(mq);
		p.add(quantityLabel);
		
		f.add(p, BorderLayout.NORTH);
		p1.setLayout(new GridLayout(11,3));
		p1.add(or);
		p1.add(mi);
		p1.add(mq);
		p1.add(or1);
		p1.add(mp1);
		p1.add(mq1);
		p1.add(or2);
		p1.add(mp2);
		p1.add(mq2);
		p1.add(or3);
		p1.add(mp3);
		p1.add(mq3);
		p1.add(or4);
		p1.add(mp4);
		p1.add(mq4);
		p1.add(or5);
		p1.add(mp5);
		p1.add(mq5);
		p1.add(or6);
		p1.add(mp6);
		p1.add(mq6);
		p1.add(or7);
		p1.add(mp7);
		p1.add(mq7);
		p1.add(or8);
		p1.add(mp8);
		p1.add(mq8);
		p1.add(or9);
		p1.add(mp9);
		p1.add(mq9);
		p1.add(or10);
		p1.add(mp10);
		p1.add(mq10);
		f.add(p1, BorderLayout.CENTER);

		
		JPanel btp = new JPanel();
		backButton = new JButton("Back");
		backButton.setForeground(Color.red);
		orderButton = new JButton("Order");
		orderButton.setForeground(Color.blue);
		btp.add(backButton);
		btp.add(orderButton);
		f.add(btp, BorderLayout.SOUTH);
		
		
		backButton.addActionListener(new ButtonListener());
		orderButton.addActionListener(new ButtonListener());
		
		f.setTitle("Order");
		f.setSize(500,500);
		f.setResizable(false);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}
	private class ButtonListener implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == backButton) {
				Add a = new Add();
				a.setVisible(true);
			}
			else if (e.getSource() == orderButton) {
				Timer r = new Timer();
				r.setVisible(true);
			}
		}
	}

	
	
	public static void main(String[] args) {
		Order f = new Order();
		f.setVisible(true);
	
		}
}



