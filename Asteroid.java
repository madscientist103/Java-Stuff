

package asteroid;

import blobfx.PolyBlob;
import java.awt.Point;
import blobfx.BlobUtils;

/**
 * This class will contain the constructor method for instantiating
 * an "asteroid" object for use in the SandBox graphics environment.
 */
public class Asteroid extends PolyBlob {

	/**
	 * The constructor takes three parameters: the x and y velocity 
	 * vector values as integers and a double value for the rotation.
	 */
	public Asteroid(int idx, int jdx, double rot) {
        
		// Invoke the PolyBlob constructor using the rotation
		// input and specify the starting location for the
		// object so that it will be created outside the
		// SandBox:
		super(-100, -100, rot);

		// Utilize the inherited setDelta method using the
		// velocity vector inputs.
		setDelta(idx, jdx);

		// Randomly set the number of sides for the asteroid to an
		// integer value between 5 and 9.
		int sides = 5 + (int)(Math.random() * 5);

		// Determine the spacial region size each vertex of the
		// asteroid should occupy. (Note: the number of sides is
		// equivalent to the number of vertices.)		
		double region = (2 * Math.PI) / sides;
		
		// Create an array for the distance of each vertex from
		// the origin. 
		int[] distance = new int[sides];

		// Create an array for the angle of each vertex above the
		// x axis.
		double[] angle = new double[sides];

		// Create two arrays for the x and y coordinates of the vertices.		
		int[] x = new int[sides];
		int[] y = new int[sides];
		

		// Iterate once for each vertex:
		for (int i = 0; i < sides; i ++){

			// Randomly assign an angle to each vertex using the
			// following formula:
			angle[i] = (i * region) + (Math.random() * region);

			// Randomly assign a distance between 5 and 15 to each vertex:
			distance[i] = 5 + (int)(Math.random() * 11);

			// Create a point object using the "rotatePoint" method with
			// the previously determined distance and angle values as
			// parameters.
			Point point = BlobUtils.rotatePoint(distance[i], angle[i]);

			// Store the x and y coordinate values into their respective
			// arrays.
			x[i] = (int)point.getX();
			y[i] = (int)point.getY();

		}

		// After all coordinate values have been stored in their arrays, supply
		// the "setPolyGon" method with the arrays to complete instantiation of
		// the asteroid object.
		setPolygon(x,y);
    }
    
}
