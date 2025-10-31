

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MatrixPanel extends JPanel implements PropertyChangeListener
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	JLabel[] labels_;
	String property_;

    public MatrixPanel(String name, String property)
	{
		// Create a new panel that display the values of the matrix components
		property_ = property;

		// Create a titled border with the given name
		setBorder(BorderFactory.createTitledBorder(name));
		setLayout(new GridBagLayout());
		// Create the 16 labels and place them in the grid bag layout
		labels_ = new JLabel[16];
		for (int i = 0; i < 4; ++i)
		{
			for (int j = 0; j < 4; ++j)
			{
				labels_[i * 4 + j] = new JLabel();
				// The grid-bag-constraints seem really complex at first, but every attribute has a
				//  specific use. For further information look here: https://docs.oracle.com/javase/tutorial/uiswing/layout/gridbag.html
				add(labels_[i * 4 + j], new GridBagConstraints(
					i, j,
					1, 1,
					0, 0,
					GridBagConstraints.CENTER,
					GridBagConstraints.BOTH,
					new Insets(2, 2, 2, 2),
					2, 2));
			}
		}

		// Update the values,  let the panels show the identity matrix
		updateValues(RotationController.identity());

		// Set a fixed size for the matrix panel
		Dimension d = new Dimension(175, 125);
		setMinimumSize(d);
		setPreferredSize(d);
		setMaximumSize(d);
    }

	private void updateValues(float[][] matrix)
	{
		// Update the values in the labels
		for (int i = 0; i < 4; ++i)
			for (int j = 0; j < 4; ++j)
				// We need to address them with j first and then i, because the labels
				//  where initialized by columns and not by rows where as the matrix values
				//  are addressed rows first, columns second
				labels_[j * 4 + i].setText(String.format("%.2f", matrix[i][j]));
	}

	@Override
	public void propertyChange(PropertyChangeEvent evt)
	{
		// React only to property change events that match the property given in the constructor
		if (evt.getPropertyName().equals(property_))
			// And update the labels with the new matrix's values
			updateValues((float[][]) evt.getNewValue());
		
		// Revalidates the panel to accommodate new size requirements of the labels
		revalidate();
	}

}
