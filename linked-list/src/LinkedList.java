import lombok.Getter;

import java.util.Objects;

@Getter
public class LinkedList {

    private Node head;
    private Node tail;
    private int length;

    public LinkedList(int value) {
        Node newNode = new Node(value);
        this.head = newNode;
        this.tail = newNode;
        this.length = 1;
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if (this.length == 0) {
            this.head = newNode;
            this.tail = newNode;
            this.length = 1;
        } else {
            this.tail.setNext(newNode);
            this.tail = newNode;
            this.length++;
        }
    }

    public Node removeLast() {
        if (this.length == 0) {
            return null;
        }

        Node temp = this.head;
        Node prev = this.head;
        for (int i = 0; i < this.length; i++) {
            if (Objects.nonNull(temp.getNext())) {
                prev = temp;
                temp = temp.getNext();
            } else {
                this.tail = prev;
                this.tail.setNext(null);
                this.length--;

                if (this.length == 0) {
                    this.head = null;
                    this.tail = null;
                }
            }
        }

        return temp;
    }

    public void prePend(int value) {
        Node newNode = new Node(value);

        if (this.length == 0) {
            this.head = newNode;
            this.tail = newNode;
            this.length = 1;
            return;
        }

        newNode.setNext(this.head);
        this.head = newNode;
        this.length++;
    }

    public void printList() {
        Node temp = this.head;
        while (temp != null) {
            System.out.print(temp.getValue() + " ");
            temp = temp.getNext();
        }
    }

    public void getTail() {
        System.out.println("Head: " + this.head.getValue());
    }

    public void getHead() {
        System.out.println("Tail: " + this.tail.getValue());
    }

    public void getLength() {
        System.out.println("Length: " + this.length);
    }

}
