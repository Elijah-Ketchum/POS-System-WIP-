package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;

import posPD.Store;

public class ReportDailySalesPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 * @param theStore 
	 * @param currentFrame 
	 */
	public ReportDailySalesPanel(JFrame currentFrame, Store theStore) {

	}
	
	public void returnToPOSHome(JFrame currentFrame, Store theStore) {
		currentFrame.getContentPane().removeAll();
		currentFrame.getContentPane().add(new POSHomePanel(currentFrame, theStore));
		currentFrame.getContentPane().revalidate();
	}

}
