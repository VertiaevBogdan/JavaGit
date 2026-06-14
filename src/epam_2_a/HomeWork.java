package epam_2_a;

import java.util.Arrays;
import java.util.Random;

interface HomeInterface{
    int findShortestNum(int[] arr);
    int findLongestNum(int[] arr);
    int[] bubbleSort(int[] arr);
}

public class HomeWork implements HomeInterface {

    @Override
    public int[] bubbleSort(int[] arr){

        int firstPointer, secondPointer;

        for (firstPointer = arr.length - 1; firstPointer > 0; firstPointer--) {
            for (secondPointer = 0; secondPointer < firstPointer; secondPointer++){
                if (arr[secondPointer] > arr[secondPointer + 1]){
                    int temp = arr[secondPointer];
                    arr[secondPointer] = arr[secondPointer + 1];
                    arr[secondPointer + 1] = temp;
                }
            }
        }
        return arr;
    }

    @Override
    public int findShortestNum(int[] arr){
        bubbleSort(arr);
        return arr[0];
    }

    @Override
    public int findLongestNum(int[] arr){
        bubbleSort(arr);
        return arr[arr.length - 1];
    }

    static void main() {
        Random random = new Random();

        int[] test_arr = random.ints(10, 0, 9999).toArray();
        String arrayString = Arrays.toString(test_arr);
        HomeWork homeWork = new HomeWork();
        System.out.printf("Entered array: %s\n", arrayString);
        System.out.printf("Sorted array: %s\n",Arrays.toString(homeWork.bubbleSort(test_arr)));

        System.out.printf("The shortest number is %d\n", homeWork.findShortestNum(test_arr));
        System.out.printf("The longest number is %d\n", homeWork.findLongestNum(test_arr));
    }
}
