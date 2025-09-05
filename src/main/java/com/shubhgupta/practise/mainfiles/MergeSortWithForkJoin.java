package com.shubhgupta.practise.mainfiles;
import java.util.concurrent.*;

class MergeSortTask extends RecursiveAction {  // RecursiveAction because no return
    private final int[] arr;
    private final int start, end;

    public MergeSortTask(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    protected void compute() {
        if (end - start <= 1) return; // Base case: 1 element → already sorted

        int mid = (start + end) / 2;

        // Create subtasks
        MergeSortTask left = new MergeSortTask(arr, start, mid);
        MergeSortTask right = new MergeSortTask(arr, mid, end);

        invokeAll(left, right); // Run both subtasks in parallel

        // Merge step
        merge(start, mid, end);
    }

    private void merge(int start, int mid, int end) {
        int[] temp = new int[end - start];
        int i = start, j = mid, k = 0;

        while (i < mid && j < end) {
            if (arr[i] <= arr[j]) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }
        while (i < mid) temp[k++] = arr[i++];
        while (j < end) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, start, temp.length);
    }
}

public class MergeSortWithForkJoin {
    public static void main(String[] args) {
        int[] arr = {9, 3, 7, 1, 5, 4, 8, 2, 6};

        ForkJoinPool pool = new ForkJoinPool();
        pool.invoke(new MergeSortTask(arr, 0, arr.length));

        System.out.println("Sorted Array:");
        for (int n : arr) System.out.print(n + " ");
    }
}

//    We recursively divide the array into halves.
//
//    invokeAll(left, right) runs both halves in parallel.
//
//    Once both are sorted, we merge them.
//
//    This utilizes multiple cores efficiently.
