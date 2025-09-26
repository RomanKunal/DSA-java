package RevisionWork.Arrays.Sorting;

import java.util.Arrays;
import java.util.*;

public class PracticeDay2 {
    public static void main(String[] args) {
        int[] arr={5,6,1,3};
//        bubblesort(arr);
//        insertionsort(arr);
//        selectionsort(arr);
        mergeSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));


    }
    //BubbleSort
    static void bubblesort(int[] arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    //insertion sort
    static void insertionsort(int[] arr){
        int n=arr.length;
        for(int i=1;i<n;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
    }
    // selection sort
    static void selectionsort(int[] arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
    }
    // MergeSort
    static void mergeSort(int[] arr,int start,int end){
        if(start<end){
            int mid=start+(end-start)/2;
            mergeSort(arr,start,mid);
            mergeSort(arr,mid+1,end);
            merge(arr,start,mid,end);
        }
    }
    static void merge(int[] arr,int start,int mid,int end){
        int n1=mid-start+1;
        int n2=end-mid;
        int [] left=new int[n1];
        int[] right=new int[n2];
        for(int i=0;i<n1;i++){
            left[i]=arr[start+i];
        }
        for(int j=0;j<n2;j++){
            right[j]=arr[mid+1+j];
        }
        int i=0, j=0, k=start;
        while(i<n1 && j<n2){
            if(left[i]<=right[j]){
                arr[k++]=left[i++];
            }else{
                arr[k++]=right[j++];
            }
        }
        while(i<n1){
            arr[k++]=left[i++];
        }
        while(j<n2){
            arr[k++]=right[j++];
        }
    }
    // quick sort
    static int partition(int[] arr,int low,int high){
        int pivot=arr[high];
        int i=low-1;
        for (int j = low; j <high ; j++) {
            if(arr[j]<=pivot){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }

        }
        int temp=arr[i+1];
        arr[i+1]=arr[high];
        arr[high]=temp;
        return i+1;
    }
    static void quickSort(int[] arr,int low,int high){
        if(low<high){
            int pi=partition(arr,low,high);
            quickSort(arr,low,pi-1);
            quickSort(arr,pi+1,high);
        }
    }
    // bucket sort
    static void bucketSort(float[] arr){
        int n=arr.length;
        @SuppressWarnings("unchecked")
        ArrayList<Float>[] buckets=new ArrayList[n];
        for(int i=0;i<n;i++){
            buckets[i]=new ArrayList<Float>();
        }
        for(int i=0;i<n;i++){
            int bucketIndex=(int)(n*arr[i]);
            buckets[bucketIndex].add(arr[i]);
        }
        for(int i=0;i<n;i++){
            Collections.sort(buckets[i]);
        }
        int index=0;
        for(int i=0;i<n;i++){
            for(float num:buckets[i]){
                arr[index++]=num;
            }
        }
    }

}
