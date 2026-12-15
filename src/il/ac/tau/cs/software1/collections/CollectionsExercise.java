package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> charToStringCountMap = new java.util.HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				char c = entry.getKey();
				for (String s : entry.getValue()) {
					if (!charToStringCountMap.containsKey(c))
					{
						charToStringCountMap.put(c, new java.util.HashMap<>());
						charToStringCountMap.get(c).put(s, 1);
					}
					else
					{
						if (!charToStringCountMap.get(c).containsKey(s))
						{
							charToStringCountMap.get(c).put(s, 1);
						}
						else
						{
							charToStringCountMap.get(c).put(s, charToStringCountMap.get(c).get(s) + 1);
						}
						
					}
				}
			}
		}
		Map <Character, Integer> finalMap = new java.util.HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : charToStringCountMap.entrySet())
		{
			int maxCount = 0;
			for (Map.Entry<String, Integer> innerEntry : entry.getValue().entrySet())
			{
				if (innerEntry.getValue() > maxCount)
				{
					maxCount = innerEntry.getValue();
				}
			}
			finalMap.put(entry.getKey(), maxCount);
		}
		return finalMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { 
		List<Integer> sortedList = new ArrayList<>(lst);
		Collections.sort(sortedList, new weirdComparator(p));
		return sortedList;
	}

	public static class weirdComparator implements Comparator<Integer>
	{
		public int p;
		public weirdComparator(int p)
		{
			this.p = p;
		}

		@Override
		public int compare(Integer a, Integer b)
		{
			if (a % p == b % p)
			{
				return 0;
			}
			else
			{
				if (Math.cos(a % p) < Math.cos(b % p))
				{
					return -1;
				}
				else
				{
					return 1;
				}
			}
		}
	}



}
