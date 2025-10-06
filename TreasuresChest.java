public class TreasuresChest {

    static int lastOccurrence(int[] arr, int key, int left, int right) {
        if (left > right) return -1;
        int mid = (left + right) / 2;

        if (arr[mid] == key) {
            if (mid == arr.length - 1 || arr[mid + 1] != key) return mid;
            else return lastOccurrence(arr, key, mid + 1, right);
        } 
        if (arr[mid] > key) return lastOccurrence(arr, key, left, mid - 1);
        else return lastOccurrence(arr, key, mid + 1, right);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3};
        int key = 2;
        System.out.println(lastOccurrence(arr, key, 0, arr.length - 1));
    }
}
