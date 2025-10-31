

import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JSlider;

public class ComplexSlider extends JPanel
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// A Complex slider is basically just a normal slider, wrapped in a panel, that calls a specific function when
	// it changes its value
	ComplexSlider(String text, int min, int max, int value, RotationController controller, SliderChangeFunc func)
	{
		// Create a new titled border that displays the text and the current value
		setBorder(BorderFactory.createTitledBorder(text + ": " + value));
		setLayout(new BorderLayout());

		// Create the slider and add a change listener to it
		JSlider slider = new JSlider(min, max, value);
		slider.addChangeListener(evt -> {
			// Get the current value for the slider
			int currValue = ((JSlider) evt.getSource()).getValue();
			// Update the border text by creating a new border
			setBorder(BorderFactory.createTitledBorder(text + ": " + currValue));
			// And call the functional interface that was passed in the constructor with the current value
			func.call(currValue);
		});
		add(slider, BorderLayout.CENTER);
	}

}

// A functional interface that is used by the complex slider in ints change listener
interface SliderChangeFunc
{
	public void call(float value);
}
