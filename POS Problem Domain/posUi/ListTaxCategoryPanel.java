package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;

import posPD.Store;
import posPD.TaxCategory;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;

public class ListTaxCategoryPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private JButton btnAdd;
	private JButton btnEdit;
	private JButton btnDelete;

	/**
	 * Create the panel.
	 */
	public ListTaxCategoryPanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		// setPreferredSize(new Dimension(450, 300));
		
		JLabel lblNewLabel = new JLabel("Tax Category Edit");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(163, 35, 123, 30);
		add(lblNewLabel);
		
		// Get the Tax Categories from the PD and add them to the listModel,
		// then associate the listModel with the JList, list.
		DefaultListModel<TaxCategory> listModel = new DefaultListModel<TaxCategory>();
		listModel.addAll(theStore.getTaxCategories().values());
		JList<TaxCategory> list = new JList<TaxCategory>(listModel);
		list.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				System.out.println("\"List\" Button Clicked");
				
				TaxCategory tc = list.getSelectedValue();
				
				if (tc != null) {
					
					btnEdit.setEnabled(true);
					
					if (theStore.isTaxCatUsed(tc)) {
						btnDelete.setEnabled(false);
					} else {
						btnDelete.setEnabled(true);
					}
					
				} else {
					btnEdit.setEnabled(false);
					btnDelete.setEnabled(false);
				}
				
			}
		});
		list.setBounds(131, 78, 187, 121);
		add(list);
		
		// ADD
		btnAdd = new JButton("Add");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Add\" Button Clicked");
				
				TaxCategory aTc = new TaxCategory();
				currentFrame.getContentPane().removeAll();
				currentFrame.getContentPane().add(new EditTaxCategoryPanel(currentFrame, theStore, aTc, true));
				currentFrame.getContentPane().revalidate();
			}
		});
		btnAdd.setBounds(61, 236, 68, 16);
		add(btnAdd);
		
		// EDIT
		btnEdit = new JButton("Edit");
		btnEdit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Edit\" Button Clicked");
				
				TaxCategory aTc = list.getSelectedValue();
				currentFrame.getContentPane().removeAll();
				currentFrame.getContentPane().add(new EditTaxCategoryPanel(currentFrame, theStore, aTc, false));
				currentFrame.getContentPane().revalidate();
			}
		});
		btnEdit.setBounds(190, 236, 68, 16);
		add(btnEdit);
		
		// DELETE
		btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("\"Delete\" Button Clicked");
			}
		});
		btnDelete.setBounds(319, 236, 68, 16);
		add(btnDelete);
		
		btnEdit.setEnabled(false);
		btnDelete.setEnabled(false);
	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}

}
