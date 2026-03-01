package ua.dimasionak.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

public class OptimisticLockIncrement {

    public static void main(String[] args) {
        HazelcastInstance client = HazelcastClient.newHazelcastClient();
        IMap<String, Integer> map = client.getMap("lock-test");

        map.putIfAbsent("key", 0);

        long start = System.currentTimeMillis();

        for (int k = 0; k < 10_000; k++) {
            for (;;) {
                var oldValue = map.get("key");
                var newValue = oldValue + 1;
                if (map.replace("key", oldValue, newValue)) {
                    break;
                }
            }
        }

        long end = System.currentTimeMillis();
        System.out.println("Final value: " + map.get("key"));
        System.out.println("Time: " + (end - start) + " ms");
        client.shutdown();
    }
}