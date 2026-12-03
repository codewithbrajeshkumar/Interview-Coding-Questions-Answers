package practicalJavaCodes;



import java.beans.ConstructorProperties;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;


public class JavaStreamMain {
    public static void main(String[] args) {
        System.out.println("Hello Brajesh");

        List<Student> studentList = Stream.of(new Student(1, "Rohit", 30, "Male", "Mechanical Engineering", "Mumbai", 122, Arrays.asList("+919597292077", "+919006750670")),
                new Student(2, "Pulkit", 56, "Male", "Computer Engineering", "Delhi", 67, Arrays.asList("+919597292077", "+919006750670")),
                new Student(3, "Ankit", 25, "Female", "Mechanical Engineering", "Kerala", 164, Arrays.asList("+919597292077", "+919006750670")),
                new Student(4, "Satish Ray", 30, "Male", "Mechanical Engineering", "Kerala", 26, Arrays.asList("+919597292077", "+919006750670")),
                new Student(5, "Roshan", 23, "Male", "Biotech Engineering", "Mumbai", 12, Arrays.asList("+919597292077", "+919006750670")),
                new Student(6, "Chetan", 24, "Male", "Mechanical Engineering", "Karnataka", 90, Arrays.asList("+919597292077", "+919006750670")),
                new Student(7, "Arun", 26, "Male", "Electronics Engineering", "Karnataka", 324, Arrays.asList("+919597292077", "+919006750670")),
                new Student(8, "Nam", 31, "Male", "Computer Engineering", "Karnataka", 433, Arrays.asList("+919597292077", "+919006750670")),
                new Student(9, "Sonu", 27, "Female", "Computer Engineering", "Karnataka", 7, Arrays.asList("+919597292077", "+919006750670")),
                new Student(10, "Shubham", 26, "Male", "Instrumentation Engineering", "Mumbai", 98, Arrays.asList("+919597292077", "+919006750670"))).toList();

        Optional<Student> liss = studentList.stream().sorted(Comparator.comparing(Student::getRank).reversed()).skip(1).findFirst();
        System.out.println("------------------------------------------");
        System.out.println(liss);
        Optional<Integer> ssss = studentList.stream().map(Student::getRank).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println(ssss);
        Optional<Student> lsl = studentList.stream().sorted(Comparator.comparing(Student::getRank).reversed()).skip(1).findFirst();
        System.out.println(lsl);
        String strings = "AAAABBBBCCCDDD";
        Map<String, Long> lsss = Arrays.stream(strings.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(lsss);
        System.out.println("-----------------------------------------");
        //Find 3rd Highest Rank  of Student
        //First sorted //Desc Order ((O1,O2)-> O2.getRank() - O1.getRank()) and limit 3
        List<Student> Rank = studentList.stream().sorted((o1, o2) -> o2.getRank() - o1.getRank()).limit(3).collect(Collectors.toList());
        //System.out.println("Student Sorted List Rank" + Rank);

        List<Student> sort = studentList.stream().sorted(Comparator.comparing(Student::getRank).reversed()).limit(3).collect(Collectors.toList());
        System.out.println("-----"+sort);
        List<Student> sa = studentList.stream().sorted((a, b) -> b.getRank() - a.getRank()).limit(3).collect(Collectors.toList());
        System.out.println("-----"+sa);


        // 1. Find the list of student whose rank is in between 50 and 100
        List<Student> students = studentList.stream().filter(student -> student.getRank() > 50 && student.getRank() < 100).collect(Collectors.toList());
        System.out.println(students);


        // 2. Find the student who stays in karnataka and short them their firstnames      // .equals and startsWith both can use
        List<Student> studentsByCity = studentList.stream().filter(student -> student.getCity().equals("Karnataka")).sorted(Comparator.comparing(Student::getFirstname)).collect(Collectors.toList());
        System.out.println("karnataka and short them their firstnames : "+studentsByCity);


        // 2. Find the student who stays in karnataka and short them their names and NameReversed
        List<Student> studentsByCityStudentNameReversed = studentList.stream().filter(student -> student.getCity().equals("Karnataka")).sorted(Comparator.comparing(Student::getFirstname, Comparator.reverseOrder())).collect(Collectors.toList());
        System.out.println(studentsByCityStudentNameReversed);

        List<Student> collect = studentList.stream().sorted((e1, e2) -> {
            if (e1.getRank() > e2.getRank()) {
                return 1;
            } else if (e1.getRank() < e2.getRank()) {
                return -1;
            } else {
                return e1.getFirstname().compareTo(e2.getFirstname());
            }
        }).collect(Collectors.toList());
        System.out.println("=========="+collect);

        List<Integer> sas = Arrays.asList(3, 2, 3, 4, 4, 1, 2, 1, 1, 1, 5, 6, 5);
        Map<Integer, Long> sasss = sas.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("++++++++++++sassssassssasss"+sasss);



        // 3. Find all departments name
        List<String> deptName = studentList.stream().map(Student::getDept).collect(Collectors.toList());
        System.out.println(deptName);


        // 3. Find all departments name distinct
        List<String> deptNames = studentList.stream().map(Student::getDept).distinct().collect(Collectors.toList());
        System.out.println(deptNames);

        // 4. Find deptName in set
        Set<String> deptNameSet = studentList.stream().map(Student::getDept).collect(Collectors.toSet());
        System.out.println(deptNameSet);

        // 4. Find all contacts
        List<String> contacts = studentList.stream().flatMap(stu -> stu.getContacts().stream()).distinct().collect(Collectors.toList());
        System.out.println(contacts);

        // 5. Find all contacts
        Map<String, List<Student>> studentMap = studentList.stream().collect(Collectors.groupingBy(Student::getDept));
        System.out.println("Find all contacts:" +studentMap);

        //6
        Map<String, Long> studentMapCount = studentList.stream().collect(Collectors.groupingBy(Student::getDept, Collectors.counting()));
        System.out.println(studentMapCount);


        //Find out the average of female
        //Map<String, Double> avgStudent = studentList.stream().collect(Collectors.groupingBy(Student::getGender, Collectors.averagingInt(Student::getAge)));
        //System.out.println("Avg of Gender : " + avgStudent);

        //First Character in Capital in provided Strings
        String str = "this is my book";
        List<String> firstCharacterCapital1 = Arrays.stream(str.split(" ")).map(w -> w.substring(0, 1).toUpperCase() + w.substring(1)).collect(Collectors.toList());
        System.out.println(firstCharacterCapital1);
        List<String> listNumbers = Arrays.asList("this is my book and this");
        List<String> firstCharacterCapital2 = Arrays.stream(listNumbers.get(0).split(" ")).map(w -> w.substring(0, 1).toUpperCase() + w.substring(1)).collect(Collectors.toList());
        System.out.println(firstCharacterCapital2);


        // Find out the highest rank in department
        Map<String, List<Student>> studentNewMap = studentList.stream().collect(Collectors.groupingBy(Student::getDept));
        System.out.println(studentNewMap);

        //Find the all contact
        Map<String, Optional<Student>> stdMap = studentList.stream().collect(Collectors.groupingBy(Student::getDept, Collectors.minBy(Comparator.comparing(Student::getRank))));
        System.out.println(stdMap);


        // Find the student sorted rank
        List<Student> sortedBy = studentList.stream().sorted(Comparator.comparing(Student::getRank)).collect(Collectors.toList());
        System.out.println(sortedBy);

        // Find the student who has 2nd rank
        Student student = studentList.stream().sorted(Comparator.comparing(Student::getRank)).skip(1).findFirst().get();
        System.out.println("2nd Highest Rank :" + student);

        System.out.println("====================Navin Automation Lab==========================");
        // 1. Sum of number java 8
        List<Integer> num = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        Optional<Integer> SumOfNum = num.stream().reduce((a, b) -> a + b);
        System.out.println("Sum of number: " + SumOfNum.get());


        // 2. Average of all numbers
        List<Integer> avg = Arrays.asList(1, 2, 3, 4, 5);
        double average = avg.stream().mapToInt(e -> e).average().getAsDouble();
        System.out.println("Average of Number: " + average);


        // 3. Number Square filter Average
        List<Integer> list = Arrays.asList(1, 10, 20, 30, 15);
        double NumberSqureAverage = list.stream().map(e -> e * e).filter(e -> e > 100).mapToInt(x -> x).average().getAsDouble();
        System.out.println("Number Square Average: " + NumberSqureAverage);

        //Find out all even number and odd number
        List<Integer> listNum = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenNum = listNum.stream().filter(e -> e % 2 == 0).collect(Collectors.toList());
        System.out.println("Even Number: " + evenNum);


        List<Integer> oddNum = listNum.stream().filter(e -> e % 2 != 0).collect(Collectors.toList());
        System.out.println("Odd Number: " + oddNum);

        //Given list of Integer
        //Find out all the number starting with 1.
        List<Integer> listNumber = Arrays.asList(10, 15, 8, 49, 25, 98, 32, 15);
        List<Integer> numListStarting = listNumber.stream().map(s -> String.valueOf(s)).filter(number -> number.startsWith("1")).map(Integer::valueOf).collect(Collectors.toList());
        System.out.println("Find out all the number starting with 1. :"+numListStarting);


        // Find Number Start with 2   (2,222,234,567,890,432,236,211,22)
        List<Integer> numlist = Arrays.asList(2, 222, 234, 567, 890, 432, 236, 211, 22);
        List<Integer> startWith = numlist.stream().map(e -> String.valueOf(e)).filter(num1 -> num1.startsWith("2")).map(Integer::valueOf).collect(Collectors.toList());
        System.out.println("Number Start with 2: " + startWith);


        // Find Duplicate Number
        List<Integer> dupNum = Arrays.asList(1, 3, 10, 20, 30, 15, 1, 2, 2, 10, 30, 19, 3, 40, 40);
        Set<Integer> duplicateNumber = dupNum.stream().filter(e -> Collections.frequency(dupNum, e) > 1).collect(Collectors.toSet());
        System.out.println("Duplicate Number--->: " + duplicateNumber);

        String text = "apple banana apple orange banana";
        Map<String, Long> listText = Arrays.stream(text.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Text : "+listText);

        List<Integer> duplicateNumberFind = Arrays.asList(10, 10, 23, 45, 43, 18, 2, 1, 3, 7, 3);
        Set<Integer> set = new HashSet<>();
        duplicateNumberFind.stream().filter(dup -> !set.add(dup)).forEach(System.out::println);
        System.out.println("-----------------------------------------");
        List<Integer> dupList = duplicateNumberFind.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(s -> s.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println("Non Repeted Numbers :" + dupList);
        System.out.println("-----------------------------------------");


        // Find the Max, Min, Average
        List<Integer> mlist = Arrays.asList(1, 0, 3, 10, 20, 30, 15, 1, 13, 1, 2, 2, 10, 40, 19, 3, 40);
        int maxList = mlist.stream().max(Comparator.comparing(Integer::valueOf)).get();
        System.out.println("Max :" + maxList);

        int minList = mlist.stream().min(Comparator.comparing(Integer::valueOf)).get();
        System.out.println("Min :" + minList);


        int i = mlist.stream().min(Comparator.comparing(Integer::valueOf)).get();
        System.out.println(i);

        double averageNumber = mlist.stream().mapToInt(x -> x).average().getAsDouble();
        System.out.println(averageNumber);

        //Find Sort Number
        List<Integer> sortlist = Arrays.asList(1, 0, 3, 10, 20, 30, 15, 1, 13, 1, 2, 2, 10, 40, 19, 3, 40);
        List<Integer> sortNumber = sortlist.stream().sorted().collect(Collectors.toList());
        System.out.println("Sort Number: " + sortNumber);

        List<Integer> revSortNumber = sortlist.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("Reverse Sort Number" + revSortNumber);

        // Find Limit Number
        List<Integer> limitlist = Arrays.asList(1, 0, 3, 10, 20, 30, 15, 1, 13, 1, 2, 2, 10, 40, 19, 3);
        List<Integer> getNum = limitlist.stream().limit(5).collect(Collectors.toList());
        System.out.println("limit" + getNum);

        Optional<Integer> sumOfNum = getNum.stream().reduce((a, b) -> a + b);
        System.out.println(sumOfNum.get());

        List<Integer> skipNum = limitlist.stream().skip(5).limit(3).collect(Collectors.toList());
        System.out.println("Skip Number 5: " + skipNum);

        List<Integer> list1 = Arrays.asList(1, 2);
        List<Integer> list2 = Arrays.asList(3, 4);
        List<Integer> list3 = Arrays.asList(5, 6);

        List<List<Integer>>finalList = Arrays.asList(list1, list2, list3);
        List<Integer> finalListFlatring = finalList.stream().flatMap(x -> x.stream()).collect(Collectors.toList());;
        System.out.println("Flat Map flatring :" + finalListFlatring);


        List<String> string1 = Arrays.asList("abc");
        List<String> string2 = Arrays.asList("def");

        Stream<String> stream3 = string1.stream();
        Stream<String> stream4 = string2.stream();

        List<String> finalStringList = Stream.concat(stream3,stream4).collect(Collectors.toList());
        System.out.println("stream4 stream4 : "+finalStringList);
        for (String st : finalStringList) {
            System.out.println(st);
        }



        double skipNumber = limitlist.stream().skip(5).reduce((a, b) -> a + b).get();
        System.out.println(skipNumber);

        List<Integer> list5 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 0);

        double sum = list5.stream().reduce((a, b) -> a + b).get();
        System.out.println(sum);

        //Find the all integer number
        List<Integer> list6 = Arrays.asList(1, 6, 6, 2, 3, 4, 5, 6, 7, 8, 9, 0);
        double integer = list6.stream().skip(5).count();
        System.out.println(integer);

        //Find Similar arrys
        int[] first = {1, 2, 4, 7};
        int[] second = {2, 6, 4, 3};
        Arrays.stream(first).filter(e -> Arrays.stream(second).anyMatch(y -> y == e)).distinct().forEach(System.out::println);

        //Find all even number or not
        List<Integer> evenAll = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 0);
        boolean rer = evenAll.stream().allMatch(n -> n % 2 == 0);
        if (rer) {
            System.out.println("This is even number");
        } else {
            System.out.println("This is not even numbers");
        }

        Map<Boolean, List<Integer>> even = evenAll.stream().collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println("Even Number: "+even.get(true));
        System.out.println("Odd Number: "+even.get(false));

        Map<Boolean, List<Integer>> ll = evenAll.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(ll.get(true));
        System.out.println(ll.get(false));

        //Brajesh Kumar
        List<String> brajesh = Arrays.asList("Brajesh","rajesh", "soni");
        Map<Integer, List<String>> result1 = brajesh.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(result1);
        Map<Integer, List<String>> l2 = brajesh.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(l2);

        Map<String, Long> lisst = brajesh.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(lisst+"======================================");
        Map<Integer, List<String>> lsls = brajesh.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(lsls+"-----------------");
        String eachWordSaperate ="heloo";
        Map<String, Long> ss = Arrays.stream(eachWordSaperate.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(ss);


        List<Integer> brajesh1 = brajesh.stream().map(String::length).collect(Collectors.toList());
        System.out.println("Total Number of words: " + brajesh1);


        // Find all the sum of event number
        List<String> count = Arrays.asList("apple", "banana", "apple", "banana", "orange", "apple", "apple");
        long countNum = count.stream().filter(w -> w.equals("apple")).count();
        System.out.println("apple total= " + countNum);


        List<String> countNumber = Arrays.asList("apple", "banana", "oranges", "pear", "graps");
        Map<Integer, List<String>> NUM = countNumber.stream().collect(Collectors.groupingBy(String::length));
        System.out.println("countNumber=" + NUM);
        Map<Integer, List<String>> counts = countNumber.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(counts);
        Map<Integer, List<String>> countss = countNumber.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(countss);
        Map<Integer, List<String>> cn = countNumber.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(cn);


        //JOIN WORDS IN LIST
        List<String> joinWords = Arrays.asList("Hello", " ", "world", " ", "!");
        String result = joinWords.stream().collect(Collectors.joining());
        System.out.println(result);


        //Find the sum of all even number from the given arry using java8 features
        // int [] number = {1,2,3,4,5,6,7,8,9,10};
        // output = 30
        int[] number = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int add = Arrays.stream(number).filter(n -> n % 2 == 0).sum();
        System.out.println("Sum of all even number : " + add);

        //Average mapToInt(x -> x).average()
        List<Integer> avglistNumbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        double asDouble = avglistNumbers.stream().mapToInt(x -> x).average().getAsDouble();
        System.out.println(asDouble);


        //1. Counting all elements in each words
        String name1 = "hellooo";
        Map<String, Long> CountingWords = Arrays.stream(name1.split("")).collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        System.out.println("All Counting Words : " + CountingWords);

        String name2 = "Ram AAM";
        Map<String, Long> list7 = Arrays.stream(name2.split("")).collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        System.out.println(list7);

        // Duplicate Find all  Count
        List<String> names = Arrays.asList("AA", "AA", "BB", "BB", "CC", "CC", "DD");
        Map<String, Long> wordsCount = names.stream().filter(word -> Collections.frequency(names, word) > 1).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Duplicate word having count >=2 :" + wordsCount);

        //Find all elements even satisfying or not
        List<Integer> allEven = Arrays.asList(1, 2, 3, 4, 5);
        boolean results = allEven.stream().allMatch(e -> e % 2 == 0);
        if (results) {
            System.out.println("All Numbers are Even Numbers");
        } else {
            System.out.println("All the numbers are not an Even Numbers");
        }
        //Find first element of name
        List<String> firstMatch = Arrays.asList("apple", "banana", "graps", "blackberry");
        Optional<String> resu = firstMatch.stream().filter(name -> name.startsWith("b")).findFirst();
        System.out.println(resu.get());
    }
}
//-----------------------------------------------------------------------------------------
class Main{
    public static void main(String[] args) {
        String str = "AAABBCCCC";
        Map<String, Long> lis = Arrays.stream(str.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(lis);
    }
}
class UpperLowerWords{
    public static void main(String[] args) {
        String upperLower = "aAbJeZx";
        List<Character> collect = upperLower.chars()
                .mapToObj(c -> (char) c)
                .map(c -> Character.isUpperCase(c) ? Character.toLowerCase(c) : Character.toUpperCase(c))
                .collect(Collectors.toList());
        System.out.println(collect);

    }
}
//-----------------------------------------------------------------------------------------
class MissingCharacter {
    public static void main(String[] args) {
        String given = "braajeeeeshhghjkl";
        String input = "brajesh";

        for (char c : given.toCharArray()) {
            if (input.indexOf(c) == -1) {
                System.out.println(c);
            }
        }
        //remove duplicate char
        String miss = "braajeeeeshh";
        StringBuilder sb = new StringBuilder();
        miss.chars().distinct().forEach(c->sb.append((char) c));
        System.out.println(sb);

    }
}
//-----------------------------------------------------------------------------------------
class CountString{
    public static void main(String[] args) {
        String str = "ABC BGDFTS HDFGABNNS";
        long collect =  Arrays.stream(str.split(" ")).count();
        System.out.println(collect);
    }
}
//-----------------------------------------------------------------------------------------
class MissingNumbersElement{
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 6, 9, 12};

        Set<Integer> set = Arrays.stream(arr).boxed().collect(Collectors.toSet());
        List<Integer> collectsMissing = IntStream.rangeClosed(1, 12).boxed().filter(s -> !set.contains(s)).collect(Collectors.toList());
        System.out.println(collectsMissing);
    }
}
//-----------------------------------------------------------------------------------------
class ToUpperCare{
    public static void main(String[] args) {
        String str = "brajesh";
        List<String> list = Arrays.stream(str.split(" ")).map(s -> s.toUpperCase()).toList();
        System.out.println(list);
        String upperCase = str.toUpperCase();
        System.out.println(upperCase);

        String str1 = "soni";
        String list2 = str1.toUpperCase();
        System.out.println(list2);
    }
}
//-----------------------------------------------------------------------------------------
class IsPowerTwo{
    public static void main(String[] args) {
        int input = 2;
        boolean isPowerTwo = input > 0 && (input & (input - 1)) == 0;
        System.out.println(isPowerTwo);
    }
}
//-----------------------------------------------------------------------------------------
class SecondNonRepetedChar{
    public static void main(String[] args) {

        String str1 = "swiss";
        Character result = str1.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(e -> e, Collectors.counting()))
                .entrySet().stream().filter(c -> c.getValue() == 1).map(Map.Entry::getKey).findFirst().orElse(null);
        System.out.println(result);
        //-----------------------------------------------------------------------
        Optional<Character> resStr1 = str1.chars().mapToObj(c -> (char) c).filter(c -> str1.indexOf(c) == str1.lastIndexOf(c)).findFirst();
        System.out.println("resStr1 : "+resStr1.get());
        //----------------------------------------------------------------------
        String str ="swiss";
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (str.indexOf(c)==str.lastIndexOf(c)){
                count++;
                if (count == 2) {
                    System.out.println(c);
                    break;
                }
            }
        }
        //-----------------------------------------------------------------------
        String strings = "swiss";
        for (int i = 0; i < strings.length(); i++) {
            char c = strings.charAt(i);
            if (strings.indexOf(c) == strings.lastIndexOf(c)){
                System.out.println(c);
                break;
            }
        }
        //-----------------------------------------------------------------------
        String strr = "swiss";
        List<Character> listStr = strr.chars().mapToObj(c -> (char) c).filter(c -> strr.indexOf(c) == str.lastIndexOf(c)).collect(Collectors.toList());
        System.out.println("List Of Char : "+listStr);

