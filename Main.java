import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main {

	public static void main(String[] args) {
		// Create a new JFrame as per usual
				JFrame frame = new JFrame("Homogene Koordinaten");
				frame.setResizable(false);
				frame.setLocation(0, 0);
				frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

				// Use a box layout for the frame, so that the matrix-panels are shown side by side with the drawing panel
				frame.getContentPane().setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.X_AXIS));

				// Create the new container for the rotation matrix panels
				JPanel rotationContainer = new JPanel();
				rotationContainer.setLayout(new BoxLayout(rotationContainer, BoxLayout.Y_AXIS));
				frame.add(rotationContainer);
				
				// Create our drawing panel
				DrawingPanel drawingPanel = new DrawingPanel();
				frame.add(drawingPanel);
				
				JPanel rotationContainer1 = new JPanel();
				rotationContainer1.setLayout(new BoxLayout(rotationContainer1, BoxLayout.Y_AXIS));
				frame.add(rotationContainer1);

				// Create a new matrix panel for all matrices
				MatrixPanel x_rotation_panel = new MatrixPanel("X Rotation", "x_rotation");
				rotationContainer.add(x_rotation_panel);

				MatrixPanel z_rotation_panel = new MatrixPanel("Z Rotation", "z_rotation");
				rotationContainer.add(z_rotation_panel);

				MatrixPanel y_rotation_panel = new MatrixPanel("Y Rotation", "y_rotation");
				rotationContainer.add(y_rotation_panel);
				
				
				MatrixPanel gesamt = new MatrixPanel("Gesamt", "gesamt");
				rotationContainer1.add(gesamt);
				
				
				MatrixPanel transX_panel = new MatrixPanel("Translation", "x_trans");
				rotationContainer1.add(transX_panel);
				
				MatrixPanel all_rotation_panel = new MatrixPanel("Rotation", "all_rotation");
				rotationContainer1.add(all_rotation_panel);
				
				MatrixPanel scale_panel = new MatrixPanel("Scale", "scale");
				rotationContainer1.add(scale_panel);
				
				MatrixPanel centrumX_panel = new MatrixPanel("Zentrum", "x_centrum");
				rotationContainer1.add(centrumX_panel);		
				
				MatrixPanel coordin_panel = new MatrixPanel("Rück", "coord_trans");
				rotationContainer.add(coordin_panel);
				
				
				// Pack the frame: This results in the frame taking the exact size necessary for all its child-components
				//  to be shown at their respective sizes
				frame.pack();
				// Show the frame
				frame.setVisible(true);

				// Create our rotation controller
				RotationController controller = new RotationController();
				// And register the drawing panel as well as the rotation panels as property change listeners
				controller.addPropertyChangeListener(drawingPanel);
				controller.addPropertyChangeListener(x_rotation_panel);
				controller.addPropertyChangeListener(z_rotation_panel);
				controller.addPropertyChangeListener(y_rotation_panel);
				controller.addPropertyChangeListener(scale_panel);
				controller.addPropertyChangeListener(centrumX_panel);
				controller.addPropertyChangeListener(transX_panel);
				controller.addPropertyChangeListener(coordin_panel);
				controller.addPropertyChangeListener(all_rotation_panel);
				controller.addPropertyChangeListener(gesamt);							

	}

}
