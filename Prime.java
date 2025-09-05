public class Prime {

    //check if the number is prime
    public static boolean prime(int n){
        if(n==2){
            return true;
        }
               for(int i=2;i<n;i++){
               //     for(int i=2;i<=Math.sqrt(n);i++)      this is the optimised code !!
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    // primes in range
    public static void primesInRange(int n){
        for(int i=2;i<=n;i++){
            prime(i);
            System.out.print(i + " ");
        }

    }

    public static void main(String args[]){
        primesInRange(20);
    }
}
