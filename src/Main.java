import todelete.MyGenericClass;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static List<String> lista;
    private static List<String> numeros;


    public static void main(String[] args) {
        int[] arr1 = {1,2,3,1};
        int[] arr2 = {1,2,3,4};
        System.out.println(containsDuplicate(arr2));
    }

    public static boolean containsDuplicate(int[] nums) {
        int[] res = Arrays.stream(nums).distinct().toArray();
        return Arrays.equals(nums, res);
    }

    public static boolean containsDuplicate2(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int[] res = Arrays.stream(nums).filter(x -> !set.add(x)).toArray();
        return res.length >= 1;
    }

    public static boolean isValidParentheses(String s) {
        Stack<Character> stack = new Stack<>();
        for(char braket: s.toCharArray()){
            if(braket == '(' || braket == '[' || braket == '{'){
                stack.add(braket);
            }else{
                if(stack.isEmpty() || !isMatching(stack.pop() ,braket)){
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private static boolean isMatching(char open, char close){
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}');
    }

    public static List<Integer> listDuplicates(List<Integer> list){
        List<Integer> duplicates = new ArrayList<>();
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for(Integer number: list){
            frequencyMap.put(number, frequencyMap.getOrDefault(number, 0));
        }
        return duplicates;
    }

    public static void printOdds(){
        int x = 3;
        boolean bool = x % 2 != 0;
        System.out.println(x + " is Odd?: " + bool);
    }

    public static void iterateHashMap(){
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("One", 1);
        hashMap.put("Two", 2);
        hashMap.put("Three", 3);

        for(Map.Entry<String, Integer> entry: hashMap.entrySet()){
            System.out.println("Key:" + entry.getKey());
            System.out.println("Value:" + entry.getValue());
        }
    }

    public static int[] plusOne(int[] digits) {

        /*
        * int[] arr2 = {9};
        int[] arr3 = {9,8,7,6,5,4,3,2,1,0};
        int[] arr4 = {6,1,4,5,3,9,0,1,9,5,1,8,6,7,0,5,5,4,3};
        int[] arr = {7,2,8,5,0,9,1,2,9,5,3,6,6,7,3,2,8,4,3,7,9,5,7,7,4,7,4,9,4,7,0,1,1,1,7,4,0,0,9};
        int[] res = plusOne(arr2);
        System.out.println(res);
        * */
        int n = digits.length;
        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] newDigits = new int[n + 1];
        newDigits[0] = 1;
        return newDigits;
    }

    public static int lengthOfLastWord(String s) {

        /*
        String str = "   fly me   to   the moon  ";
        int lenght = lengthOfLastWord(str);
        * */
        String[] strArr = s.trim().split(" ");
        return strArr[strArr.length -1 ].length();
    }


    public static int binarySearch(int[] arr, int target){
        /*
        int[] arr = {1,3,5,6};
        int index = binarySearchIndex2(arr, 7);
        * */
        int left = 0;
        int right = arr.length - 1;
        while(left <= right){
            int mid = left + (right - left) /2;

            if(arr[mid] == target){
                return mid;
            }

            if(arr[mid] < target){
                left = mid +1;
            }else{
                right = mid-1;
            }
        }

        return left;
    }


    public static int searchInsert(int[] nums, int target) {

        /*
        * int[] nums = {1,2,3,3,4,5,5,6};
        int res = searchInsert(nums, 2);
        System.out.println(res);
        * */
        int start = 0;
        int end = nums.length-1;
         while(start <= end){
             int mid = start + (end-start)/2;
             if(nums[mid] == target) return mid;
             else if (nums[mid] > target) end = mid -1;
             else start = mid+1;
         }
         return start;
    }


    public static int removeElement(int[] nums, int val) {
        int j=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] != val){
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }

    public static int removeDuplicates(int[] nums){
        int j=1;
        for(int i=1; i<nums.length; i++){
            if(nums[i] != nums[i-1]){
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        return dummy.next;
    }

    /*
    mergeTwoLists
    // Create list1: 1 -> 2 -> 4
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(2);
        list1.next.next = new ListNode(4);

        // Create list2: 1 -> 3 -> 4
        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(4);

        // Merge the two lists
        ListNode mergedList = mergeTwoLists(list1, list2);

        // Print the merged list
        while (mergedList != null) {
            System.out.print(mergedList.val + " ");
            mergedList = mergedList.next;
        }

        class ListNode {
            int val;
            ListNode next;
            ListNode(int val) {
                this.val = val;
            }
        }
    * */

    public static void searchProblem(){
        int[] array = {1,9, -10, 239}; // Values in this case are unique.
        // 1 - Find a negative value, then find value = 239 and then find value = 1000

        System.out.println(Arrays.toString(array));

        // Slow solution - Performance = O(n)
        for(int i=0; i<array.length; i++){
            if(array[i] <0){
                System.out.println("We found a negative value");
            }
        }
        System.out.println("Finish");


        // Better solution - below solution has a time complxity of 0(Logn)
        Arrays.sort(array); // Set up for solving problems
        System.out.println("Sorted array below");

        System.out.println(Arrays.toString(array));

        System.out.println("---------------------------");


        //Requirements of binary search
        // 1.- The Array has to be sorted.
        // 2.- The values are unique

        boolean negativeValue = array[0] < 0 ? true: false;
        int indexOfValue = Arrays.binarySearch(array, 239);
        int indexOfValueTwo = Arrays.binarySearch(array, 1000);

        System.out.println(negativeValue);
        System.out.println(indexOfValue);
        System.out.println(indexOfValueTwo);
    }

    private static int[] twoSum(int[] arr, int target){

        /*
        Main
        int[] arr =  {2,11,15, 7};
        int[] arrResult = twoSum(arr, 9);
        System.out.println(Arrays.toString(arrResult));
        */

        HashMap<Integer, Integer> numMap = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            int result = target - arr[i];
            if(numMap.get(result) != null){
                return new int[]{numMap.get(result), i};
            }else{
                numMap.put(arr[i], i);
            }
        }
        return null;
    }

    public static boolean isPalindrome(int num){
        //121 - System.out.println(isPalindrome2(121));
        int sum = 0;
        int temp = num;

        while(temp > 0){
            int moduleRes = temp % 10;
            sum = (sum * 10) + moduleRes;
            temp /= 10;
        }
        return num ==sum;
    }


    public static List<Integer> reverseList(List<Integer> arr){
        // HackerRank
        int middle = arr.size()/2;
        for(int i=0; i<middle; i++){
            int aux = arr.get(i);
            int last = arr.size()-1-i;

            arr.set(i, arr.get(last));
            arr.set(last, aux);
        }
        return arr;
    }

    public static int[] bubbleSort(int[] arr){
        //int[] arr = {4,2,3,1};
        for(int i=0; i< arr.length-1; i++){
            for(int y=0; y< arr.length-1-i; y++){
                if(arr[y] > arr[y+1]){
                    int temp = arr[y];
                    arr[y] = arr[y+1];
                    arr[y+1] = temp;
                }
            }
        }
        return arr;
    }

    public static boolean isValidParentesis(String str){

        List<String> stack = new ArrayList<>();
        String[] arr = str.split("");

        String brackets = "(){}[]";
        String openBrackets = "({[";

        HashMap<String, String> map = new HashMap<>();
        map.put(")", "(");
        map.put("]", "[");
        map.put("}", "{");

        for(String chr: arr){

            // Validate if is a bracket
            if(!brackets.contains(chr)){
                continue;
            }

            // Check if is an open bracket
            if(openBrackets.contains(chr)){
                stack.add(chr);
                continue;
            }

            // - At this point the element is a closed bracket
            // Get open bracket type
            // Get last stack element
            String openBracketType = map.get(chr);
            int topElement = stack.size()-1;
            if(stack.get(topElement).equals(openBracketType)){
                stack.remove(topElement);
                continue;
            }

            return false;
        }

        if(stack.size() >0){
            return false;
        }

        return true;
    }

    public static String longestCommonPrefix(String[] strs) {
        if(strs.length ==0) return "";

        String prefix = strs[0];
        for(int i=1; i< strs.length; i++){
            while(strs[i].indexOf(prefix) != 0){
                prefix = prefix.substring(0 , prefix.length()-1);
            }
        }
        return prefix;
    }

    public static void starCaise(int n){
        // HackerRank
        int spaces = n-1;
        int spacesIteration = 1;
        while(spacesIteration <=n){
            for(int i=0; i<n; i++){
                if(i < spaces){
                    System.out.print(" ");
                    continue;
                }
                System.out.print("#");
            }
            spaces--;
            spacesIteration++;
            System.out.println();
        }
    }

    public static int diagonalDifference(List<List<Integer>> arr) {
        int sum_left_right = 0;
        int sum_right_left = 0;

        int rows = arr.size();
        int columns = arr.get(0).size();

        int x = 0;
        int y = 0;
        int yRev = arr.size()-1;

        while(x < rows && y < columns && yRev >=0){
            sum_left_right += arr.get(x).get(y);
            sum_right_left += arr.get(x).get(yRev);

            x++;
            y++;
            yRev--;
        }

        return Math.abs(sum_left_right - sum_right_left);
    }

    public static List<Integer> rotateLeft(List<Integer> list, int d){

        /*
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(rotateLeft(list, 2));
        */

        // 1,2,3,4,5
        // 3,4,5,1,2
        int sizeList = list.size();
        int rotateIndex = d;
        List<Integer> newList = new ArrayList<>();

        while(rotateIndex < sizeList){
            newList.add(list.get(rotateIndex));
            rotateIndex++;
        }

        rotateIndex = 0;
        while(rotateIndex < d){
            newList.add(list.get(rotateIndex));
            rotateIndex++;
        }

        return newList;
    }

    // Stream Java 8
    public static void filter(){
        lista.stream().filter( x -> x.startsWith("M")).forEach(System.out::println);
    }

    public static void sorted(){
        numeros.stream().sorted((x,y) -> x.compareTo(y)).forEach(System.out::println);
    }

    public static void transform(){
        numeros.stream().map(x -> Integer.parseInt(x)+1).forEach(System.out::println);
    }

    public static void limit(){
        numeros.stream().limit(2).forEach(System.out::println);
    }

    public static void init(){
        lista = new ArrayList<>();
        lista.add("Mito");
        lista.add("Code");
        lista.add("Jaime");
        lista.add("MitoCode");

        numeros = new ArrayList<>();
        numeros.add("4");
        numeros.add("2");
        numeros.add("3");
        numeros.add("1");
    }


    public static void sort(){
        List<String> list = new ArrayList<>();
        list.add("Zavatecas");
        list.add("Chihuahua");
        list.add("Altaria");

        //Sort Imperativo
        /*Collections.sort(list, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });*/

        // Lambda
        Collections.sort(list, (String p1, String p2) -> p1.compareTo(p2));

        for(String elm: list){
            System.out.println(elm);
        }


    }

    public static void calculate(){
        /*Operation operation = new Operation() {
            @Override
            public double calculateProm(double n1, double n2) {
                return (n1 + n2) /2;
            }
        };*/


        //Operation operation = (double n1,double n2) -> (n1 + n2) /2;
        //String result = () -> System.out::println;

        // Without types
        //Operation operation = (n1, n2) -> (n1 + n2) /2;

        // Without parameteres
        //Operation operation = () -> 2;

        // With { }
        /*Operation operation = (double n1,double n2) -> {
            double a = 2.0;
            System.out.println(a);
            return (n1 + n2) /2;
          };
        */

        //System.out.println(operation.calculateProm(2,3));
    }
    // Stream Java 8

    public static int hourglassSum(List<List<Integer>> list){

        int sum = Integer.MIN_VALUE;

        int rows = list.size();
        int columns = list.get(0).size();
        for(int i=0; i< columns-2; i++){
            for(int y=0; y < rows-2; y++){
                int current_sum = list.get(i).get(y) + list.get(i+1).get(y) + list.get(i+2).get(y)
                    + list.get(i+1).get(y+1)
                    + list.get(i).get(y+2) + list.get(i+1).get(y+2) + list.get(i+2).get(y+2);

                sum = Math.max(sum, current_sum);
            }
        }

        return sum;
    }
}

class ListNode {
    int val;
    ListNode next;
    ListNode(int val) {
        this.val = val;
    }
}

/*
-9 -9 -9  1  1  1
 0 -9  0  4  3  2
-9 -9 -9  1  2  3
 0  0  8  6  6  0
 0  0  0 -2  0  0
 0  0  1  2  4  0
-----------
1 1 1 0 0 0
0 1 0 0 0 0
1 1 1 0 0 0
0 0 0 0 0 0
0 0 0 0 0 0
0 0 0 0 0 0
*/
/*
        List<Integer> listColumn1 = new ArrayList<>();
        List<Integer> listColumn2 = new ArrayList<>();
        List<Integer> listColumn3 = new ArrayList<>();
        List<Integer> listColumn4 = new ArrayList<>();
        List<Integer> listColumn5 = new ArrayList<>();
        List<Integer> listColumn6 = new ArrayList<>();

        List<List<Integer>> mainList = new ArrayList<>();

        listColumn1.add(1);
        listColumn1.add(0);
        listColumn1.add(1);
        listColumn1.add(0);
        listColumn1.add(0);
        listColumn1.add(0);

        listColumn2.add(1);
        listColumn2.add(1);
        listColumn2.add(1);
        listColumn2.add(0);
        listColumn2.add(0);
        listColumn2.add(0);

        listColumn3.add(1);
        listColumn3.add(0);
        listColumn3.add(1);
        listColumn3.add(0);
        listColumn3.add(0);
        listColumn3.add(0);

        listColumn4.add(0);
        listColumn4.add(0);
        listColumn4.add(0);
        listColumn4.add(0);
        listColumn4.add(0);
        listColumn4.add(0);

        listColumn5.add(0);
        listColumn5.add(0);
        listColumn5.add(0);
        listColumn5.add(0);
        listColumn5.add(0);
        listColumn5.add(0);

        listColumn6.add(0);
        listColumn6.add(0);
        listColumn6.add(0);
        listColumn6.add(0);
        listColumn6.add(0);
        listColumn6.add(0);

        mainList.add(listColumn1);
        mainList.add(listColumn2);
        mainList.add(listColumn3);
        mainList.add(listColumn4);
        mainList.add(listColumn5);
        mainList.add(listColumn6);
*/

/*

        List<Integer> listColumn1 = new ArrayList<>();
        List<Integer> listColumn2 = new ArrayList<>();
        List<Integer> listColumn3 = new ArrayList<>();
        List<Integer> listColumn4 = new ArrayList<>();
        List<Integer> listColumn5 = new ArrayList<>();
        List<Integer> listColumn6 = new ArrayList<>();

        List<List<Integer>> mainList = new ArrayList<>();

        listColumn1.add(-9);
        listColumn1.add(0);
        listColumn1.add(-9);
        listColumn1.add(0);
        listColumn1.add(0);
        listColumn1.add(0);

        listColumn2.add(-9);
        listColumn2.add(-9);
        listColumn2.add(-9);
        listColumn2.add(0);
        listColumn2.add(0);
        listColumn2.add(0);

        listColumn3.add(-9);
        listColumn3.add(0);
        listColumn3.add(-9);
        listColumn3.add(8);
        listColumn3.add(0);
        listColumn3.add(1);

        listColumn4.add(1);
        listColumn4.add(4);
        listColumn4.add(1);
        listColumn4.add(6);
        listColumn4.add(-2);
        listColumn4.add(2);

        listColumn5.add(1);
        listColumn5.add(3);
        listColumn5.add(2);
        listColumn5.add(6);
        listColumn5.add(0);
        listColumn5.add(4);

        listColumn6.add(1);
        listColumn6.add(2);
        listColumn6.add(3);
        listColumn6.add(0);
        listColumn6.add(0);
        listColumn6.add(0);

        mainList.add(listColumn1);
        mainList.add(listColumn2);
        mainList.add(listColumn3);
        mainList.add(listColumn4);
        mainList.add(listColumn5);
        mainList.add(listColumn6);
*/