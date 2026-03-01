package ua.dimasionak.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;
import java.util.Map;

public class NoLockIncrement {

    public static void main(String[] args) throws InterruptedException {
        HazelcastInstance client = HazelcastClient.newHazelcastClient();
        Map<String, Integer> map = client.getMap("lock-test");

        map.putIfAbsent("key", 0);

        for (int k = 0; k < 10_000; k++) {
            var value = map.get("key");
            value++;
            map.put("key", value);
        }

        System.out.println("Final value: " + map.get("key"));
        client.shutdown();
    }
}