package ua.dimasionak.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;

import java.util.Map;

public class MapReader {

    public static void main(String[] args) {

        HazelcastInstance client =
                HazelcastClient.newHazelcastClient();

        Map<Integer, Integer> map =
                client.getMap("distributed-map");

        System.out.println("Value for key 500 = " + map.get(500));

        client.shutdown();
    }
}