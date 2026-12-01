class LaunchStr2 {
    public static void main(String[] args) {
        //Immutable string as created by two ways ==Using string literals and new keyword
        String str1 = "Durgesh";
        String st2 = "Durgesh";
        //== =>operator inside the string compared references
        //What happens behind the scenes?
        //Java maintains a special area inside the heap memory called the String Pool (also known as the String Constant Pool).In the string constant pools duplicate value is not allowed
        //When you write "Hello":
        //- Java checks whether "Hello" already exists in the String Pool.
        //- If it doesn't exist, Java creates a String object in the pool.
        //- If it already exists, Java reuses that existing object.
        System.out.println(str1 == st2);

        String st3 = new String("Durgesh");
        String st4 = new String("DUrgesh");

        //The new keyword creates a separate String object in the Heap memory.In heap memory duplicate are allowed
        // st1 and st2 each refer to their own separate Heap objects,
        System.out.println(st3 == st4);

        //Different comparison method in java
        //1=equals==Compared the value of both string if matching value it return string....otherwise false.This is case sensitive
        System.out.println("The output for equals is=" + st3.equals(st4));

        //2=.equalsIgnoreCase()==This is case insensitive comparison .It compares String content while ignoring uppercase and lowercase differences.
        System.out.println("The value for equalsIgnoreCase() is = " + st3.equalsIgnoreCase(st4));

        //3=compareTo() ==In Java, the String.compareTo() method compares two strings lexicographically (alphabetically) based on the Unicode value of each character. It is commonly used for sorting strings
         //Return Values
          // The method returns an int that tells you how the two strings compare:
          //• Zero (0). Both strings are identical (same characters and same length).
         //Negative integer (< 0). string1 comes lexicographically before string2.
          // Positive integer (> 0). string1 comes lexicographically after string2.

        //4=compareToIgnoreCase() (Lexicographical comparison ignoring case)==It compares Strings lexicographically but ignores case differences.

        //5=.length()==To find the length of the Strings
        System.out.println("The length of string s4 is " + st4.length());

        //6=charAt() – Get a character at a specific index
        System.out.println("The char index of 0 value  in str4 is"+st4.charAt(0));

        //7=substring() – Extract part of a String
        //substring(startIndex)
        //substring(startIndex, endIndex)
        //Note==Startindex is included and endIndex is excluded
        System.out.println("The substring of st4 is="+st4.substring(4));
        System.out.println("The substring of st4 in between 2 and 4 is="+st4.substring(2,4));


        //8=trim() – Remove leading and trailing spaces
        //Note==.trim() method doesnot remove the in between spaces
        String st6="       Java Developer";
        System.out.println(st6.trim());

        //9=replace() – Replace characters or text.
        //It chan replace the character inside the text suppose in Java developer is want to replace J char with A then sout(st6.replace("J","A"))
        System.out.println(st6.replace("J","A").trim());

        //10=In Java, the String.split() method breaks a string into an array of substrings (String[]) based on a given delimiter (a regular expression). It is commonly used to parse comma-separated values (CSV), extract words from a sentence, or split file paths.
//        public class SplitExample {
//            public static void main(String[] args) {
//                String data = "Apple,Banana,Mango";
//                String[] fruits = data.split(",");
//                for (String fruit : fruits) {
//                    System.out.println(fruit);
//                }
//                // Output:
//                // Apple
//                // Banana
//                // Mango
//            }
//        }
        //11=startsWith() – Check starting text and endsWith() – Check ending text ==If matches then it returns true and false
        //12=isEmpty() – Check whether String length is zero==It checks wheather string length is zero if zero then return true otherwise false
        //13=The concat() method joins two Strings and returns a new String.And the new string which i will gets it will be immutable in nature.Concat method always returns a new string
        String st7="Durgesh";
        String st8="Upadhyay";
        System.out.println(st7.concat(st8));
        //+ operator=It is also used for concat
        String name = "Durgesh";

        System.out.println(name.concat(" 0989372"));
        System.out.println(name + " 899"+"Durgesh");


//        Note =concat() vs + operator
//        concat()	+ operator
//        str1.concat(str2)	str1 + str2
//        String method	Java concatenation operator
//        Joins Strings	Joins Strings and can also concatenate other values
//        Cannot directly concatenate a primitive argument as a String method argument	Can concatenate numbers and other values with Strings
    }

}

