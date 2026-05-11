public class SingleLinkedList {
    Node11 head, tail;
    int size;

    boolean isEmpty(){
        return head == null;
    }

    void print() {
        if (isEmpty()) {
            System.out.println("Linked list kosong");
        } else {
            Node11 tmp = head;
            System.out.println("Isi Linked List:");

            while (tmp != null) {
                tmp.data.tampilInformasi();
                tmp = tmp.next;
            }
            System.out.println("");
        }
    }

    void addFirst(Mahasiswa11 input) {
        Node11 nodeInput = new Node11(input, null);
        if (isEmpty()) {
            head = nodeInput;
            tail = nodeInput;
        } else {
            nodeInput.next = head;
            head = nodeInput;
        }
    }

    void addLast(Mahasiswa11 input) {
        Node11 nodeInput = new Node11(input, null);
        
        if (isEmpty()) {
            head = nodeInput;
            tail = nodeInput;
        } else {
            tail.next = nodeInput;
            tail = nodeInput;
        }
    }

    void insertAfter(String key,Mahasiswa11 input) {
        Node11 nodeInput = new Node11(input, null);
        Node11 temp = head;

        do {
            if (temp.data.nama.equalsIgnoreCase(key)) {
                nodeInput.next = temp.next;
                temp.next = nodeInput;

                if (nodeInput.next == null) {
                    tail = nodeInput;
                }
                break;
            }
            temp = temp.next;
        } while (temp != null);
    }

    void insertAt(int index, Mahasiswa11 input) {
        if (index < 0) {
            System.out.println("index tidak boleh negatif");
        } else if (index == 0) {
            addFirst(input);
        } else {
            Node11 temp = head;

            for (int i = 0; i < index -1; i++) {
                temp = temp.next;
            }

            temp.next = new Node11(input, temp.next);
            if (temp.next.next == null) {
                tail = temp.next;
            }
        }
    }   

    void getdata(int index) {
        Node11 tmp = head;
        for (int i = 0; i < index; i++ ) {
            tmp = tmp.next;
        }

        tmp.data.tampilInformasi();
    }

    int indexOf(String key) {
        Node11 tmp = head;
        int index = 0;

        while (tmp != null && !tmp.data.nama.equalsIgnoreCase(key)) {
            tmp = tmp.next;
            index++;
        }

        if (tmp == null) {
            return -1;
        } else {
            return index;
        }
    }

    void removeFirst() {
        if (isEmpty()) {
            System.out.println("Linked list kosong, tidak dapat menghapus");
        } else if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
        }
    }

    void removeLast() {
        if (isEmpty()) {
            System.out.println("Linked list kosong, tidak dapat menghapus");
        } else if (head == tail) {
            head = tail = null;
        } else {
            Node11 temp = head;

            while (temp.next != tail) {
                temp = temp.next;
            }
            
            temp.next = null;
            tail = temp;
        }
    }

    void remove(String key) {
        if (isEmpty()) {
            System.out.println("Linked list kosong, tidak dapat menghapus");
        } else {
            Node11 temp = head;
            while (temp != null) {
                if ((temp.data.nama.equalsIgnoreCase(key)) && (temp == head)) {
                    this.removeFirst();
                    break;
                } else if (temp.data.nama.equalsIgnoreCase(key)) {
                    temp.next = temp.next.next;

                    if (temp.next == null) {
                        tail = temp;
                    }
                    break;
                }
                temp = temp.next;
            }
        }
    }

    void removeAt(int index) {
        if (index == 0) {
            removeFirst();
        } else {
            Node11 temp = head;

            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }

            temp.next = temp.next.next;
            if (temp.next == null) {
                tail = temp;
            }
        }
    }
}