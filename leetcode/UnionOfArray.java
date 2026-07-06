import java.util.List;

void main() {
    int a[] = { 1, 2, 3, 4, 5 };
    int b[] = { 1, 2, 3, 6, 7 };
    List<Integer> list = findUnion1(a, b);
    System.out.println(list);
}

// my approch
public static ArrayList<Integer> findUnion(int a[], int b[]) {
    // code here

    Set<Integer> set = new TreeSet<>();
    for (int i = 0; i < a.length; i++) {
        set.add(a[i]);
    }

    for (int i = 0; i < b.length; i++) {
        set.add(b[i]);
    }

    ArrayList<Integer> list = new ArrayList<>(set);
    return list;
}

// two pointer

/* 
We use `list.size() == 0` to check whether the list is empty before accessing the last element. 
Initially, the list has no elements, so `list.get(list.size()-1)` would cause an `IndexOutOfBoundsException`. 
Therefore, if the list is empty, we directly add the first element. 
After that, we compare current elements with the last inserted element to avoid duplicates.
*/

public static ArrayList<Integer> findUnion1(int a[], int b[]) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();

       int i=0 , j =0;
       while(i<a.length && j< b.length){
            if(a[i]<b[j]){
                if(list.size()==0 || list.get(list.size()-1) != a[i]){
                list.add(a[i]);
                }
                i++;
            }
            else if(b[j]< a[i]){
                if(list.size()==0 || list.get(list.size()-1)!= b[j]){
                    list.add(b[j]);
                }
                j++;
            }else{
                if(list.size()==0 || list.get(list.size()-1)!= a[i]){
                    list.add(a[i]);
                }
                i++;
                j++;
            }
       }
        
        while(i<a.length){
            if(list.get(list.size()-1) != a[i]){
                list.add(a[i]);
            }
            i++;
        }
        
         while(j<b.length){
            if(list.get(list.size()-1) != b[j]){
                list.add(b[j]);
            }
            j++;
        }
        return list;
    }