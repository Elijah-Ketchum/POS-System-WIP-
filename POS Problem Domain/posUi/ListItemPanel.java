package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;

import posPD.Store;
import javax.swing.JLabel;
import javax.swing.JList;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class ListItemPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 * @param theStore 
	 * @param currentFrame 
	 */
	public ListItemPanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		JLabel lblHeader = new JLabel("Select Item");
		lblHeader.setBounds(154, 39, 115, 22);
		add(lblHeader);
		
		JList list = new JList();
		list.setBounds(119, 89, 189, 86);
		add(list);
		
		JButton btnEdit = new JButton("Edit");
		btnEdit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Edit\" Button clicked");
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnEdit.setBounds(87, 215, 68, 16);
		add(btnEdit);
		
		JButton btnAdd = new JButton("Add");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Add\" Button clicked");
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnAdd.setBounds(177, 216, 68, 16);
		add(btnAdd);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Delete\" Button clicked");
				
				returnToPOSHome(currentFrame, theStore);
			}
		});
		btnDelete.setBounds(264, 216, 68, 16);
		add(btnDelete);

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}

}
