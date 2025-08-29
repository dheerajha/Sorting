package sorting;

public class MergeSort {
    public static void sort(int[] nums){
        if(nums == null || nums.length < 2) return;
        sort(nums, 0, nums.length - 1);
    }

    public static void sort(int[] nums,int left,int right){
        if(left < right){
            int mid = left + (right - left) / 2;
            sort(nums, left, mid);
            sort(nums, mid + 1, right);
            merge(nums, left, mid, right);
        }
    }

    public static void merge(int[] nums,int left, int mid, int right){
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];
        for(int i = 0 ;i < n1 ;i++) L[i] = nums[left + i];
        for(int j = 0 ;j < n2 ;j++) R[j] = nums[mid + 1 + j];

        int i = 0; // Initial index of first sub-array
        int j = 0; // Initial index of second sub-array

        int k = left; // Initial index of merged sub-array
        while(i < n1 && j < n2){
            if(L[i] <= R[j]){
                nums[k++] = L[i++];
            }else{
                nums[k++] = R[j++];
            }
        }

        while(i < n1){
            nums[k++] = L[i++];
        }

        while(j < n2){
            nums[k++] = R[j++];
        }

    }
}