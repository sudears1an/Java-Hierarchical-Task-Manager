/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gorevplanlayicisi;

/**
 *
 * @author sudea
 */
public class MinHeap {
    private Gorev[] heap;
    private int boyut;
    private int kapasite;

    public MinHeap(int kapasite) {
        this.kapasite = kapasite;
        this.boyut = 0;
        heap = new Gorev[kapasite];
    }

    public void ekle(Gorev g) {
        if (boyut == kapasite) {
            System.out.println("Heap kapasitesi dolu!");
            return;
        }
        heap[boyut] = g;
        int current = boyut;
        boyut++;

        while (current != 0 && heap[current].oncelik < heap[(current - 1) / 2].oncelik) {
            Gorev temp = heap[current];
            heap[current] = heap[(current - 1) / 2];
            heap[(current - 1) / 2] = temp;
            current = (current - 1) / 2;
        }
    }

    public Gorev cikar() {
        if (boyut <= 0) return null;
        if (boyut == 1) {
            boyut--;
            return heap[0];
        }
        Gorev root = heap[0];
        heap[0] = heap[boyut - 1];
        boyut--;
        heapify(0);
        return root;
    }

    private void heapify(int i) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int smallest = i;

        if (left < boyut && heap[left].oncelik < heap[smallest].oncelik) smallest = left;
        if (right < boyut && heap[right].oncelik < heap[smallest].oncelik) smallest = right;

        if (smallest != i) {
            Gorev temp = heap[i];
            heap[i] = heap[smallest];
            heap[smallest] = temp;
            heapify(smallest);
        }
    }
}