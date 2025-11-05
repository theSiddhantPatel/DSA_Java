
import java.util.*;

public class Main {

    private static boolean condition(String exp, Map<String, Integer> state) {
        String[] ops = {"==", "!=", "<=", ">=", "<", ">"};
        for (String o : ops) {
            int k = exp.indexOf(o);
            if (k < 0) {
                continue;
            }

            String l = exp.substring(0, k).trim();
            String r = exp.substring(k + o.length()).trim();

            int x = state.containsKey(l) ? state.get(l) : parseOrZero(l);
            int y = state.containsKey(r) ? state.get(r) : parseOrZero(r);

            return switch (o) {
                case "==" ->
                    x == y;
                case "!=" ->
                    x != y;
                case "<" ->
                    x < y;
                case ">" ->
                    x > y;
                case "<=" ->
                    x <= y;
                case ">=" ->
                    x >= y;
                default ->
                    false;
            };
        }
        return false;
    }

    private static int parseOrZero(String s) {
        if (s.matches("-?\\d+")) {
            return Integer.parseInt(s);
        }
        return 0;
    }

    private static Map.Entry<List<String>, Integer> slice(List<String> src, int pos, Set<String> stops) {
        List<String> seg = new ArrayList<>();
        int d = 0;
        int j = pos;
        for (; j < src.size(); j++) {
            String ln = src.get(j).trim();

            if (ln.startsWith("if") || ln.startsWith("for")) {
                d++;
            } else if (ln.equals("end")) {
                if (d == 0 && stops.contains("end")) {
                    break;
                }
                d--;
            } else if (stops.contains(ln) && d == 0) {
                break;
            }

            seg.add(src.get(j));
        }
        return new AbstractMap.SimpleEntry<>(seg, j);
    }

    private static List<String> exec(List<String> lines, Map<String, Integer> mem) {
        List<String> out = new ArrayList<>();
        for (int p = 0; p < lines.size();) {
            String raw = lines.get(p).trim();
            if (raw.isEmpty()) {
                p++;
                continue;
            }

            String[] parts = raw.split("\\s+", 2);
            String head = parts[0];

            if (head.equals("print")) {
                String v = parts.length > 1 ? parts[1].trim() : "";
                out.add(mem.containsKey(v) ? String.valueOf(mem.get(v)) : v);
                p++;
            } else if (head.equals("if")) {
                String cond = parts.length > 1 ? parts[1] : "";
                boolean ok = condition(cond, mem);
                p++;

                var yesBlk = slice(lines, p, Set.of("No", "end"));
                List<String> yes = yesBlk.getKey();
                p = yesBlk.getValue();

                List<String> noBlk = new ArrayList<>();
                if (p < lines.size() && lines.get(p).trim().equals("No")) {
                    var n = slice(lines, p + 1, Set.of("end"));
                    noBlk = n.getKey();
                    p = n.getValue();
                }

                if (p < lines.size() && lines.get(p).trim().equals("end")) {
                    p++;
                }

                out.addAll(exec(ok ? yes : noBlk, new HashMap<>(mem)));
            } else if (head.equals("for")) {
                String[] args = parts[1].trim().split("\\s+");
                String id = args[0];
                int from = mem.getOrDefault(args[1], parseOrZero(args[1]));
                int to = mem.getOrDefault(args[2], parseOrZero(args[2]));

                var blk = slice(lines, p + 1, Set.of("end"));
                List<String> body = blk.getKey();
                p = blk.getValue();
                if (p < lines.size() && lines.get(p).trim().equals("end")) {
                    p++;
                }

                for (int val = from; val <= to; val++) {
                    mem.put(id, val);
                    out.addAll(exec(body, new HashMap<>(mem)));
                }
            } else {
                p++;
            }
        }
        return out;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> all = new ArrayList<>();
        while (sc.hasNextLine()) {
            String t = sc.nextLine();
            if (!t.isEmpty()) {
                all.add(t);
            }
        }

        if (all.size() < 2) {
            return;
        }

        String[] keys = all.get(all.size() - 2).trim().split("\\s+");
        String[] vals = all.get(all.size() - 1).trim().split("\\s+");

        Map<String, Integer> mem = new HashMap<>();
        for (int i = 0; i < keys.length && i < vals.length; i++) {
            mem.put(keys[i], parseOrZero(vals[i]));
        }

        List<String> prog = all.subList(0, all.size() - 2);
        List<String> res = exec(prog, mem);

        for (String s : res) {
            System.out.println(s);
        }
    }
}