        //============================================================

        String str2 = "swiss";
        Character resultres = str1.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .skip(1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println("Optional<Map.Entry<Character, Long>> result : "+resultres); // i
    }
}


//-----------------------------------------------------------------------------------------
class NonRetedStringChar {
    public static void main(String[] args) {
//        String strs = "swiss";
//        Optional<Map.Entry<Character, Long>> first1 = strs.chars().mapToObj(c -> (char) c)
//                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
//                .entrySet().stream().filter(e -> e.getValue() == 1).findFirst();
//        System.out.println(first1.get());


        List<Integer> listNumber = Arrays.asList(1, 2, 3, 4, 4, 5, 6);
        int k = 2;
        List<Integer> rotaed = IntStream.range(0, listNumber.size())
                .mapToObj(num -> listNumber.get((num + k) % listNumber.size())).collect(Collectors.toList());

        System.out.println(rotaed);


    }


}
//-----------------------------------------------------------------------------------------
class FirstNonRepetedChar {
    public static void main(String[] args) {
        String str = "swiss";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (str.indexOf(c) == str.lastIndexOf(c)) {
                System.out.println(c);
                break; // stop after finding the first non-repeating character
            }
        }
    }
}
//-----------------------------------------------------------------------------------------

class MainBrajesh {
    public static void main(String[] args) {
        String str = "swiss";

        Optional<Character> first = str.chars().mapToObj(c -> (char) c)
                .filter(c -> str.indexOf(c) == str.lastIndexOf(c)).skip(1).findFirst();
        System.out.println(first);
    }
}
//-----------------------------------------------------------------------------------------
class MainMain{
    public static void main(String[] args) {
        String str = "swiss";
        Optional<Character> result = str.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> str.indexOf(c) == str.lastIndexOf(c)).skip(1)
                .findFirst();

