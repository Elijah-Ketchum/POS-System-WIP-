package posUi;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import posPD.Store;
import javax.swing.JLabel;
import javax.swing.JList;

public class ListRegisterPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 * @param theStore 
	 * @param currentFrame 
	 */
	public ListRegisterPanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Select Register");
		lblNewLabel.setBounds(174, 53, 97, 27);
		add(lblNewLabel);
		
		JList list = new JList();
		list.setBounds(146, 102, 175, 85);
		add(list);
		
		JButton btnAdd = new JButton("Add");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Add\" Button clicked");
			}
		});
		btnAdd.setBounds(103, 229, 68, 16);
		add(btnAdd);
		
		JButton btnEdit = new JButton("Edit");
		btnEdit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Edit\" Button clicked");
			}
		});
		btnEdit.setBounds(213, 229, 68, 16);
		add(btnEdit);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Delete\" Button clicked");
			}
		});
		btnDelete.setBounds(308, 230, 68, 16);
		add(btnDelete);

	}

}
