package sorting;

public class QuickSort {
    public static void sort(int[] nums){
        if(nums == null || nums.length < 2) return;
        sort(nums, 0, nums.length - 1);
    }

    public static void sort(int[] nums,int low,int high){
        if(low < high){
            int pi = partition(nums, low, high);
            sort(nums, low, pi - 1);
            sort(nums, pi + 1, high);
        }
    }

    public static int partition(int[] nums,int low,int high){
        int pivot = nums[high];
        int i = low - 1; // Index of smaller element
        for(int j = low ; j < high ; j++){
            if(nums[j] < pivot){
                i++;
                // Swap nums[i] and nums[j]
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        // Swap nums[i + 1] and nums[high] (or pivot)
        int temp = nums[i + 1];
        nums[i + 1] = nums[high];
        nums[high] = temp;
        return i + 1;
    }
} 