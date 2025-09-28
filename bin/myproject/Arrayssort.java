import java.io.*;
import java.util.*;

public class Arrayssort {
    public static void main(String[] srg){
        Scanner sc= new Scanner(System.in);
        int[] intArr = {122,34,57};
        Arrays.sort(intArr);
        System.out.println(Arrays.toString(intArr));
        String[] strArr={"e","w","t"};
        Arrays.sort(strArr);
        System.out.println(Arrays.toString(strArr));
    }
    
}
