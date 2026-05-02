package practices;

import java.util.HashMap;
import java.util.Map;

public class StringEx2 {

	public static void main(String[] args) {

		String s1 = "Hello car car Hello a India to to India to car to";

		String[] words = s1.split(" ");

		// adds all words into a map
		// we also check whether the word is already in map!

		Map<String, String> wordMap = new HashMap<>();
		Map<String, String> printedMap = new HashMap<String, String>();

		for (int i = 0; i < words.length; i++) {
			String wordUpperCase = words[i].toUpperCase();

			if (wordMap.get(wordUpperCase) != null) {
				if(printedMap.get(wordUpperCase)==null) {
					System.out.println("Repeated word ::" + wordUpperCase);
					printedMap.put(wordUpperCase, wordUpperCase);
				}
				
			} else {
				wordMap.put(wordUpperCase, wordUpperCase);
			}
		}

	}

}
