package ua.dimasionak.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

public class PessimisticLockIncrement {

    public static void main(String[] args) {
        HazelcastInstance client = HazelcastClient.newHazelcastClient();
        IMap<String, Integer> map = client.getMap("lock-test");

        map.putIfAbsent("key", 0);

        long start = System.currentTimeMillis();

        for (int k = 0; k < 10_000; k++) {
            map.lock("key");
            try {
                var value = map.get("key");
                value++;
                map.put("key", value);
            } finally {
                map.unlock("key");
            }
        }

        long end = System.currentTimeMillis();
        System.out.println("Final value: " + map.get("key"));
        System.out.println("Time: " + (end - start) + " ms");
        client.shutdown();
    }
}