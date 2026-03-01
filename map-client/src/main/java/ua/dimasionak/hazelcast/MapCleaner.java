package ua.dimasionak.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;
import java.util.Map;

public class MapCleaner {
    public static void main(String[] args) {
        HazelcastInstance client = HazelcastClient.newHazelcastClient();
        Map<String, Integer> map = client.getMap("lock-test");
        map.clear();
        System.out.println("Map cleared");
        client.shutdown();
    }
}