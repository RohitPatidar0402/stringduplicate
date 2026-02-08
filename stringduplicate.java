import java.util.*;

class stringduplicate {
    public static void main(String ar[]) {
        Scanner sc=new Scanner(System.in);
		String str = sc.next();

        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for (char ch : str.toCharArray()) {
            set.add(ch);   // 
        }

        StringBuilder res = new StringBuilder();
        for (char ch : set) {
            res.append(ch);
        }

        System.out.println("original " + str);
        System.out.println("new " + res.toString());
    }
}
