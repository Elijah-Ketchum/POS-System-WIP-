package posUi;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class SessionEndPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;

	/**
	 * Create the panel.
	 */
	public SessionEndPanel() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Session Summary");
		lblNewLabel.setBounds(166, 52, 101, 23);
		add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Cashier");
		lblNewLabel_1.setBounds(36, 95, 64, 23);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Register");
		lblNewLabel_2.setBounds(36, 115, 64, 23);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Number Sales:");
		lblNewLabel_3.setBounds(36, 143, 77, 23);
		add(lblNewLabel_3);
		
		JLabel lblNewLabel_3_1 = new JLabel("Total Sales:");
		lblNewLabel_3_1.setBounds(36, 164, 77, 23);
		add(lblNewLabel_3_1);
		
		JLabel lblNewLabel_3_2 = new JLabel("Enter Cash:");
		lblNewLabel_3_2.setBounds(36, 185, 77, 23);
		add(lblNewLabel_3_2);
		
		JLabel lblNewLabel_3_3 = new JLabel("Cash Count Diff:");
		lblNewLabel_3_3.setBounds(36, 208, 101, 23);
		add(lblNewLabel_3_3);
		
		JLabel lblNewLabel_3_4 = new JLabel("Number + Name");
		lblNewLabel_3_4.setBounds(97, 95, 116, 23);
		add(lblNewLabel_3_4);
		
		JLabel lblNewLabel_3_4_1 = new JLabel("Number");
		lblNewLabel_3_4_1.setBounds(107, 115, 116, 23);
		add(lblNewLabel_3_4_1);
		
		textField = new JTextField();
		textField.setBounds(123, 148, 56, 14);
		add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(123, 169, 56, 14);
		add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(123, 190, 56, 14);
		add(textField_2);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(123, 213, 56, 14);
		add(textField_3);
		
		JButton btnEnd = new JButton("End Session");
		btnEnd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"End Session\" Button clicked");
			}
		});
		btnEnd.setBounds(175, 249, 122, 16);
		add(btnEnd);

	}

}
