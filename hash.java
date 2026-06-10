package java_basics;

import java.util.*;

public class hash {

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Rishi");
        map.put(2, "Kesavan");
        map.put(3, "Fullstack Developer");

        System.out.println("After put(): " + map);
        map.putIfAbsent(1, "Rishi");
        map.putIfAbsent(4, "C# ");

        System.out.println("After putIfAbsent(): " + map);
        System.out.println("Value of key 2: " + map.get(2));
        System.out.println("Key 10: " + map.getOrDefault(10, "Not Found"));
        System.out.println("Contains key 3? " + map.containsKey(3));
        System.out.println("Contains value Java Developer? " + map.containsValue("Java"));
        System.out.println("Size: " + map.size());
        System.out.println("Is Empty? " + map.isEmpty());
        map.replace(2, "PHP Developer");
        map.replace(3, "C++", "C");

        System.out.println("After replace(): " + map);
        map.compute(1, (k, v) -> v + " Kesavan");

        System.out.println("After compute(): " + map);
        map.computeIfAbsent(5, k -> "Go");
        map.computeIfPresent(4, (k, v) -> v + " jr.Developer");

        System.out.println("After computeIfAbsent & computeIfPresent(): " + map);
        map.merge(2, " Backend", (oldVal, newVal) -> oldVal + newVal);

        System.out.println("After merge(): " + map);

        map.remove(5);
        map.remove(3, "C");

        System.out.println("After remove(): " + map);
        System.out.println("\nKeys:");
        for (Integer key : map.keySet()) {
            System.out.println(key);
        }

        System.out.println("\nValues:");
        for (String value : map.values()) {
            System.out.println(value);
        }

        System.out.println("\nKey-Value Pairs:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        System.out.println("\nUsing forEach:");
        map.forEach((k, v) -> System.out.println(k + " -> " + v));
        HashMap<Integer, String> clonedMap =
                (HashMap<Integer, String>) map.clone();

        System.out.println("\nCloned Map: " + clonedMap);

        System.out.println("map equals clonedMap? " + map.equals(clonedMap));

        System.out.println("HashCode: " + map.hashCode());

        map.clear();

        System.out.println("After clear(): " + map);

        System.out.println("Is Empty After clear? " + map.isEmpty());
    }
}