package Options;
import javax.swing.*;
import Options.Menu;
import Order.Add;

import java.awt.*;
import java.awt.event.*;
public class Options extends JFrame{
	private JButton additemButton;
	private JButton backButton;
	public Options(){
		super("Options");
		
		
		JButton additemButton = new JButton("Add Item");
		additemButton.setBounds(0,100,500,200);
		additemButton.setActionCommand("Add Item");
		additemButton.setFont(new Font("Courier",Font.BOLD,50));
		additemButton.setForeground(Color.blue);
		getContentPane().add(additemButton);
		additemButton.setLayout(new FlowLayout());
		add(additemButton);
		
		
		JButton backButton = new JButton("Back");
		backButton.setBounds(100,500,200,150);
		backButton.setActionCommand("Back");
		backButton.setForeground(Color.red);
		getContentPane().add(backButton);
		add(backButton, BorderLayout.SOUTH);
		
		
		
		additemButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (e.getSource()==additemButton) {
					Add a = new Add();
					a.setVisible(true);
				}
			}
		});
	
		backButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (e.getSource()==backButton) {
					Menu m = new Menu();
					m.setVisible(true);
				}
			}
		});
		setSize(500,500);
		setResizable(false);
		setVisible(true);
		//setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}
	public static void main(String[] args) {
		Options f = new Options();
		f.setVisible(true);
	
		}
	}
