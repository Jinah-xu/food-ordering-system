package Receipt;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Receipt extends JFrame{
	private JFrame frame;
	private JPanel panel;
	private JButton btnSubmit;
	private JLabel lbName;
	private JTextField tfInput;
	private JTextArea taReceipt;
	
	public Receipt() {
		lbName = new JLabel( "Name:") ;
		lbName.setBounds(200,20,240,20);
		
		tfInput = new JTextField(30);
		tfInput.setBounds(250,20,240,20);
		
		btnSubmit = new JButton( "Submit" );
		btnSubmit.addActionListener(new btnSubmitAction(this));
		btnSubmit.setBounds(350,60,99,20);
		
		taReceipt = new JTextArea( ", 36,5");
		taReceipt.setEditable(false);
		taReceipt.setBounds(50,100,600,475);
		taReceipt.setText( "-- RECEIPT --\n\n" +
						   "CUSTOMER NAME:\n\n" +
						   "-- THANK YOU! --");
		
		
		Order.Order.or.getText();
		Order.Order.mi.getText();
		Order.Order.mq.getText();
		Order.Order.or1.getText();
		Order.Order.or2.getText();
		Order.Order.or3.getText();
		Order.Order.or4.getText();
		Order.Order.or5.getText();
		Order.Order.or6.getText();
		Order.Order.or7.getText();
		Order.Order.or8.getText();
		Order.Order.or9.getText();
		Order.Order.or10.getText();
		Order.Order.mp1.getText();
		Order.Order.mp2.getText();
		Order.Order.mp3.getText();
		Order.Order.mp4.getText();
		Order.Order.mp5.getText();
		Order.Order.mp6.getText();
		Order.Order.mp7.getText();
		Order.Order.mp8.getText();
		Order.Order.mp9.getText();
		Order.Order.mp10.getText();
		Order.Order.mq1.getText();
		Order.Order.mq2.getText();
		Order.Order.mq3.getText();
		Order.Order.mq4.getText();
		Order.Order.mq5.getText();
		Order.Order.mq6.getText();
		Order.Order.mq7.getText();
		Order.Order.mq8.getText();
		Order.Order.mq9.getText();
		Order.Order.mq10.getText();
		
		panel = new JPanel(null);
		panel.add(lbName);
		panel.add(btnSubmit);
		panel.add(tfInput);
		panel.add(taReceipt);
		panel.setPreferredSize(new Dimension(700,600));
		
		frame = new JFrame( "Receipt");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().add(panel);
		frame.setResizable(false);
		frame.pack();
		frame.setVisible(true);
		
			
	}
	
	public String getTextFieldInput() {
		return tfInput.getText();
	}
	public void setTextReceipt(String s) {
		taReceipt.setText(s);
		
	}
	public static void main(String[] args) {
		new Receipt();
	}
	class btnSubmitAction implements ActionListener {
		private Receipt r;
		
		public btnSubmitAction( Receipt r ) {
			this.r =r;
		}

		@Override
		public void actionPerformed(ActionEvent e) {
		/*	Double mi = Double.parseDouble(Order.Order.mi.getText());
			Double mq = Double.parseDouble(Order.Order.mq.getText());
			Double mp1 = Double.parseDouble(Order.Order.mp1.getText());
			Double mp2 = Double.parseDouble(Order.Order.mp2.getText());
			Double mp3 = Double.parseDouble(Order.Order.mp3.getText());
			Double mp4 = Double.parseDouble(Order.Order.mp4.getText());
			Double mp5 = Double.parseDouble(Order.Order.mp5.getText());
			Double mp6 = Double.parseDouble(Order.Order.mp6.getText());
			Double mp7 = Double.parseDouble(Order.Order.mp7.getText());
			Double mp8 = Double.parseDouble(Order.Order.mp8.getText());
			Double mp9 = Double.parseDouble(Order.Order.mp9.getText());
			Double mp10 = Double.parseDouble(Order.Order.mp10.getText());
			Double mq1 = Double.parseDouble(Order.Order.mq1.getText());
			Double mq2 = Double.parseDouble(Order.Order.mq2.getText());
			Double mq3 = Double.parseDouble(Order.Order.mq3.getText());
			Double mq4 = Double.parseDouble(Order.Order.mq4.getText());
			Double mq5 = Double.parseDouble(Order.Order.mq5.getText());
			Double mq6 = Double.parseDouble(Order.Order.mq6.getText());
			Double mq7 = Double.parseDouble(Order.Order.mq7.getText());
			Double mq8 = Double.parseDouble(Order.Order.mq8.getText());
			Double mq9 = Double.parseDouble(Order.Order.mq9.getText());
			Double mq10 = Double.parseDouble(Order.Order.mq10.getText());
			Double allprice = (mi*mq)+(mp1*mq1)+(mp2*mq2)+(mp3*mq3)+(mp4*mq4)+(mp5*mq5)+(mp6*mq6)+(mp7*mq7)+(mp8*mq8)+(mp9*mq9)+(mp10*mq10);*/
			
			
			String name = r.getTextFieldInput();
		    r.setTextReceipt( "                                                                 -- RECEIPT --\n\n                          " +
		            "                           CUSTOMER NAME:    " + name + "\n\n          " + 
		            "                        " + Order.Order.or.getText() +
		            "                           " + Order.Order.mi.getText() +
		            "                           " + Order.Order.mq.getText() + 
		            "\n\n" +
		            "                                 " + Order.Order.or1.getText() +
		            "                            " + Order.Order.mp1.getText() +
		            "                      " + Order.Order.mq1.getText() + 
		            "\n\n" +
		            "                                 " + Order.Order.or2.getText() +
		            "                            " + Order.Order.mp2.getText() +
		            "                      " + Order.Order.mq2.getText() + 
		            "\n\n" +
		            "                                 " + Order.Order.or3.getText() +
		            "                            " + Order.Order.mp3.getText() +
		            "                      " + Order.Order.mq3.getText() + 
		            "\n\n" +
		            "                                 " + Order.Order.or4.getText() +
		            "                            " + Order.Order.mp4.getText() +
		            "                      " + Order.Order.mq4.getText() + 
		            "\n\n" +
		            "                                 " + Order.Order.or5.getText() +
		            "                            " + Order.Order.mp5.getText() +
		            "                      " + Order.Order.mq5.getText() +
		            "\n\n" +
		            "                                 " + Order.Order.or6.getText() +
		            "                            " + Order.Order.mp6.getText() +
		            "                      " + Order.Order.mq6.getText() + 
		            "\n\n" +
		            "                                 " + Order.Order.or7.getText() +
		            "                            " + Order.Order.mp7.getText() +
		            "                      " + Order.Order.mq7.getText() + 
		            "\n\n" +
		            "                                 " + Order.Order.or8.getText() +
		            "                            " + Order.Order.mp8.getText() +
		            "                      " + Order.Order.mq8.getText() + 
		            "\n\n" +
		            "                                 " + Order.Order.or9.getText() +
		            "                            " + Order.Order.mp9.getText() +
		            "                      " + Order.Order.mq9.getText() + 
		            "\n\n" +
		            "                                 " + Order.Order.or10.getText() +
		            "                            " + Order.Order.mp10.getText() +
		            "                      " + Order.Order.mq10.getText() +  "\n\n" +
		            /*"                                                             TOTAL PRICE:    " + allprice + "\n\n" +*/
		            "                                                                -- THANK YOU! --          " );
		    
		    
			
			
		}
	}
	
	

}
