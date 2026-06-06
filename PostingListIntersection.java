import java.util.*;

public class PostingListIntersection {

    // Function to find the intersection of two sorted posting lists
    public static List<Integer> intersect(List<Integer> list1, List<Integer> list2) {

        // Stores the common document IDs
        List<Integer> result = new ArrayList<>();

        // Two pointers for traversing both lists
        int i = 0;
        int j = 0;

        // Continue until one of the lists is exhausted
        while (i < list1.size() && j < list2.size()) {

            int doc1 = list1.get(i);
            int doc2 = list2.get(j);

            // If both document IDs are equal, add to result
            if (doc1 == doc2) {
                result.add(doc1);
                i++;
                j++;
            }

            // Move pointer of smaller value forward
            else if (doc1 < doc2) {
                i++;
            } else {
                j++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        // Posting list for term "machine"
        List<Integer> list_machine =
                Arrays.asList(1, 4, 7, 12, 15, 20, 24, 30);

        // Posting list for term "learning"
        List<Integer> list_learning =
                Arrays.asList(2, 4, 8, 12, 18, 24, 30);

        // Posting list for term "tutorial"
        List<Integer> list_tutorial =
                Arrays.asList(4, 6, 9, 12, 17, 24, 30, 35);

        // Step 1: Intersect machine and learning lists
        List<Integer> machineLearning =
                intersect(list_machine, list_learning);

        // Step 2: Intersect the result with tutorial list
        List<Integer> finalResult =
                intersect(machineLearning, list_tutorial);

        // Display original posting lists
        System.out.println("Posting Lists:");
        System.out.println("Machine  : " + list_machine);
        System.out.println("Learning : " + list_learning);
        System.out.println("Tutorial : " + list_tutorial);

        // Display intermediate result
        System.out.println("\nIntersection of Machine and Learning:");
        System.out.println(machineLearning);

        // Display final intersection result
        System.out.println("\nFinal Intersection (Machine AND Learning AND Tutorial):");
        System.out.println(finalResult);

        // Time Complexity Information
        System.out.println("\nTime Complexity: O(|L1| + |L2| + |L3|)");
    }
}