        //result.ifPresent(System.out::println);
        System.out.println(result.get());

    }
}
//-----------------------------------------------------------------------------------------
class RotateArray {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6); //OUTPUT : [3, 4, 5, 6, 1, 2]
        int k = 2;
        List<Integer> result = IntStream.range(0, list.size())
                .mapToObj(num -> list.get((num + k) % list.size())).collect(Collectors.toList());
        System.out.println(result);
    }
}
//-----------------------------------------------------------------------------------------
class NonRepetedNumber{
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> nonRepeted = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(non -> non.getValue() == 1).map(Map.Entry::getKey).toList();
        System.out.println(nonRepeted);
    }
}
//-----------------------------------------------------------------------------------------
class KthLargestAndSmallestNumber{
    public static void main(String[] args) {
        int[] num = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        int k = 2;

        int temp = 0;

        for (int i = 0; i < num.length; i++) {
            for (int j = i + 1; j < num.length; j++) {
                if (num[i] > num[j]) {    // > largestNumber // < smallestNumber
                    temp = num[i];
                    num[i] = num[j];
                    num[j] = temp;
                }
            }
            if (i == k - 1) {
                System.out.println(k + " largest : " +num[i]);
                System.out.println("---------------");
            }
        }
        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i]);
        }
    }
}
//-----------------------------------------------------------------------------------------
class LargestAndSmallestNum {
    public static void main(String[] args) {

        int[] num = {2, 4, 7, -2, -1, 0, 9};

        int largest = num[0];
        int smallest = num[0];

        for (int i = 0; i < num.length; i++) {
            if (num[i] > largest) {
                largest = num[i];
            } else if (num[i] < smallest) {
                smallest = num[i];
            }
        }
        System.out.println(Arrays.toString(num));
        System.out.println("Largest Number : " + largest);
        System.out.println("Smallest Number : " + smallest);

    }
}
//-----------------------------------------------------------------------------------------
// Bi Predicate //Bi Function // Bi Consumer
class BiFunctions{
    public static void main(String[] args) {
        //BiPredicate
        BiPredicate<Integer, Integer> bipredicate1 = (x, y) -> x % 2 == 0 && y % 2 == 0;
        System.out.println(bipredicate1.test(2, 7));
        BiPredicate<String, Integer> biPredicate2 = (str, length) -> str.length() == length;
        System.out.println(biPredicate2.test("Brajesh", 7));

        //Function and BiFunction
        Function<String, Integer> fun = str -> str.length();
        System.out.println(fun.apply("Brajesh"));

        UnaryOperator<String> length = len -> len.toLowerCase();
        System.out.println(length.apply("HELLO"));

        System.out.println("----------------------------------");
        BiFunction<String, String, Integer> bifuntion = (x, y) -> x.length() + x.length();
        System.out.println(bifuntion.apply("b","k"));
        BiFunction<String, Integer, Integer> fn = (a, b) -> a.length();
        System.out.println(fn.apply("brajesh", 10));

        BinaryOperator<String> add = (a, b) -> a + b;
        System.out.println(add.apply("Hello", "world"));
        System.out.println("-------------------------------");

        //BiConsumer<Integer>
    }
}
//optional------------------------------------------------------------------------------------
class OptionalExample{
    public static void main(String[] args) {

        String str = "brajesh";

        Optional<String> optional = Optional.ofNullable(str);
        System.out.println(optional.isPresent());
//        System.out.println(optional.get());
//        System.out.println(optional.orElse("No Vale Is present in this string"));

        Optional<String> opt = Optional.of(str);
        System.out.println((opt.isPresent()));
    }
}
//-----------------------------------------------------------------------------------------
//Duplicate Number
class DuplicateNumbers {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 3, 4, 5, 6};
        System.out.println("Duplicate Numbers are :");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
        List<Integer> list = Arrays.asList(1, 2, 3, 2, 3, 4, 5, 6);
        List<Integer> duplicate = list.stream().filter(dup -> Collections.frequency(list, dup) > 1).distinct().collect(Collectors.toList());
        System.out.println(duplicate);

        HashSet<Integer> dup = new HashSet<>();
        List<Integer> duplicates = list.stream().filter(d -> !dup.add(d)).collect(Collectors.toList());
        System.out.println(duplicates);

        //input : 1, 2, 3, 2, 3, 4, 5, 6
        //output : 1, 4, 5, 6   Duplicate NUmber are  Not printed non repeted numbers [1, 4, 5, 6]
        List<Integer> res = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(s -> s.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println(res);

    }
}
//-----------------------------------------------------------------------------------------
class MissingNumber{
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 6, 8};
        missingNumber(arr);
    }
    public static void missingNumber(int[] arr) {
        Arrays.sort(arr);
        int n = arr[arr.length - 1];
        for (int i = 1; i <= n; i++) {
            if (Arrays.binarySearch(arr, i) < 0) {
                System.out.println(i);
            }
        }
    }
}
//-----------------------------------------------------------------------------------------
class MissingNumberUsingStream{
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 6, 8};
        Set<Integer> set = Arrays.stream(arr).boxed().collect(Collectors.toSet());
        List<Integer> missingNumber = IntStream.rangeClosed(1, 8).boxed().filter(m -> !set.contains(m)).collect(Collectors.toList());
        System.out.println(missingNumber);

    }
}
//-----------------------------------------------------------------------------------------
class FactorialNumber{
    public static void main(String[] args) {
        int inpuNumber = 3;
        int factorial = 1;

        for (int i = 1; i <= inpuNumber; i++) {
            factorial = factorial + i;
        }
        System.out.println("Factorial of " + inpuNumber + " is " + factorial);
    }
}
//-----------------------------------------------------------------------------------------
class ReverseString{
    public static void main(String[] args) {
        String str = "kumar";
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        System.out.println(rev);


        StringBuilder sb = new StringBuilder("kumar");
        System.out.println(sb.reverse());

    }
}
//-----------------------------------------------------------------------------------------
class Palindrome{
    public static void main(String[] args) {
        String string = "madam";
        String rev = "";
        for (int i = string.length()-1; i >= 0; i--) {
            rev = rev + string.charAt(i);
        }
        System.out.println(rev);
        if (string.equals(rev)) {
            System.out.println("Palindrome");
        }else {
            System.out.println("Not a Palindrome");
        }

    }
}
//-----------------------------------------------------------------------------------------
class FibonacciSeries{
    public static void main(String[] args) {
        int count = 10, n1 = 0, n2 = 1, n3;
        System.out.println(n1 + " " + n2);
        for (int i = 2; i < count; i++) {
            n3 = n1 + n2;
            System.out.println(n3);
            n1 = n2;
            n2 = n3;
        }

    }
}
//-----------------------------------------------------------------------------------------
class GreatestAndSmallestNumber{
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5, 9, 7, 6, 3};
        int greatestNumber = arr[0];
        int smallestNumber = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > greatestNumber) {
                greatestNumber = arr[i];
            } else if (arr[i] < smallestNumber) {
                smallestNumber = arr[i];
            }
        }
        System.out.println("This is Greatest Number : " + greatestNumber);
        System.out.println("This is Smallest Number : " + smallestNumber);
    }
}
//-----------------------------------------------------------------------------------------
//Thread using extends  and  implements Runnable Thread
class MyThread extends Thread{
    public void run(){
        for (int i = 1; i <= 10; i++) {
            System.out.println(i * 5);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        MyThread thread = new MyThread();
        thread.start();
    }
}

//-----------------------------------------------------------------------------------------
class MyThread1 implements Runnable{
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("i - " + i * 2);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
class MainThreads{
    public static void main(String[] args) {
        MyThread1 myThread1 = new MyThread1();
        Thread th = new Thread(myThread1);
        th.start();
    }
}
//-----------------------------------------------------------------------------------------
class RunnableThreadClass{
    public static void main(String[] args) {

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Brajesh You are in runnbale Thread");
                for (int i = 1; i <= 5; i++) {
                    System.out.println(i * 5);
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };
        Thread thread = new Thread(runnable);
        thread.start();
        //--------------------------------------------
        Runnable run = ()->{
            System.out.println("This is lambda");
        };
        Thread thread1 = new Thread(run);
        thread1.start();
    }
}
//-----------------------------------------------------------------------------------------
class MainClass {
    public static void main(String[] args) {
        MyThread thread = new MyThread();
        thread.start();
    }
}
//-----------------------------------------------------------------------------------------
class MarezedToString{
    public static void main(String[] args) {
        String str1 = "abc";
        String str2 = "def";
        System.out.println(str1 + str2);
    }
}
//-----------------------------------------------------------------------------------------
class NonRepetedInteger{
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 1, 2, 6, 7);
        List<Integer> collect = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());

