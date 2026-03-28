//Q:3For the given array of Strings, print the length of all the Strings

public class Q3 {
    public static void main(String[] args) {
        String[] arr1 = new String[]{"asda","efsd","sdfsdf",};
        disp(arr1);
    }
   
    public static void disp(String[] arr){
        for (String name : arr) {
            System.out.println(name+" size is "+name.length()+" ");
        }
        System.out.println();
    }
}
