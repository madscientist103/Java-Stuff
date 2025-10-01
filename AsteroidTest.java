

package asteroid;

import blobfx.SandBox;
import blobfx.SandBoxMode;

/*
 * The purpose of this class is to provide a main method
 * for creating instances of the "Asteroid" class for use
 * in the "SandBox" environment.
 */
public class AsteroidTest {
    
    // The main method will create an instance of the "SandBox"
    // environment and 20 instances of the "Asteroid" class.
    public static void main(String[] args){
        
	// Create a new sandbox, specify the mode to "flow" and
	// the frame rate to 15 fps.
        SandBox the_sandbox = new SandBox();
        the_sandbox.setSandBoxMode(SandBoxMode.FLOW);
        the_sandbox.setFrameRate(66);
        
        // Variables to use in the "Asteroid" constructor.
        int idx, jdx;
        double rot;
        
	// We will iterate 20 times to create 20 "Asteroid" instances.
        for (int i = 0; i < 20; i ++){
            
	    // This loop will ensure that idx is not 0.
            while(true){
                
		// idx should be a value between -3 and 3, but not 0.
                idx = (int)(Math.random() * 7) - 3;
                
	 	// The loop will continue if idx is 0.
                if (idx != 0)
                    break;
            }
            
	    // This loop will ensure that jdx is not 0.
            while(true){
                
		// jdx should be a value between -3 and 3, but not 0.
                jdx = (int)(Math.random() * 7) - 3;
                
		// The loop will continue if jdx is 0.
                if (jdx != 0)
                    break;
            }
            
	    // "Test" will be randomly selected as a 0 or 1.
            int test = (int)(Math.random() * 2);
            
	    // We will set "rot" as -.1 or .1 with equal probability
	    // based on the even divisibility of our test value.
            if (test % 2 == 0)
                rot = ((double)(1))/10;
            
            else
                rot = 0 - ((double)(1))/10;
         
	    // Create a new "Asteroid" with the obtained random parameters.
            Asteroid asteroid = new Asteroid(idx, jdx, rot);
            
	    // Add the new asteroid to the sandbox environment.
            the_sandbox.addBlob(asteroid);
            
        }
        
	// After all asteroids have been added, run the sandbox.
        SandBox.simulate(the_sandbox);
    }
}
