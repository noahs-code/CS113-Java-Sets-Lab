import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetOperations {
    public static void main(String args[]) {

        // 1.) Set Intialization and Basic Operations

        Set<String> fruitsSet = new HashSet<>();

        fruitsSet.add("Apple");
        fruitsSet.add("Orange");
        fruitsSet.add("Banana");
        fruitsSet.add("Grape");
        fruitsSet.add("Apple"); //Adds all the required String objects to the set, in the specified order.

        System.out.println("Here are the first fruits in the Fruits Set: " + fruitsSet); //When printing to the console, the HashSet will not print duplicates, because the duplicates cannot be inserted into the Set. Duplicate elements will return a false 'error'.
        System.out.println(); //Spacer

        // 2.) Exploring Set Functions

        // size() method usage
        System.out.println("The total number of items in the set is: " + fruitsSet.size()); //This prints the total number of individual UNIQUE objects within the set. Like the print message beforehand, it does not count duplicates.

        // isEmpty() method usage
        if (fruitsSet.isEmpty()) {
            System.out.println("The set is empty and does not contain any String objects."); //If true, it will print to the console this message indicating it is empty.
        } else {
            System.out.println("The set does contain String objects, and is not empty."); //If false, meaning the set does have objects in it, it will print this message to indicate it is NOT empty
        }

        // contains() method usage
        if (fruitsSet.contains("Apple")) {
            System.out.println("The set contains Strings that contain the data 'Apple'."); //prints this message if the set contains "Apple" strings in it.
        } else {
            System.out.println("The set does not contain any 'Apple' Strings."); //Will print this message if the .contains() method returns that there are no String objects that match the parameter provided. Is case sensitive.
        }
        System.out.println(); //Spacer

        // 3.) Modification of a Set
        fruitsSet.add("Mango"); //Adds the "Mango" String to the end of the Set
        fruitsSet.remove("Grape"); //Finds and removes the "Grape" string from the set

        System.out.println("Here is the updated Fruits Set: " + fruitsSet); //This time, it prints "Apple, Mango, Orange, Banana". This is because even though the "Mango" object was added to the end, and the Set seems to alternate the ends it takes from, making Mango the second to be printed. This could be because Set has no index values and is unordered, and the way that the Set works.
        System.out.println("The size of the updated Set is: " + fruitsSet.size());
        System.out.println(); //Spacer

        // 4.) Iteration Over a Set
        //Using for-each loop
        System.out.println("For-each loop printing:");

        for (String fruit : fruitsSet){
            System.out.println(fruit); //For each item in the Set, it prints that object/item to the console.
        }

        //using Iterator
        System.out.println("Iterator printing:");

        Iterator<String> fruitIterator = fruitsSet.iterator(); //Prints the same 'order' as the for-each loop. However it provides more control by iterating each item before printing it and giving you access to the .next(), .hasNext(), and .remove() methods, which allows you to remove objects during iteration.
        while (fruitIterator.hasNext()){
            String nextFruit = fruitIterator.next(); //Defines the String object by accessing it through the .next() method, preparing it to be printed.
            System.out.println(nextFruit); //Uses the defined variable to help print to the console
        }
        System.out.println(); //Spacer

        // 5.) Comparing a Set
        Set<String> fruitsSet2 = new HashSet<>(); //Making a second set to be a template for comparing this set and the starting set

        fruitsSet2.add("Apple");
        fruitsSet2.add("Banana");
        fruitsSet2.add("Cherry");
        fruitsSet2.add("Date"); //Adds all the required String objects to the set, in the specified order.

        //Making copies for comparison
        Set<String> commonSet = new HashSet<>(fruitsSet); //Accesses and makes a copy of fruitsSet.
        Set<String> fruitsSet1Copy = new HashSet<>(fruitsSet); //Accesses and makes this a copy of the fruitsSet Set.
        Set<String> fruitsSet2Copy = new HashSet<>(fruitsSet2); //Accesses and makes this a copy of the fruitsSet2 Set.

        // Finding common elements
        commonSet.retainAll(fruitsSet2);
        System.out.println("The common elements between the two sets is: " + commonSet); //Should be Apple and Banana because they are both present in both Sets.

        //Unique elements to fruitsSet1
        fruitsSet1Copy.removeAll(fruitsSet2);
        System.out.println("The unique elements to the first Set are: " + fruitsSet1Copy); //Will print Mango and Orange because of previous tests, as well as fruitsSet2 not having these specific elements.

        //Unique elements to fruitsSet2
        fruitsSet2Copy.removeAll(fruitsSet);
        System.out.println("The unique elements to the second set are: " + fruitsSet2Copy); //Will print Cherry and Date because of fruitsSet1 not having these specific elements.


    }
}
