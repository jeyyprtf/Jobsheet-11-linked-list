package TUGAS;

public class queue {
    node head, tail;

    boolean isEmpty(){
        return head == null;
    }

    void enqueue(data data) {
        node nodeInput = new node(data);
        
        if (!isEmpty()) {
            head.next = nodeInput;
            tail = nodeInput;
        } 
        else {
            tail = nodeInput;
            head = nodeInput;
        }
    }

    data dequeue() {
        if (isEmpty()) {
            System.out.println("data kosong");
            return null;
        }

        data removed = head.data;
        head = head.next;

        if (isEmpty()) tail = null;

        return removed;
    }

    data peek() {
        if (isEmpty()) {
            System.out.println("data kosong");
            return null;
        }
        return head.data;
    }

    void isKosong() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        }
        else {
            System.out.println("Antrian tidak kosong");
        }
    }

    void isPenuh() {
        // Karena menggunakan Linked List, antrian secara teori tidak pernah penuh
        System.out.println("Antrian menggunakan Linked List tidak bisa penuh (dinamis).");
    }

    void clear() {
        head = tail = null;
        System.out.println("Antrian berhasil dikosongkan.");
    }

    void size() {
        int count = 0;
        node tmp = head;

        if (!isEmpty()) {
            
            
            while (tmp != null) {
                count++;
                tmp = tmp.next;
            }
            System.out.println("Jumlah antrian : " + count);
        } else {
            System.out.println("Antrian kosong");
        }
    }
    
    
}