        System.out.println(collect);
        int[] num = {1, 1, 2, 3, 3, 4, 4, 5};
        List<Integer> collect1 = Arrays.stream(num).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println("------------collect1111------"+collect1);

    }
}
//-----------------------------------------------------------------------------------------
class FirstNonRepetedNumber {
    public static void main(String[] args) {
        int[] num = {1, 1, 2, 3, 3, 4, 4, 5};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int n : num) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        for (int n : num) {
            if (map.get(n) == 1) {
                System.out.println(n);
                break;
            }
        }

        //Solution 2nd
        Optional<Integer> first = Arrays.stream(num).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(s -> s.getValue() == 1).map(Map.Entry::getKey).findFirst();
        System.out.println(first.get());


    }
}
//-----------------------------------------------------------------------------------------
class moveToZero {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 0, 7, 6, 0, 4, 0, 5, 0, 3, 0};
        moveToZeroNumberStart(arr);
        System.out.println(Arrays.toString(arr));
        moveToZeroNumberEnd(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void moveToZeroNumberStart(int[] arr) {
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

    public static void moveToZeroNumberEnd(int[] arr) {
        int pos = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[pos];
                arr[pos] = temp;
                pos++;
            }
        }
    }
}
class LeftShift0ne{

    public static void leftShiftOne(int[] arr) {
        int low =0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                int temp = arr[i];
                arr[i] = arr[low];
                arr[low] = temp;
                low++;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 2, 1, 5, 1, 6, 1};
        leftShiftOne(arr);
        System.out.println(Arrays.toString(arr));

    }
}

