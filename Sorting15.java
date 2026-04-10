public class Sorting15 {

    int[] data;
    int jumData;

    // Konstruktor
    Sorting15(int Data[], int jmlDat) {
        jumData = jmlDat;
        data = new int[jumData];
        for (int i = 0; i < jumData; i++) {
            data[i] = Data[i];
        }
    }

    // Bubble Sort
    void bubbleSort() {
        for (int i = 0; i < jumData - 1; i++) {
            for (int j = 0; j < jumData - i - 1; j++) {
                if (data[j] > data[j + 1]) {
                    int tmp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = tmp;
                }
            }
        }
    }

    // Selection Sort
    void selectionSort() {
        for (int i = 0; i < jumData - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < jumData; j++) {
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                }
            }
            int tmp = data[minIndex];
            data[minIndex] = data[i];
            data[i] = tmp;
        }
    }

    // Tampil
    void tampil() {
        for (int i = 0; i < jumData; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
    // insertion sort
    void insertionSort() {
        for (int i = 1; i<=data.length-1; i++){
            int temp=data[i];
            int j=i-1;
            while(j>=0 && data[j]>temp){
                data[j+1]=data[j];
                j--;
            }
            data[j+1]=temp;
        }
    }
}