

package blobsim;

import blob.Blob;
import blob.SandBox;

/**
 * This class is utilized to exercise the methods
 * provided by the "Blob" and "SandBox" classes.
 */

public class BlobSim {

    /**
     * The main function calls upon the "Blob" and "SandBox" 
     * classes to create 20 random instances 
     * of "Blob" within an instance of the 
     * "SandBox" environment.
     *  
     */
    public static void main(String[] args) {
        
        // Create an instance of "SandBox".
        SandBox the_Sandbox = new SandBox();
        
        // Utilize a for loop to iterate 20 times, creating
        // a new "Blob" instance with the "init_Blob" function
        // during every iteration and add the new blob to the
        // SandBox.
        for (int i = 0; i < 20; i++){
            
            Blob the_Blob = init_Blob();
            the_Sandbox.addBlob(the_Blob);
            
        }
        
        // Run the SandBox.
        SandBox.simulate(the_Sandbox);
    }
    
    /**
     * init_Blob takes in no parameters, creates an
     * instance of the "Blob" class initialized with
     * random values and returns the blob to the parent
     * function. 
     */
    public static Blob init_Blob() {
        
        // x and y are integer values between
        // 0 and 400 and represent the starting
        // coordinates for a new blob.
        int x = (int)(401 * Math.random());
        int y = (int)(401 * Math.random());
        
        // x_Vec and y_Vec are integer values between
        // -4 and 4 and represent the motion vectors
        // of the new blob.
        int x_Vec = (int)(9 * Math.random()) - 4;
        int y_Vec = (int)(9 * Math.random()) - 4;
        
        // size is an integer value between 10 and 40
        // and represents the size of the new blob.
        int size = 10 + (int)(31 * Math.random());
        
        // The new blob is initialized with the above values
        // and returned to the parent function.
        Blob the_Blob = new Blob(x,y,x_Vec,y_Vec,size);
        return the_Blob;
    }
    
}
