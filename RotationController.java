

import javax.swing.BoxLayout;
import javax.swing.JFrame;

import matrix.Matrix;

public class RotationController extends JFrame
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	// Save all our matrices here
	float[][] x_rotation_;
	float[][] y_rotation_;
	float[][] z_rotation_;
	float[][] all_rotations_;
	
	float[][] x_centrum_;
	float[][] y_centrum_;
	float[][] z_centrum_;
	
	float[][] x_trans_;
	float[][] y_trans_;
	float[][] z_trans_;
	
	float[][] scale_;
	
	float[][] model_;
	float[][] origin_;
	float[][] originback_;
	

	RotationController()
	{
		// Configure the controller frame
		setResizable(false);
		setLocation(1200, 100);
		setLayout(new BoxLayout(this.getContentPane(), BoxLayout.Y_AXIS));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(300, 500);

		// Initialize all matrices with the identity matrix in the beginning
		x_rotation_ = identity();
		z_rotation_ = identity();
		y_rotation_ = identity();
		all_rotations_=identity();
		
		x_centrum_ = identity();
		y_centrum_ = identity();
		z_centrum_ = identity();
		
		z_trans_ = identity();
		y_trans_ = identity();
		x_trans_ = identity();
		
		scale_=identity();
		origin_=identity();
		originback_=identity();
		

		// Create the sliders that specify the rotation and other transformations
		add(new ComplexSlider("x Rotation", 0, 360, 0, this, this::updateXRotation));
		add(new ComplexSlider("z Rotation", 0, 360, 0, this, this::updateZRotation));
		add(new ComplexSlider("y Rotation", 0, 360, 0, this, this::updateYRotation));
		add(new ComplexSlider("Skalierung", 100, 500, 100, this, this::updateScale));
		add(new ComplexSlider("x Centrum", -250, 250, 0, this, this::updateXCenter));
		add(new ComplexSlider("y Centrum", -250,250, 0, this, this::updateYCenter));
		add(new ComplexSlider("z Centrum", -250,250, 0, this, this::updateZCenter));
		add(new ComplexSlider("x Trans",   -200,200, 0, this, this::updateXTrans));
		add(new ComplexSlider("y Trans", -250,250, 0, this, this::updateYTrans));
		add(new ComplexSlider("z Trans", -250,250, 0, this, this::updateZTrans));
		

		// Show the frame
		setVisible(true);
	}
	

	public void updateXRotation(float alpha)
	{
		// Create the rotation matrix for rotations around the x axis based on the alpha value
		float[][] rotation = identity();

		float cos = (float) Math.cos(Math.toRadians(alpha));
		float sin = (float) Math.sin(Math.toRadians(alpha));

		rotation[1][1] = cos;
		rotation[1][2] = -sin;
		rotation[2][2] = cos;
		rotation[2][1] = sin;

		// Save the new x rotation
		x_rotation_ = rotation;		
		// Compute the new model matrix
		computeModel();
		computeOrigin();
		// And fire the specific property change events
		firePropertyChange("x_rotation", null, x_rotation_);
		firePropertyChange("model", null, model_);
	}

	public void updateZRotation(float gamma)
	{
		// Z is analogous to the x rotation
		float[][] rotation = identity();

		float cos = (float) Math.cos(Math.toRadians(gamma));
		float sin = (float) Math.sin(Math.toRadians(gamma));

		rotation[0][0] = cos;
		rotation[0][1] = -sin;
		rotation[1][0] = sin;
		rotation[1][1] = cos;

		z_rotation_ = rotation;		
		computeModel();
		computeOrigin();
		firePropertyChange("z_rotation", null, z_rotation_);
		firePropertyChange("model", null, model_);
	}
	
	public void updateYRotation(float delta)
	{
		// Y is analogous to the x rotation
		float[][] rotation = identity();

		float cos = (float) Math.cos(Math.toRadians(delta));
		float sin = (float) Math.sin(Math.toRadians(delta));

		rotation[0][0] = cos;
		rotation[0][2] = sin;
		rotation[2][0] = -sin;
		rotation[2][2] = cos;

		y_rotation_ = rotation;		
		computeModel();
		computeOrigin();
		firePropertyChange("y_rotation", null, y_rotation_);
		firePropertyChange("model", null, model_);
	}
	
	public void allRotations()
	{
		all_rotations_=Matrix.matMult(x_rotation_, y_rotation_);
		all_rotations_=Matrix.matMult(all_rotations_, z_rotation_);
		firePropertyChange("all_rotation", null, all_rotations_);
		firePropertyChange("model", null, model_);
				
	}
	
	public void allBackorigin()
	{
		firePropertyChange("coord_trans", null, originback_);
		firePropertyChange("model", null, model_);
				
	}
	
 	public void updateScale(float scale)
	{
		// Create the rotation matrix for rotations around the x axis based on the alpha value
		float[][] rotation = identity();

		

		rotation[0][0] *= scale/100;
		rotation[1][1] *= scale/100;
		rotation[2][2] *= scale/100;


		// Save the new x rotation
		scale_ = rotation;		
		// Compute the new model matrix
		computeModel();
		
		
		// And fire the specific property change events
		firePropertyChange("scale", null, scale_);
		firePropertyChange("model", null, model_);
	}
	
	public void updateXCenter(float x)
	{
		// Moving to 
		float[][] rotation = identity();
		


		rotation[0][3] = x;
		


		x_centrum_[0][3]=rotation[0][3];
		
		
		
		
		computeOrigin();
		computeModel();
		
		firePropertyChange("x_centrum", null, x_centrum_);

		firePropertyChange("model1", null, origin_);
		firePropertyChange("scale", null, scale_);
		firePropertyChange("model", null, model_);
	}
	
	public void updateYCenter(float y)
	{
		// Y is analogous to the x rotation
		float[][] rotation = identity();
		//float[][] origin = identity();


		rotation[1][3] = y;
		
		
		
		
		x_centrum_[1][3]=rotation[1][3];
		
		
		computeOrigin();
		computeModel();
		firePropertyChange("x_centrum", null, x_centrum_);
		firePropertyChange("model1", null, origin_);
		firePropertyChange("scale", null, scale_);
		firePropertyChange("model", null, model_);
	}
	
	public void updateZCenter(float z)
	{
		// Y is analogous to the x rotation
		float[][] rotation = identity();



		rotation[2][3] = z;
		
		

		
		x_centrum_[2][3]=rotation[2][3];
		
		computeOrigin();
		computeModel();
		firePropertyChange("x_centrum", null, x_centrum_);
		firePropertyChange("model1", null, origin_);
		firePropertyChange("scale", null, scale_);
		firePropertyChange("model", null, model_);
	}
	
	public void updateXTrans(float x)
	{
		// Y is analogous to the x rotation
		float[][] rotation = identity();

		
		
		rotation[0][3] = x;
		


		x_trans_[0][3]=rotation[0][3]; 
		
		
		computeModel();
		computeOrigin();
		firePropertyChange("x_trans", null, x_trans_);
		firePropertyChange("model", null, model_);
	}
	
	public void updateYTrans(float y)
	{
		// Y is analogous to the x rotation
		float[][] rotation = identity();


		rotation[1][3] = y;


		x_trans_[1][3]=rotation[1][3]; 		
		computeModel();
		computeOrigin();
		firePropertyChange("x_trans", null, x_trans_);
		firePropertyChange("model", null, model_);
	}
	
	public void updateZTrans(float z)
	{
		// Y is analogous to the x rotation
		float[][] rotation = identity();


		rotation[2][3] = z;


		x_trans_[2][3]=rotation[2][3]; 		
		computeModel();
		computeOrigin();
		firePropertyChange("x_trans", null, x_trans_);
		firePropertyChange("model", null, model_);
	}
	
	public void mycurrMatrix()
	{
		firePropertyChange("gesamt", null, model_);
		firePropertyChange("model", null, model_);
				
	}
	
	
	private void computeOrigin() {
		//Our new Origin
		
		
		origin_ = Matrix.matMult(x_centrum_, y_centrum_);
		origin_ = Matrix.matMult(origin_, z_centrum_);
		

		float[][] bO;                
	    bO = new float[origin_.length][];

	    for(int i = 0; i<origin_.length; i++)
	    {
	        bO[i] = origin_[i].clone();
	    }

	    bO[0][3] *= -1;
	    bO[1][3] *= -1;
	    bO[2][3] *= -1;

	    originback_ = bO;
	    
	}

	private void computeModel()
	{
		// We need to compute our model matrix here, which is later applied to all the points we want to transform
		
		
		allRotations();	
		
		//Namensbezeichnung origin und originback verdreht
		
		model_ = Matrix.matMult(x_trans_,origin_);
		model_ = Matrix.matMult(model_, scale_);
		model_ = Matrix.matMult(model_, x_rotation_);
		model_ = Matrix.matMult(model_, y_rotation_);
		model_ = Matrix.matMult(model_, z_rotation_);
		model_ = Matrix.matMult(model_, originback_);
		
		allBackorigin();
		mycurrMatrix();
	}
	

	// Helper method to generate the identity matrix
	public static float[][] identity()
	{
		float[][] id = new float[4][4];
		for (int i = 0; i < 4; ++i)
		{
			for (int j = 0; j < 4; ++j)
			{
				if (i == j)
					id[i][j] = 1;
				else
					id[i][j] = 0;
			}
		}
		return id;
	}
	
}
