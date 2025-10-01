package enumtest;

public class enumTest {

	private static void travel_report(Planets p){

		switch(p){

			case EARTH:
				System.out.println("We are going to Earth");
				break;

			case MARS:
				System.out.println("We are going to Mars");
				break;

			case VENUS:
				System.out.println("We are going to Venus");
				break;

		}

	}

	public static void main(String[] args){

		travel_report(Planets.EARTH);
	}

}


