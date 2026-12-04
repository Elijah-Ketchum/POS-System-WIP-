package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;

import posPD.Store;
import javax.swing.JLabel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextField;

public class SessionStartPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Create the panel.
	 * @param theStore 
	 * @param currentFrame 
	 */
	public SessionStartPanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Login");
		lblNewLabel.setBounds(175, 69, 41, 14);
		add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Cashier Number:");
		lblNewLabel_1.setBounds(69, 113, 92, 21);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Register Number:");
		lblNewLabel_1_1.setBounds(69, 145, 92, 21);
		add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("StartingCash");
		lblNewLabel_1_2.setBounds(69, 177, 92, 21);
		add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Cashier Number:");
		lblNewLabel_1_3.setBounds(69, 209, 92, 21);
		add(lblNewLabel_1_3);
		
		JButton btnLogin = new JButton("Login");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Login\" Button clicked");
			}
		});
		btnLogin.setBounds(115, 251, 68, 16);
		add(btnLogin);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cancel\" Button clicked");
			}
		});
		btnCancel.setBounds(233, 252, 68, 16);
		add(btnCancel);
		
		JComboBox comboBoxCashierNum = new JComboBox();
		comboBoxCashierNum.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Cashier Number\" Combo Box clicked");
			}
		});
		comboBoxCashierNum.setBounds(188, 112, 83, 21);
		add(comboBoxCashierNum);
		
		JComboBox comboBoxRegNum = new JComboBox();
		comboBoxRegNum.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Register Number\" Button clicked");
			}
		});
		comboBoxRegNum.setBounds(188, 145, 83, 21);
		add(comboBoxRegNum);
		
		textField = new JTextField();
		textField.setBounds(198, 181, 56, 14);
		add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(198, 213, 56, 14);
		add(textField_1);
		textField_1.setColumns(10);

	}
}
