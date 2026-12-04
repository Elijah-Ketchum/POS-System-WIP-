package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;

import posPD.Store;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

public class EditRegisterPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;

	/**
	 * Create the panel.
	 */
	public EditRegisterPanel() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Edit Register");
		lblNewLabel.setBounds(146, 48, 124, 37);
		add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Register Number:");
		lblNewLabel_1.setBounds(63, 122, 92, 19);
		add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setBounds(184, 125, 56, 14);
		add(textField);
		textField.setColumns(10);
		
		JButton btnSave = new JButton("Save");
		btnSave.setBounds(71, 235, 68, 16);
		add(btnSave);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.setBounds(202, 236, 68, 16);
		add(btnCancel);

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}

}
