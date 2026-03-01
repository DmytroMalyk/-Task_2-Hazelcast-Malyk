package ua.dimasionak.hazelcast;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.collection.IQueue;

public class QueueProducer {
    public static void main(String[] args) throws InterruptedException {
        HazelcastInstance client = HazelcastClient.newHazelcastClient();
        IQueue<Integer> queue = client.getQueue("bounded-queue");

        for (int i = 1; i <= 100; i++) {
            queue.put(i);
            System.out.println("Produced: " + i);
        }

        System.out.println("Done producing");
        client.shutdown();
    }
}