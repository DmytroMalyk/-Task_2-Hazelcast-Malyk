package ua.dimasionak.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;

import java.util.Map;

public class MapWriter {

    public static void main(String[] args) {

        HazelcastInstance client =
                HazelcastClient.newHazelcastClient();

        Map<Integer, Integer> map =
                client.getMap("distributed-map");

        for (int i = 0; i <= 1000; i++) {
            map.put(i, i);
        }

        System.out.println("Map size = " + map.size());

        client.shutdown();
    }
}
