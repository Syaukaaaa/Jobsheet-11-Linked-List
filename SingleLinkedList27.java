public class SingleLinkedList27 {
    Node27 head;
    Node27 tail;
    public boolean isEmpty() {
        return (head == null);
    }
    public void print() {
        if (isEmpty()) {
            System.out.println("Linked List Kosong");
        } else {
            Node27 temp = head;
            while (temp != null) {
                temp.data.tampilInformasi();
                temp = temp.next;
            }
        }
    }
    public void addFirst(Mahasiswa27 input) {
        Node27 ndInput = new Node27(input, null);
        if (isEmpty()) {
            head = ndInput;
            tail = ndInput;
        } else {
            ndInput.next = head;
            head = ndInput;
        }
    }
    public void addLast(Mahasiswa27 input) {
        Node27 ndInput = new Node27(input, null);
        if (isEmpty()) {
            head = ndInput;
            tail = ndInput;
        } else {
            tail.next = ndInput;
            tail = ndInput;
        }
    }
    public void insertAfter(String key, Mahasiswa27 input) {
        Node27 temp = head;
        while (temp != null) {
            if (temp.data.nim.equals(key)) {
                Node27 ndInput = new Node27(input, temp.next);
                temp.next = ndInput;
                if (ndInput.next == null) {
                    tail = ndInput;
                }
                break;
            }
            temp = temp.next;
        }
    }
    public void insertAt(int index, Mahasiswa27 input) {
        if (index == 0) {
            addFirst(input);
            return;
        }
        Node27 temp = head;
        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }
        Node27 ndInput = new Node27(input, temp.next);
        temp.next = ndInput;
        if (ndInput.next == null) {
            tail = ndInput;
        }
    }
    public Mahasiswa27 getData(int index){
    Node27 temp = head;
    for(int i=0;i<index;i++){
        temp = temp.next;
    }
    return temp.data;
}
public int indexOf(String key){
    Node27 temp = head;
    int index = 0;
    while(temp != null){
        if(temp.data.nim.equals(key)){
            return index;
        }
        temp = temp.next;
        index++;
    }
    return -1;
}
public void removeFirst(){
    if(isEmpty()){
        System.out.println("Linked list masih kosong");
    }else if(head == tail){
        head = tail = null;
    }else{
        head = head.next;
    }
}
public void removeLast(){
    if(isEmpty()){
        System.out.println("Linked list masih kosong");
    }else if(head == tail){
        head = tail = null;
    }else{
        Node27 temp = head;
        while(temp.next != tail){
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
    }
}
public void remove(String key){
    Node27 temp = head;
    Node27 prev = null;

    while(temp != null){
        if(temp.data.nim.equals(key)){
            if(prev == null){
                head = temp.next;
            }else{
                prev.next = temp.next;
            }
            break;
        }
        prev = temp;
        temp = temp.next;
    }
}
public void removeAt(int index){
    if(index==0){
        removeFirst();
        return;
    }

    Node27 temp = head;
    for(int i=0;i<index-1;i++){
        temp = temp.next;
    }

    temp.next = temp.next.next;
}
}