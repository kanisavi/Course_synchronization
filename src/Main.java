import java.util.*;

public class Main {
    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {
        List<Thread> threads = new ArrayList<>();

        for (int m = 1; m <= 100; m++) {
            Runnable logic = () -> {
                synchronized (sizeToFreq) {
                    String route = generateRoute("RLRFR", 100);
                    int count = 0;
                    for (int i = 0; i < route.length(); i++) {
                        if (route.charAt(i) == 'R') {
                            count++;
                        }
                    }
                    if (sizeToFreq.containsKey(count)) {
                        sizeToFreq.put(count, sizeToFreq.get(count) + 1);
                    } else {
                        sizeToFreq.put(count, 1);
                    }
                    System.out.printf("Маршрут: %s Кол-во R: %-3d\n", route, count);
                }
            };
            Thread thread = new Thread(logic);
            threads.add(thread);
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        int maxCount = Collections.max(sizeToFreq.values());
        int maxCountKey = 0;
        for (int key : sizeToFreq.keySet()) {
            if (maxCount == sizeToFreq.get(key)) {
                maxCountKey = key;
                break;
            }
        }
        System.out.printf("Самое частое количество повторений %d (встретилось %d раз)\n", maxCountKey, maxCount);
        System.out.println("Другие размеры:");
        for (Map.Entry<Integer, Integer> kv : sizeToFreq.entrySet()) {
            int key = kv.getKey();
            if (key == maxCountKey) {
                continue;
            } else {
                System.out.printf("- %d (%d раз)\n", key, kv.getValue());
            }
        }
    }

    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));
        }
        return route.toString();
    }
}
