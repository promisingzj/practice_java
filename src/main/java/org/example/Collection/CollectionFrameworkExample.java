package org.example.Collection;

import java.util.*;

public class CollectionFrameworkExample {
    public static void main(String[] args) {
        // ================ List 示例 ================
        System.out.println("=== List 示例 ===");
        List<String> arrayList = new ArrayList<>();
        arrayList.add("apple");
        arrayList.add("banana");
        arrayList.add("cherry");
        arrayList.add(1, "date"); // 在索引1处插入
        System.out.println("ArrayList: " + arrayList);
        System.out.println("索引2的元素: " + arrayList.get(2));
        
        List<String> linkedList = new LinkedList<>();
        linkedList.add("one");
        linkedList.add("two");
        ((LinkedList<String>) linkedList).addFirst("zero"); // LinkedList特有方法
        System.out.println("LinkedList: " + linkedList);
        
        // ================ Set 示例 ================
        System.out.println("\n=== Set 示例 ===");
        Set<String> hashSet = new HashSet<>();
        hashSet.add("dog");
        hashSet.add("cat");
        hashSet.add("dog"); // 重复元素会被忽略
        System.out.println("HashSet (无序): " + hashSet);
        
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("zebra");
        linkedHashSet.add("elephant");
        linkedHashSet.add("giraffe");
        System.out.println("LinkedHashSet (插入顺序): " + linkedHashSet);
        
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(3);
        treeSet.add(1);
        treeSet.add(2);
        System.out.println("TreeSet (自然排序): " + treeSet);
        
        // ================ Queue 示例 ================
        System.out.println("\n=== Queue 示例 ===");
        Queue<String> queue = new LinkedList<>();
        queue.offer("first");
        queue.offer("second");
        queue.offer("third");
        System.out.println("Queue (FIFO): " + queue);
        System.out.println("取出头部元素: " + queue.poll());
        System.out.println("查看头部元素: " + queue.peek());
        
        // 优先队列（按自然顺序排序）
        Queue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(320);
        priorityQueue.offer(10);
        priorityQueue.offer(20);
        priorityQueue.offer(220);
        System.out.println("PriorityQueue (自然排序): " + priorityQueue);
        System.out.println("按优先级出队: " + priorityQueue.poll() + ", " + 
                           priorityQueue.poll() + ", " + priorityQueue.poll());
        
        // ================ Deque 示例 ================
        System.out.println("\n=== Deque 示例 ===");
        Deque<String> deque = new ArrayDeque<>();
        deque.offerFirst("front");
        deque.offerLast("back");
        deque.push("new front"); // 等价于offerFirst
        System.out.println("Deque: " + deque);
        System.out.println("弹出头部: " + deque.pop()); // 等价于pollFirst
        System.out.println("弹出尾部: " + deque.pollLast());
        
        // ================ 线程安全集合 ================
        System.out.println("\n=== 线程安全集合 示例 ===");
        List<String> vector = new Vector<>();
        vector.add("A");
        vector.add("B");
        System.out.println("Vector: " + vector);
        
        // 使用Collections工具类创建线程安全集合
        List<String> synchronizedList = Collections.synchronizedList(new ArrayList<>());
        synchronizedList.add("X");
        synchronizedList.add("Y");
        System.out.println("SynchronizedList: " + synchronizedList);
    }
}