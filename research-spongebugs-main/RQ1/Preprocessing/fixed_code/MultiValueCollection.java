The main issue is in the line `for (int n : distNumberMap.keySet())` where you are iterating over the keys of the map. Since `distNumberMap.keySet()` returns a set, you need to iterate over it and collect the values.


public void printMobileNumbersByDistance(TreeMap<Integer,LinkedList<Integer>> distNumberMap)
{
    LinkedList<Integer> list;
    for(Integer key : distNumberMap.keySet())
        {
            list=distNumberMap.get(key);
            Collections.sort(list); // Add this line if mobileNo needs to be sorted for a given distance
            System.out.println("key " + key + " value " + list);
        }
}


This should fix the issue and ensure that you iterate over the keys of the map correctly and collect the values.