//-----------------------------------------------------------------------------------------
class SearchingStringName {
    public static void main(String[] args) {
        List<String> subStringNames = Arrays.asList("Apple", "Banana", "Apple", "Ball", "Orange");
        String subString = "apple";
        List<String> collectStringNames = subStringNames.stream().filter(s -> s.toLowerCase().contains(subString)).toList();
        System.out.println(collectStringNames);
    }
}
//-----------------------------------------------------------------------------------------
class AnagramChecker {
    public static boolean areAnagramSorting(String str1, String str2) {
        //Null or empty string check
        if (str1 == null || str2 == null || str1.isEmpty() || str2.isEmpty()) {
            return false; // Or throw IllegalArgumentException, depending on arguments
        }

        //Remove spaces and convert to lowercase for case-insentitive comparison
        str1 = str1.replaceAll("\\s", "").toLowerCase();
        str2 = str2.replaceAll("\\s", "").toLowerCase();

        //if length are different , they cannot ber anagram
        if (str1.length() != str2.length()) {
            return false;
        }

        char[] a1 = str1.toCharArray();
        char[] a2 = str2.toCharArray();

        Arrays.sort(a1);
        Arrays.sort(a2);

        return Arrays.equals(a1, a2);
    }

    public static void main(String[] args) {
        System.out.println("Using Sorting Method : ");
        System.out.println(areAnagramSorting("listen", "silent"));  //true
        System.out.println(areAnagramSorting("hello", "world"));   //false
        System.out.println(areAnagramSorting("Debit card", "Bad credit")); //true
        System.out.println(areAnagramSorting("Test", "test")); //true
    }
}
//-----------------------------------------------------------------------------------------
class NumberSequence {
    public static void main(String[] args) {

        String[] arr = {"3", "30", "34", "5", "9"};
        System.out.println(largestNumber(arr));
    }
    public static String largestNumber(String[] arr) {
        Arrays.sort(arr, (num1, num2) -> (num2 + num1).compareTo(num1 + num2));
        String str = "";
        for (String s : arr) {
            str = str + s;
        }
        return str;
    }
}
//-----------------------------------------------------------------------------------------
class CalAA2B1CCC3 {
    public static void main(String[] args) {
        //Output :
        //a 2
        //b 1
        //c 3
        String str = "aabccc";
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            if (map.containsKey(str.charAt(i))) {
                map.put(str.charAt(i), map.get(str.charAt(i)) + 1);
            } else {
                map.put(str.charAt(i), 1);
            }
        }
        map.forEach((key, value) -> System.out.println(key + " " + value));


