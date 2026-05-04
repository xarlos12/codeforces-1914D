import java.util.*;

public class Main {
    static class Pair {
        int val, idx;
        Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            List<Pair> a = new ArrayList<>();
            List<Pair> b = new ArrayList<>();
            List<Pair> c = new ArrayList<>();
            for (int i = 0; i < n; i++) a.add(new Pair(sc.nextInt(), i));
            for (int i = 0; i < n; i++) b.add(new Pair(sc.nextInt(), i));
            for (int i = 0; i < n; i++) c.add(new Pair(sc.nextInt(), i));
            a.sort((x, y) -> y.val - x.val);
            b.sort((x, y) -> y.val - x.val);
            c.sort((x, y) -> y.val - x.val);
            long ans = 0;
            for (int i = 0; i < Math.min(n, 3); i++) {
                for (int j = 0; j < Math.min(n, 3); j++) {
                    for (int k = 0; k < Math.min(n, 3); k++) {
                        if (a.get(i).idx != b.get(j).idx && a.get(i).idx != c.get(k).idx && c.get(k).idx != b.get(j).idx) {
                            ans = Math.max(ans, (long) a.get(i).val + b.get(j).val + c.get(k).val);
                        }
                    }
                }
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
