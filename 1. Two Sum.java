class Solution {
    public int[] twoSum(int[] a, int target) {
        Map<Integer,Integer> m = new HashMap<>();

        for(int i=0;i<a.length;i++){
            int y= target - a[i];

            if(m.containsKey(y)){
                return new int[]{m.get(y),i};
            }
            else{
                m.put(a[i],i);
            }
        }
        throw new IllegalArgumentException("No Match");
    }
}

/*
1. Create a HashMap: Initialize an empty map m to store numbers we have already seen as keys, and their array positions (indices) as values.
2. Loop through the array: Start checking each element a[i] one by one from index 0 to the end of the array.
3. Find the needed partner (y): For the current number a[i], calculate what other number is needed to reach the target using y = target - a[i].
4. Check if the partner exists: Look inside the map m to see if y has already been stored from an earlier step.
	• If found: Return an array containing the stored index of y (m.get(y)) and the current index i.
	• If not found: Save the current number a[i] and its index i into the map (m.put(a[i], i)) so future numbers can match with it.
5. Handle no solution: If the loop finishes without finding a matching pair, throw an exception ("No Match").



Time Complexity: O(n)

• Single loop: The for loop iterates through the array at most n times, visiting each element once.
• Fast lookups: Inside the loop, m.containsKey(y), m.get(y), and m.put(a[i], i) are all HashMap operations that take O(1) (constant) time on average.
• Total time: Doing O(1) work n times gives an overall time complexity of O(n). (Note: A brute-force nested loop approach would take O(n²) time.)

Space Complexity: O(n)

• Extra storage: You create a HashMap m to remember past elements.
• Worst-case memory: If the matching pair is at the very end of the array (or doesn't exist at all), the map will store up to n - 1 elements before finishing.
• Total space: Because the memory used grows linearly with the input size, the space complexity is O(n). (Note: You trade this extra memory to achieve the faster O(n) runtime.)
*/
