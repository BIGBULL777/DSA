package org.dsa;

import lombok.AllArgsConstructor;

import java.util.Comparator;
import java.util.PriorityQueue;

@AllArgsConstructor
public class MedianFinder {
    //define 2 heaps one min / one max heap
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());


    public void addNum(int num) {
        //offer first element to maxheap. and if new number is < maxheap.peek then add it to max heap.
        //we do it as we are maintaining the minimum side of array in max heap and maximum side of array in min heap as we need
        //median i.e max(first part of array) and min of secord part of array

        if (maxHeap.isEmpty() || num < maxHeap.peek()) {
            maxHeap.add(num);
        }
        else {
            minHeap.add(num);
        }
        //balance the heaps
        if (minHeap.size() > maxHeap.size()) {
            maxHeap.add(minHeap.poll());
        } else if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.add(maxHeap.poll());
        }

    }

    public double findMedian() {
        if (minHeap.size() == maxHeap.size()) {
            return (minHeap.peek() + maxHeap.peek()) / 2.0;
        }
        return maxHeap.peek();

    }
}