        //Solution 2nd  {a=2, b=1, c=3}
        Map<Character, Long> listCount = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(listCount);

        //Solution 3rd  //Solution 3rd : {a=2, b=1, c=3}
        Map<String, Long> collect = Arrays.stream(str.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("//Solution 3rd : "+collect);

    }
}
//-----------------------------------------------------------------------------------------
class FindDuplicateChar {
    public static void main(String[] args) {
        String str = "abcabcd";
//        char[] arr = str.toCharArray();
//        for (int i = 0; i < str.length(); i++) {
//            for (int j = i + 1; j < str.length(); j++) {
//                if (i != j && arr[i] == arr[j]){
//                    System.out.println(arr[i]);
//                    break;
//                }
//            }
//        }
        //Remove duplicates
//        StringBuilder sb = new StringBuilder();
//        str.chars().distinct().forEach(c->sb.append((char) c ));
//        System.out.println(sb);

        //Find duplicates
        List<Character> listChar = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(s -> s.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println(listChar);

    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class MaxRepetedChar {
    public static void main(String[] args) {

        String str = "aabbccddddf";
        int[] arr = new int[127];

        for (int i = 0; i < str.length(); i++) {
            arr[str.charAt(i)] = arr[str.charAt(i)] + 1;
        }

        int max = -1;
        char c = ' ';
        for (int i = 0; i < str.length(); i++) {
            if (max < arr[str.charAt(i)]) {
                max = arr[str.charAt(i)];
                c = str.charAt(i);
            }
        }
        System.out.println("Max Repeated Character Occurence of character: " + max);
        System.out.println("Max Occurence Character : " + c);
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}
class MergeSortedLists {
    public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0); // dummy head
        ListNode tail = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;

                l2 = l2.next;
            }
            tail = tail.next;
        }

        // Attach remaining nodes
        if (l1 != null) tail.next = l1;
        if (l2 != null) tail.next = l2;

        return dummy.next; // merged head
    }

