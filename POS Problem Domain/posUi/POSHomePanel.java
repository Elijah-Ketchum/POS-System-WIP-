package posUi;

import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;

import posPD.Store;

public class POSHomePanel extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public POSHomePanel(JFrame currentFrame, Store myStore) {
		setLayout(null);
		
		JLabel lblStoreName = new JLabel(myStore.getName());
		lblStoreName.setFont(new Font("Old English Text MT", Font.PLAIN, 24));
		lblStoreName.setHorizontalAlignment(SwingConstants.CENTER);
		lblStoreName.setBounds(119, 54, 211, 41);
		add(lblStoreName);
		
	}

}
