import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class A {
    public static void main(String[] args) {
        System.out.println("Hello");

        List<Integer> li = Arrays.asList(1, 4, 5, 6);
        Optional<Integer> s = li.stream().reduce((a, b) -> a + b);
        System.out.println("summm : " + s.get());

        List<Integer> li1 = Arrays.asList(1, 2, 3);
        double avg = li1.stream().mapToInt(e -> e).average().getAsDouble();
        System.out.println("avgg :" + avg);

        // Square, >100, avg
        List<Integer> li2 = Arrays.asList(1, 2, 3);
        double sqandavg = li2.stream().map(e -> e * e).filter(e -> e > 1).mapToInt(e -> e).average().getAsDouble();
        System.out.println("sqandavgg :" + sqandavg);

        List<Integer> li3 = Arrays.asList(11, 2, 3, 45, 67);
        List<Integer> even = li3.stream().filter(e -> e % 2 == 0).collect(Collectors.toList());

        System.out.println("evenn : " + even);

        List<Integer> odd = li3.stream().filter(e -> e % 2 != 0).collect(Collectors.toList());
        System.out.println("odd : " + odd);

        List<Integer> li4 = Arrays.asList(1, 1, 3, 6, 7);
        List<Integer> Dups = li4.stream().filter(e -> Collections.frequency(li4, e) > 1).collect(Collectors.toList());
        System.out.println("Duplicates : " + Dups);

        Set<Integer> dupNum = new HashSet<Integer>();
        Set<Integer> dup = li4.stream().filter(e -> !dupNum.add(e)).collect(Collectors.toSet());
        System.out.println("second way dups : " + dup);

        List<Integer> li5 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        int max = li5.stream().max(Comparator.comparing(Integer::valueOf)).get();
        System.out.println("Maximum : " + max);

        li5.stream().min(Comparator.comparing(Integer::valueOf)).get();

        li5.stream().max(Comparator.comparing(Integer::valueOf)).get();
        li5.stream().min(Comparator.comparing(Integer::valueOf)).get();

        li5.stream().max(Comparator.comparing(Integer::valueOf)).get();

        // second lowest and highest

        int secH = li5.stream().sorted(Collections.reverseOrder()).distinct().limit(2).skip(1).findFirst().get();
        int secH1 = li5.stream().sorted(Collections.reverseOrder()).distinct().skip(1).findFirst().get();


        
    }
}