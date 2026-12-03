package practicalJavaCodes;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.concurrent.CompletableFuture;

public class MainClasss {
    public static void main(String[] args) {
        int[] a = {7, 8, 3, 5, 8, 0};
        int target = 15;
        IntStream.range(0, a.length)
                .forEach(i -> IntStream.range(i + 1, a.length)
                        .filter(j -> a[i] + a[j] == target)
                        .forEach(j -> System.out.println(a[i] + " " + a[j] + " " + target)));
    }
}
class  DuplicateAndNonRepetedandRemevoeDuplicates {
    public static void main(String[] args) {

        String str = "aabbccddddefghhijkk";

        List<Character> listChar = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(s -> s.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println(listChar); // output:  [a, b, c, d, h, k]

        Map<Character, Long> listMap = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(listMap); // output: {a=2, b=2, c=2, d=4, e=1, f=1, g=1, h=2, i=1, j=1, k=2}

        StringBuilder sb = new StringBuilder();
        str.chars().distinct().forEach(c->sb.append((char)c));
        System.out.println(sb);  // output:  abcdefghijk
    }
}
class MerezedTwoArray{
    public static void main(String[] args) {

        int[] list1 = {1, 2, 3, 4};
        int[] list2 = {5, 2, 7, 8};

        int[] array = IntStream.concat(Arrays.stream(list1), Arrays.stream(list2)).distinct().toArray();
        System.out.println(Arrays.toString(array));
        int[] listAdd = IntStream.concat(Arrays.stream(list1), Arrays.stream(list2)).distinct().toArray();
        System.out.println("+++++" + Arrays.toString(listAdd));



        //Similar number find --------------------------------------------------------------------------------------
        int[] first = {1, 2, 4, 7};
        int[] second = {2, 6, 4, 3};
        Arrays.stream(first).filter(e -> Arrays.stream(second).anyMatch(y -> y == e)).forEach(System.out::println);


        //reversed string
        String strr = "brajesh";
        String strrs = strr.chars().mapToObj(c -> (char) c)
                .reduce("", (s1, s2) -> s2 + s1, (s3, s4) -> s4 + s3);
        System.out.println("Reversed String : "+strrs);




                String inputString = "Java Concept Of The Day";

                Map<Character, Long> charCountMap =
                        inputString.chars()
                                .mapToObj(c -> (char) c)
                                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

                System.out.println(charCountMap);

        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "Java", "Kotlin", "Python");

        List<String> uniqueStrngs = listOfStrings.stream().distinct().collect(Collectors.toList());

        System.out.println(uniqueStrngs);

        List<String> stationeryList = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");

        Map<String, Long> stationeryCountMap =
                stationeryList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(stationeryCountMap);





    }
}
class NonRepetedNumbers{
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 1, 2);
        List<Integer> list1 = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());
        Optional<Integer> first = list1.stream().findFirst();
        System.out.println(first.get());

        Integer sum = list.stream().reduce(0,(x1, x2) -> x1 + x2); //Integer::sum;
        System.out.println(sum);


    }
}

class StringNonRep{
    public static void main(String[] args) {
        String str = "swiss";
//        Character res = str.chars().mapToObj(c -> (char) c)
//                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
//                .entrySet().stream().filter(s -> s.getValue() == 1).map(Map.Entry::getKey).findFirst().orElse(null);
//        System.out.println(res);

        Character result = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(s->s.getValue() == 1).map(Map.Entry::getKey).findFirst().orElse(null);
        System.out.println(result);

    }
}
class MainMinMax{
    public static void main(String[] args) {

        int[] arr = {1, 5, 3, 9, 7};
        List<Integer> listInt = Arrays.asList(6, 7, 8, 9, 10);
        //min = 16  max =24

        long sum = listInt.stream().mapToLong(Integer::valueOf).sum();
        int minValue = listInt.stream().min(Integer::compare).get();
        int maxValue = listInt.stream().max(Integer::compare).get();

        long minSum = sum - maxValue;
        long maxSum = sum - minValue;
        System.out.println(minSum + " " + maxSum);


    }
}

class Mains{
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(1, 2, 3, 4, 5);
        int k =2;
        List<Integer> collect = IntStream.range(1, num.size()).mapToObj(i -> num.get((i + k) % num.size())).collect(Collectors.toList());
        System.out.println(collect);

    }
}
class MainString{
    public static void main(String[] args) {

        Hashtable hs = new Hashtable<>();
        HashMap hm = new HashMap<>();


    }
}
class MainMovedZero {
    public static void main(String[] args) {
        int[] arr = {1, 2, 0, 8, 0, 7, 0, 4};
        movedZEroStart(arr);
        System.out.println(Arrays.toString(arr));

    }


    public static void movedZEroStart(int[] arr) {
        int low = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                int temp = arr[i];
                arr[i] = arr[low];
                arr[low] = temp;
                low++;
            }
        }
    }

}
//========================================================================
class NonRepetedCharIndex{
    public static int firstNonRepetedIndex(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (s.indexOf(c) == s.lastIndexOf(c)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        //String input = "abcdcaf";

        String input = "aaaa";
        System.out.println(firstNonRepetedIndex(input));

    }
}
 //===========================
class MainDouble{
     public static void main(String[] args) {
         List<Integer> listNumber = Arrays.asList(1, 2, 3, 4, 5);
         List<Integer> listNu = listNumber.stream().map(m -> m + m).collect(Collectors.toList());
         System.out.println(listNu);

     }
 }
 //================================================================


class CompletableFutureMain {
    public static void main(String[] args) {

        //paymentProcess
        //inventoryProcess
        long startTime = System.currentTimeMillis();

        // Payment process
        CompletableFuture<Void> paymentProcess =
                CompletableFuture.runAsync(() -> {
                    try {
                        Thread.sleep(1000); // simulate delay
                        System.out.println("Payment Process");
                    } catch (Exception e) {
                        System.out.println("Error in payment: " + e.getMessage());
                    }
                });

        // Inventory process
        CompletableFuture<Void> inventoryProcess =
                CompletableFuture.runAsync(() -> {
                    try {
                        Thread.sleep(1500); // simulate delay
                        System.out.println("Inventory Process");
                    } catch (Exception e) {
                        System.out.println("Error in inventory: " + e.getMessage());
                    }
                });

        // Wait for both to finish
        CompletableFuture<Void> combined =
                CompletableFuture.allOf(paymentProcess, inventoryProcess);

        combined.join(); // block until both complete

        long endTime = System.currentTimeMillis();
        System.out.println("Total time: " + (endTime - startTime) + " ms");

    }
}
//====================================
class Execuort{
    public static void main(String[] args) {
        //ExecutorService executorService = Executors.newFixedThreadPool(4);

        Aa.x = 20;
        Aa.x = 30;
        System.out.println(Aa.x);

    }
}
class Aa{
    static int x =10;
}






















