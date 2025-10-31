

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.JPanel;

public class DrawingPanel extends JPanel implements PropertyChangeListener
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// The model matrix used to transform all points
	private float[][] model_;
	
	// The model matrix used to transform the origin
	private float[][] model1_;
		
		
	// The triangle being shown
	//private Triangle t_;
	private Tetraeder tet_;
	private coordin coordin_;

	DrawingPanel()
	{
		// Initialize the model matrix with the identity matrix, to avoid nullptr exceptions
		model_ = RotationController.identity();
		
		// Initialize the model matrix with the identity matrix, to avoid nullptr exceptions
		model1_ = RotationController.identity();
				
				
		setBackground(Color.WHITE);
		// Create a new triangle that will later be drawn to the panel
		//t_ = new Triangle(0, 0, 25);
		tet_= new Tetraeder(0,0,25);
		coordin_= new coordin(1,1,1);

		// Set the minimum , max and preferred width of the drawing panel
		Dimension d = new Dimension(800, 800);
		setMinimumSize(d);
		setPreferredSize(d);
		setMaximumSize(d);
	}

	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		// Get the current width and height of the drawing panel for later use
		int width = getSize().width;
		int height = getSize().height;

		// Cast our graphics context to a graphics 2d context
		// This allows us to draw 2D shapes with it
		Graphics2D g2d = (Graphics2D) g;
		// Shift the origin into the middle of the drawing panel instead of its left top corner
		g2d.translate(width / 2, height / 2);
		// And scale the y-axis by -1 to compensate for the coordinate system orientation
		g2d.scale(1, -1);

		// Draw the two coordinate axis
		g2d.setColor(Color.RED);
		g2d.drawLine(-width / 2, 0, width / 2, 0);
		g2d.setColor(Color.GREEN);
		g2d.drawLine(0, -height / 2, 0, height / 2);
		
		// And lastly draw the triangle
		tet_.draw(g2d,model_);
		coordin_.draw(g2d,model1_);
	}

	@Override
	public void propertyChange(PropertyChangeEvent evt)
	{
		// React to property changes of the model property
		if (evt.getPropertyName().equals("model"))
			model_ = (float[][]) evt.getNewValue();
		if (evt.getPropertyName().equals("model1"))
			model1_ = (float[][]) evt.getNewValue();
		
		
		// Call the repaint method to let the drawing panel know, that something changed
		//  and it should redraw the triangle
		repaint();		
	}

}
