package types;

public class Lion extends Parentex {

	void care() {
		System.out.println("taking care of cub");
        System.out.println("hunting another animal");
	}

	public static void main(String[] args) {
		Lion l = new Lion();
		l.hunt();
	}
}
