    import java.util.*;
public class Stream {
    public static void main(String[] args) {
        int size = 10000;
        List <Integer> nums = new ArrayList<>(size);
        Random ran = new Random();
        for(int i = 1;i<=size;i++){
            nums.add(ran.nextInt(100));
        }
        long sseq = System.currentTimeMillis();
        int sum1 = nums.stream()
                        .map(i->i*2)
                        .mapToInt(i->i)
                        .sum();
        long eseq = System.currentTimeMillis();

        long spara = System.currentTimeMillis();
        int sum2 = nums.parallelStream()
                        .map(i->i*2)
                        .mapToInt(i->i)
                        .sum();
        long epara = System.currentTimeMillis();

        System.out.println(sum1+" "+sum2);
        System.out.println(eseq-sseq);
        System.out.println(epara-spara);
    }
}
