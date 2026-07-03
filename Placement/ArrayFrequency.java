public class ArrayFrequency {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 2, 1, 4, 5, 1, 2, 3, 6 };
        int n = arr.length;
        boolean[] visited = new boolean[n];
        int[] freq = new int[n];
        System.out.println("Element Frequency:");

        // for (int i = 0; i < n; i++) {
        // if (visited[i]) {
        // continue;
        // }
        // int count = 1;
        // for (int j = i + 1; j < n; j++) {
        // if (arr[i] == arr[j]) {
        // count++;
        // visited[j] = true;
        // }
        // }
        // System.out.println(arr[i] + " -> " + count);
        // }

        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }
        for (int i = 0; i < n; i++) {
            if (!visited[arr[i]]) {
                visited[arr[i]] = true;
                System.out.println(arr[i] + " -> " + freq[arr[i]]);
            }
        }
    }
}