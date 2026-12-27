package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<Character, Map<String, Integer>>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				Map<String, Integer> stringCounts =
						counts.computeIfAbsent(key, k -> new HashMap<String, Integer>());
				for (String value : entry.getValue()) {
					stringCounts.put(value, stringCounts.getOrDefault(value, 0) + 1);
				}
			}
		}
		Map<Character, Integer> result = new HashMap<Character, Integer>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			int maximum = 0;
			for (Integer count : entry.getValue().values()) maximum = Math.max(maximum, count);
			result.put(entry.getKey(), maximum);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<Integer>(lst);
		Collections.sort(result, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		});
		return result;
	}
}
