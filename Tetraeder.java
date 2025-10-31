import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;

import matrix.Matrix;
public class Tetraeder {





	// Our basic, non-transformed points defining the three triangle corners
	private float[][] p_;
	// The colors used to draw the three corners
	private Color[] colors_;

	
	public Tetraeder(float x, float y,float extent)
	{
		// The x_extent/y_extent specify the x-component/y-component of the vector, that defines the
		//  lower left corner of the triangle in object coordinates
		
		
		float x_extent = 0.866F * extent;
		float y_extent = -0.5F * extent;
		float z_extent = -1.5F * extent;
		

		// Create the four points of the tetraeder
		p_ = new float[][]{
			{0,extent,0,1},
			{x_extent, y_extent, 0, 1},
			{-x_extent, y_extent, 0, 1},
			{0,0,z_extent, 1}
		};
		
		// Initialize the colors to use for the three corners
		colors_ = new Color[] {
			Color.RED,
			Color.GREEN,
			Color.BLUE,
			Color.ORANGE
		};
	}

	public void draw(Graphics2D g2d, float[][] model)
	{
		// Create a new float array that houses the 3 transformed points
		float[][] transformed = new float[4][4];

		// Transform the points by multiplying the points with the model matrix
		for (int i = 0; i < 4; ++i)
			transformed[i] = Matrix.matMult(model, p_[i]);
		
		// Draw the triangles edges
		g2d.setColor(Color.BLACK);
		for (int i = 0; i < 4; ++i)
		{
			float[] p0 = transformed[i];
			float[] p1 = transformed[(i + 1) % 4];
			
			Line2D.Float line = new Line2D.Float(p0[0], p0[1], p1[0], p1[1]);
			// The basic stroke defines the line width with which the lines are drawn
			g2d.setStroke(new BasicStroke(2.5F));
			g2d.draw(line);
			
			
		}
		for (int i = 0; i < 4; ++i)
		{
			float[] p0 = transformed[i];
			float[] p1 = transformed[(i + 2) % 4];
			
			Line2D.Float line = new Line2D.Float(p0[0], p0[1], p1[0], p1[1]);
			// The basic stroke defines the line width with which the lines are drawn
			g2d.setStroke(new BasicStroke(2.5F));
			g2d.draw(line);
			
		}
		// Draw the triangle corners
		for (int i = 0; i < 4; ++i)
		{
			Ellipse2D.Float point = new Ellipse2D.Float(transformed[i][0] - 5, transformed[i][1] - 5, 10, 10);
			g2d.setColor(colors_[i]);
			g2d.fill(point);
		}
		
		
	}
}