    // Helper to print list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // Example: List1 = 1->2->3->null, List2 = 4->5->null
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(3);

        ListNode l2 = new ListNode(4);
        l2.next = new ListNode(5);

        ListNode merged = mergeTwoLists(l1, l2);
        printList(merged); // Output: 1 -> 2 -> 3 -> 4 -> 5 -> null
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class DIvideByChar{
    public static void main(String[] args) {
        String str = "aaabbbdddccc";
        int n = 3;

        int len = str.length();
        int chars = len/3;
        int temp =0;
        String[] equealStr = new String[n];


        for (int i = 0; i < str.length(); i = i + chars) {
            String parts = str.substring(i, i + chars);
            equealStr[temp] = parts;
            temp++;
        }
        for (String parts : equealStr) {
            System.out.println(parts);

        }
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class MergeToArray {
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4};
        int[] b = {5, 6, 7, 8};

//        int[] c = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
//        System.out.println(Arrays.toString(c));


        int a_len = a.length;
        int b_len = b.length;
        int c_len = a.length + b.length;

        int[] c = new int[c_len];

        for (int i = 0; i < a_len; i++) {
            c[i] = a[i];
        }
        for (int i = 0; i < b_len; i++) {
            c[(a_len) + i] = b[i];
        }
        for (int i = 0; i < c_len; i++) {
            System.out.println(c[i]);
        }
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class VowelWordJ8 {
    public static void main(String[] args) {
        String vowel = "soni singh";
        long vowels = vowel.chars().filter(x -> {
            return x == 'a' || x == 'e' || x == 'i' || x == 'o' || x == 'u';
        }).count();
        System.out.println("Total Vowels are : " + vowels);
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class VowelWord {
    public static void main(String[] args) {

        String str = "soni singh kushwaha";
        int VowelCount = 0;
        int constantCount = 0;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                VowelCount++;
            } else if (c > 'a' && c < 'z') {
                constantCount++;
            }
        }
        System.out.println("VowelCount : " + VowelCount);
        System.out.println("constantCount : " + constantCount);
    }
}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class PalindromeNumber {
    public static void main(String[] args) {
        int no = 121;
        int rem, rev = 0;

        while (no != 0) {
            rem = no % 10;
            rev = rev * 10 + rem;
            no = no / 10;
        }
        System.out.println(rev);
        if (no == rev) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class RemoveDuplicateChar {
    public static void main(String[] args) {
        String str = "programming";
        StringBuilder sb = new StringBuilder();
        str.chars().distinct().forEach(c -> sb.append((char) c));
        System.out.println(sb);
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class SwappingString {
    public static void main(String[] args) {
        String a = "Brajesh";
        String b = "Hi";

        a = a + b;
        b = a.substring(0, a.length() - b.length());
        a = a.substring(b.length());

        System.out.println(a);
        System.out.println(b);
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class LargestNumberOfInteger{
    public static void main(String[] args) {
        String arrs [] ={"3","30","34","5","9"}; // Output: 9534330
        System.out.println(largestNumber(arrs));
    }
    public static String largestNumber(String[] arr) {
        Arrays.sort(arr, (num1, num2) -> (num2 + num1).compareTo(num1 + num2));
        String str = "";
        for (String s : arr) {
            str = str + s;
        }
        return str;
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class Max{
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil");

        Map.Entry<String, Long> stringLongEntry = listOfStrings.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(stringLongEntry.getValue());
        System.out.println(stringLongEntry.getKey());

    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
interface CarBooed{
    String booking(String source, String distance);
}
class MainCar{
    public static void main(String[] args) {
        CarBooed carBooed = (source, distance)->{
            System.out.println("Ola is booked from : " + source + " To " + distance);
            return "Rs 5000";
        };
        System.out.println(carBooed.booking("HYD", "BLR"));


    }
}


//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
interface  Calculator{
    int sum(int x, int y);
}

class Monitor{
    public static void main(String[] args) {
        Calculator n = (x,y) -> {
            System.out.println("Total Marks : " + x + " + " + y);
            return x+y;
        };
        System.out.println(n.sum(30, 20));

    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class Counter{
    private int count = 0;

    public void increment(){
        count++; //Read Modify - write operation
    }
    public int getCount(){
        return count;
    }
}
class RaceCondition{
    public static void main(String[] args) {
        Counter counter = new Counter();

        Thread t1 = new Thread(() -> counter.increment());
        Thread t2 = new Thread(() -> counter.increment());
        t1.start();
        t2.start();
        System.out.println(counter.getCount());
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
interface Brajesh{
    String getBooking();
}
class MainLambdaEpx{
    public static void main(String[] args) {

        Brajesh brajesh = () -> {
            System.out.println("Hello");
            return "This is Booking Successfully !..";
        };
        System.out.println(brajesh.getBooking());

    }
}
//@FunctionalInterface
//interface MyInterface{
//    void sayHello();
//
//    default void syBye() {
//
//    }
//
//     static void getBye() {
//
//    }
//}


//interface Parent{
//   public void sayHello();
//}
//
//@FunctionalInterface
//interface Child extends Parent{
//    public void sayHello();
//
//    default void sayBye() {
//
//    }
//
//    static void getMethod() {
//
//    }
//
//}

//interface Parent{
//    default void sayHello() {
//        System.out.println("Parent");
//    }
//}
//class Child implements Parent {
//    @Override
//    public void sayHello(){
//        System.out.println("Child");
//    }
//
//}
//class MyClassMain{
//    public static void main(String[] args) {
//        Child child = new Child();
//        child.sayHello();
//    }
//}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
interface A{
    default void sayHello() {
        System.out.println("A says Hello");
    }
}

interface B {
    default void sayHello() {
        System.out.println("B says Hello");
    }
}

class MyClass implements A, B {
    public static void main(String[] args) {
        MyClass myClass = new MyClass();
        myClass.sayHello();
    }
        @Override
        public void sayHello () {
            System.out.println("Brajesh Singh");
            B.super.sayHello();
        }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
interface Employee{
    String getSalary();

    String getDes();
}
class Annonominous{
    public static void main(String[] args) {
        Employee employee = new Employee() {
            @Override
            public String getSalary() {
                return "10";
            }

            @Override
            public String getDes() {
                return "Software Engg";
            }
        };
        System.out.println(employee.getSalary());
        System.out.println(employee.getDes());
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class FunctionInterfaceMain{
    public static void main(String[] args) {
        Predicate<Integer> p = (x) -> x > 10;
        System.out.println(p.test(12));

        Function<String, Integer> f = x -> x.length();
        System.out.println(f.apply("Brajesh"));

        Function<Integer, Integer> f1 = (x->x*2);

        System.out.println(f1.apply(10));
    }
}

class TopThreeLaregestNum{
    public static void main(String[] args) {
        List<Integer> listNum = Arrays.asList(1, 2, 3, 4, 5, 2, 1);
        List<Integer> collect = listNum.stream().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList());
        System.out.println(collect);
        Optional<Integer>  nonRepetedNum=listNum.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1).map(Map.Entry::getKey).findFirst();
        System.out.println(nonRepetedNum);
        Optional<Integer> first = listNum.stream().filter(c -> Collections.frequency(listNum, c)>1).findFirst();
        System.out.println("+++++"+first);

    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//abstract class Ax {
//     static Ax(int a) {
//        System.out.println("A constructor");
//    }
//}
//
//class Bx extends Ax {
//    Bx() {
//        System.out.println("B constructor");
//    }
//}
//
//class MainClasses {
//    public static void main(String[] args) {
//        // A a = new A(); // ❌ Not allowed (abstract class)
//
//        Ax a = new Bx();   // Upcasting: reference type A, object type B
//        Bx b1 = new Bx();  // Direct B object
//        Bx b2 = new Bx();  // Another B object
//
////        output:
////        A constructor
////        B constructor
////        A constructor
////        B constructor
////        A constructor
////        B constructor
//
//    }
//}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
abstract class Ax {
    // Normal constructor
    Ax() {
        System.out.println("A constructor");
    }

    // Static block (runs once when class loads)
    static {
        System.out.println("Static block in Ax");
    }

    // Static method
    static void show(int a) {
        System.out.println("Static method in Ax: " + a);
    }
}

class Bx extends Ax {
     Bx() {
        super(); //super() call hoga upcasting  super by default rahata hai
        System.out.println("B constructor");
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class MainClasses {
    public static void main(String[] args) {
        Ax.show(100);   // call static method without object

        Ax a = new Bx();   // constructor chain
        Bx b1 = new Bx();
        Bx b2 = new Bx();
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class MainOrder {
    public static void main(String[] args) {
//        Map<String, Integer> map = new HashMap<>();
//        map.put("Krishna", 16);
//        map.put("Brajesh", 9);
//        map.put("soni", 20);
//        map.put("Raj", 5);
//
//        Map<String, Integer> sortedMap = map.entrySet()
//                .stream()
//                .sorted(Map.Entry.comparingByValue())   //ascending order
//                .collect(Collectors.toMap(
//                        Map.Entry::getKey,
//                        Map.Entry::getValue,
//                        (e1, e2) -> e1, LinkedHashMap::new
//                ));
//        System.out.println(sortedMap);

        int[] a = {1, 2, 3, 4, 5};
        int target = 5;
        for (int i=0; i<a.length; i++){
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] + a[j] == target) {
                    System.out.println("Indexed : " + i + " " + j);
                    break;
                }
            }
        }
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class MainMainMain{
    public static void main(String[] args) {

        try{
            int a = 10, b = 2, c;
            c = a / b;
            System.out.println(c);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            System.out.println("Im in finally");

        }
        System.out.println("Hi Brajesh");
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class Demon {
    void m1() {
        System.out.println("Demo");
    }
}

class TestTest extends Demon {
    int i =10;
    void m1() {
        super.m1();
        System.out.println("Test");
    }
    public static void main(String[] args) {

        Demon t = new TestTest();
        t.m1();

    }
}
//===========this KeyWords =========================================================================
class MainTest{
    int i = 100;

    void show() {
        System.out.println(this.i);
    }

    public static void main(String[] args) {
        MainTest m = new MainTest();
        m.show();
    }
}
//==========================================================================
class Main123{

    public static void main(String[] args) {

        String str = "swiss";

        Set<Character> collect = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1).map(e->e.getKey()).collect(Collectors.toSet());
        System.out.println(collect);

    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class Anagram{
    public static void main(String[] args) {

        String s1 = "Rarae";
        String s2 = "Brajesh";

        s1 = Arrays.stream(s1.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
        s2 = Arrays.stream(s2.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());

        if(s1.equals(s2))
        {
            System.out.println("Anagram : String ");
        }
        else
        {
            System.out.println("Not : Anagram : String");
        }
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class BSINGH{
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 40);
        Optional<Integer> sortedNuber = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println(sortedNuber);
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class ListOrder{
    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(1, 2, 1, 2, 3, 5, 4, 4);
        List<Integer> list2 = Arrays.asList(1, 1, 2, 2, 3, 4, 4);

        Stream.concat(list1.stream(), list2.stream()).distinct().sorted().forEach(System.out::println);

//        list1.stream().filter(list2::contains).distinct().sorted().forEach(System.out::println);

//        Set<Integer> set = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toSet());
//        System.out.println(set);

    }
}