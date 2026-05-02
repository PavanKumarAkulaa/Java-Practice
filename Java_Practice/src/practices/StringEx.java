package practices;

public class StringEx {

	public static void main(String[] args) {

		String str = "Hello India";
		System.out.println(str.length());
		System.out.println(str.replace('H', 'L'));

		String s2 = "This is a   new new car car";
		// initial count of the words
		int count = 1;

		for (int i = 0; i < s2.length(); i++) {

			if ((s2.charAt(i) == ' ') && (s2.charAt(i + 1) != ' ')) {
				count++;

			}

		}
		System.out.println("Count of words in string :" + count);

		System.out.println("Count of letters in string :" + s2.length());

		int countt =1;
		for (int i = 0; i < s2.length(); i++) {

			if ((s2.charAt(i) != ' ')) {
				countt++;

			}

		}
		System.out.println("Count of letters in string :" + countt);

	}

}
