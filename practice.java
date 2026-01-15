import java.util.ArrayList;
public class practice{
public static void main(String [] args){
        
        //GoldBach(4);
        //GoldBach(8);
        //GoldBach(10);
        
        ArrayList <Integer> a = new ArrayList();
        for (int i = 1; i< 10; i++){
           a.add(i); 
        }
        
        ArrayList <Integer> b = new ArrayList();
        
        for (int i = 1; i<6;i++){
            b.add(i);
        }
        
        ArrayList<Integer> result = add(a,b);
        for (int i = 0; i<result.size();i++){
            System.out.print(result.get(i) + ", ");
        }
        
    }
public static ArrayList <Integer> sieve(int n){ 
        ArrayList <Integer> prime = new ArrayList();
        boolean[] arr = new boolean[n];
        for (int i = 2;i< n;i++){
            arr[i] = true;
            
        }
        
        arr[0] = false;
        arr[1] = false;
        
        
        for (int i = 0;i< n;i++){
            if(arr[i]){
                for(int k = i*i; k<n; k++){
                    if(k%i == 0) arr[k] = false;
                }
            }
        }
        for (int i = 2;i<n;i++){
            if(arr[i]) prime.add(i);
        }
        return prime;
    }
public static void GoldBach(int n){
    ArrayList <Integer> prime = sieve(n);
    
    for(int i = 0; i<prime.size();i++){
        int a = prime.get(i);
        for(int j = 0; j<prime.size();j++){
            int b = prime.get(j);
            if(a+b == n){
                System.out.println(a + ", " + b);
                return;
                
            }
        }
        
    }
    
    
    
}

public static ArrayList <Integer> add(ArrayList <Integer> a, ArrayList <Integer> b){
    int carry = 0;
    int i = 0;
    int sum = 0;
    ArrayList <Integer> result = new ArrayList();
    
    a = reverse(a);
    b = reverse(b);
    
    while (i < a.size() || i < b.size()){
        int digitA = 0;
        int digitB = 0;
        
        if (i<a.size()) digitA = a.get(i);
        
        if(i<b.size()) digitB = b.get(i);
        
        sum = digitA + digitB + carry;
        
        result.add(sum%10);
        
        carry = sum/10;
        
        i++;
        
        
    }
    
    if (carry > 0) result.add(carry);
    
    
    return reverse(result);
    
    

    
    
    
    
}

public static ArrayList<Integer> reverse(ArrayList<Integer> arr){
    int index = arr.size()-1;
    for(int k= 0; k<arr.size()/2;k++){
        int temp = arr.get(index);
        
        arr.set(index,arr.get(k));
        arr.set(k, temp);
        
        index--;
        
    }
    
    return arr;
}
    
}