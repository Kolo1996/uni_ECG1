
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import matrix.Matrix;

public class coordin {

	// Our basic, non-transformed points defining the three triangle corners
	private float[][] p1_;
	

	
	public coordin(float x, float y,float z)
	{
		

		// Create the three points of the triangle
		p1_ = new float[][]{
			{1,0,0,x},
			{0, 1, 0, y},
			{0, 0, 1, z},
			{0, 0, 0, 1}
		};
		
	}

	public void draw(Graphics2D g2d, float[][] model1)
	{
		float[][] transformed = new float[3][4];

		// transform the points by multiplying the points with the model matrix
		for (int i = 0; i < 3; ++i)
			transformed[i] = Matrix.matMult(model1, p1_[i]);
		
		
		Ellipse2D.Float pointer = new Ellipse2D.Float(transformed[1][0] - 5, transformed[1][1] - 5, 10, 10);
		g2d.setColor(Color.BLUE);
		g2d.fill(pointer);
		
		
		
	}

}
