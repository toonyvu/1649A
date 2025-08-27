
import java.util.Comparator;
import java.util.function.Predicate;

/**
 *
 * @author ym101
 */
public class COURSEWORK {

    // Print all books in a BookList
    public void printBooks(BookList list) {
        Book current = list.head.next; // skip dummy head
        if (current == null) {
            System.out.println("BookList is empty.");
            return;
        }
        while (current.next != null) {
            System.out.printf("Book: %-30s Author: %-20s Price: %.2f Qty: %d%n",
                    current.title, current.author, current.price, current.num);
            current = current.next;
        }
    }

    // Print all orders in an OrderList (including nested BookList)
    public void printOrders(OrderList list) {
        Order current = list.head.next; // skip dummy head
        if (current == null) {
            System.out.println("OrderList is empty.");
            return;
        }
        while (current.next != null) {
            System.out.printf("Customer: %-20s Address: %-30s%n",
                    current.name, current.address);
            System.out.println("Books:");
            printBooks(current.details);  // print this customer’s books
            current = current.next;
            System.out.println();
        }
    }

    public class Book {
        String title;
        String author;
        float price;
        int num;
        Book next;
        Book prev;

        public Book(String title, String author, float price, int num) {
            this.title = title;
            this.author = author;
            this.price = price;
            this.num = num;
            this.next = null;
            this.prev = null;
        }

        public Book() {
            this.title = "";
            this.author = "";
            this.price = 0;
            this.num = 0;
            this.next = null;
            this.prev = null;
        }
    }

    public class BookList {
        Book head;
        Book tail;

        public BookList() {
            this.head = new Book();
            this.tail = new Book();

            head.next = tail;
            tail.prev = head;
        }

        public void InsertHead(String title, String author, float price, int num) {
            Book newBook = new Book(title, author, price, num);
            Book nextNext = head.next;

            head.next = newBook;
            newBook.next = nextNext;
            newBook.prev = head;

            nextNext.prev = newBook;
        }

        public void InsertTail(String title, String author, float price, int num) {
            Book newBook = new Book(title, author, price, num);
            Book prevPrev = tail.prev;

            tail.prev = newBook;
            newBook.next = tail;
            newBook.prev = prevPrev;
            prevPrev.next = newBook;
        }

        public Book Dequeue() {
            Book returned = head.next;
            Book nextNext = returned.next;

            nextNext.prev = head;
            head.next = nextNext;

            return returned;
        }

        public Book MergeSort(Book node, Comparator<Book> cmp) {
            if (node == null || node.next == null) {
                return node;
            }

            Book middle = Split(node);
            Book left = MergeSort(node, cmp);
            Book right = MergeSort(middle, cmp);

            return Merge(left, right, cmp);
        }


        private Book Split(Book start) {
            Book fast = start;
            Book slow = start;

            while (fast != null && fast.next != null) {
                fast = fast.next.next;
                if (fast != null) {
                    slow = slow.next;
                }
            }

            Book middle = slow.next;
            slow.next = null;
            if (middle != null) {
                middle.prev = null;
            }

            return middle;
        }

        private Book Merge(Book left, Book right, Comparator<Book> cmp) {
            Book dummy = new Book();
            Book current = dummy;

            while (left != null && right != null) {
                if (cmp.compare(left, right) <= 0) {
                    current.next = left;
                    left.prev = current;
                    left = left.next;
                } else {
                    current.next = right;
                    right.prev = current;
                    right = right.next;
                }

                current = current.next;
            }

            while (left != null) {
                current.next = left;
                left.prev = current;
                left = left.next;
                current = current.next;
            }

            while (right != null) {
                current.next = right;
                right.prev = current;
                right = right.next;
                current = current.next;
            }


            return dummy.next;
        }

        public void Sort(Comparator<Book> cmp) {
            if (head.next == tail || head.next.next == tail) return;

            tail.prev.next = null;

            Book sorted = MergeSort(head.next, cmp);

            head.next = sorted;
            if (sorted != null) {
                sorted.prev = head;
            }

            Book walker = head;
            while (walker.next != null) {
                walker = walker.next;
            }

            walker.next = tail;
            tail.prev = walker;
        }

        public void Search(Book head, Predicate<Book> condition) {
            Book current = head;
            while (current != null) {
                if (condition.test(current)) {
                    System.out.println("Found!");
                    return;
                }
                current = current.next;
            }

            if (current == null) {
                System.out.println("Not found.");
            }
        }
    }
    public class Order {
        String name;
        String address;
        BookList details;
        Order next;
        Order prev;


        public Order(String name, String address, BookList details) {
            this.name = name;
            this.address = address;
            this.details = details;
            this.next = null;
            this.prev = null;
        }

        public Order() {
            this.name = "";
            this.address = "";
            this.details = new BookList();
            this.next = null;
            this.prev = null;
        }
    }
    public class OrderList {
        Order head;
        Order tail;

        public OrderList() {
            head = new Order();
            tail = new Order();

            head.next = tail;
            tail.prev = head;
        }

        public void InsertHead(String name, String address, BookList details) {
            Order newOrder = new Order(name, address, details);
            Order nextNext = head.next;

            head.next = newOrder;
            newOrder.next = nextNext;
            newOrder.prev = head;

            nextNext.prev = newOrder;
        }

        /* USE THIS FUNCTION TO ADD AT THE BEGINNING OF QUEUE! */
        public void InsertTail(String name, String address, BookList details) {
            Order newOrder = new Order(name, address, details);
            Order prevPrev = tail.prev;

            tail.prev = newOrder;
            newOrder.next = tail;
            newOrder.prev = prevPrev;
            prevPrev.next = newOrder;
        }

        public Order Dequeue() {
            Order returned = head.next;
            Order nextNext = returned.next;

            nextNext.prev = head;
            head.next = nextNext;

            return returned;
        }

        public Order MergeSort(Order node, Comparator<Order> cmp) {
            if (node == null || node.next == null) {
                return node;
            }

            Order middle = Split(node);
            Order left = MergeSort(node, cmp);
            Order right = MergeSort(middle, cmp);

            return Merge(left, right, cmp);
        }


        private Order Split(Order start) {
            Order fast = start;
            Order slow = start;

            while (fast != null && fast.next != null) {
                fast = fast.next.next;
                if (fast != null) {
                    slow = slow.next;
                }
            }

            Order middle = slow.next;
            slow.next = null;
            if (middle != null) {
                middle.prev = null;
            }

            return middle;
        }

        private Order Merge(Order left, Order right, Comparator<Order> cmp) {
            Order dummy = new Order();
            Order current = dummy;

            while (left != null && right != null) {
                if (cmp.compare(left, right) <= 0) {
                    current.next = left;
                    left.prev = current;
                    left = left.next;
                } else {
                    current.next = right;
                    right.prev = current;
                    right = right.next;
                }

                current = current.next;
            }

            while (left != null) {
                current.next = left;
                left.prev = current;
                left = left.next;
                current = current.next;
            }

            while (right != null) {
                current.next = right;
                right.prev = current;
                right = right.next;
                current = current.next;
            }

            return dummy.next;
        }

        public void Sort(Comparator<Order> cmp) {
            if (head.next == tail || head.next.next == tail) return;

            tail.prev.next = null;

            Order sorted = MergeSort(head.next, cmp);

            head.next = sorted;
            if (sorted != null) {
                sorted.prev = head;
            }

            Order walker = head;
            while (walker.next != null) {
                walker = walker.next;
            }

            walker.next = tail;
            tail.prev = walker;
        }

        public void Search(Order head, Predicate<Order> condition) {
            Order current = head;
            while (current != null) {
                if (condition.test(current)) {
                    System.out.println("Found!");
                    return;
                }
                current = current.next;
            }

            if (current == null) {
                System.out.println("Not found.");
            }
        }
    }

    public static void main(String[] args) {
        COURSEWORK cw = new COURSEWORK();

        /// Creating new BookList
        BookList exampleList = cw.new BookList();
        exampleList.InsertTail("The Great Gatsby", "F. Scott Fitzgerald", 15.5f, 1);
        exampleList.InsertTail("The One Dollar Horse", "Lauren St. John", 17.25f, 1);
        exampleList.InsertTail("Christmas Vows", "Lori Copeland", 12.0f, 1);

        // Printing List
        cw.printBooks(exampleList);

        //Sorting LinkedList using MergeSort (By Author)
        exampleList.Sort(Comparator.comparing(o->o.author));
        System.out.println("\nSorting By Author!");
        cw.printBooks(exampleList);

        //Searching for Specific Author
        System.out.println("\nSearching for Author: Lori Copeland");
        exampleList.Search(exampleList.head.next, book -> book.author.equalsIgnoreCase("lori copeland"));

        //TESTING ORDERS
        BookList exampleList2 = cw.new BookList();
        exampleList2.InsertTail("Dune", "Frank Herbert", 20.0f, 3);
        exampleList2.InsertTail("Neuromancer", "William Gibson", 14.75f, 2);
        exampleList2.InsertTail("Snow Crash", "Neal Stephenson", 16.5f, 1);

        BookList exampleList3 = cw.new BookList();
        exampleList3.InsertTail("Pride and Prejudice", "Jane Austen", 11.0f, 2);
        exampleList3.InsertTail("Moby Dick", "Herman Melville", 13.5f, 1);
        exampleList3.InsertTail("Jane Eyre", "Charlotte Bronte", 15.25f, 2);

        OrderList ordersList = cw.new OrderList();
        ordersList.InsertTail("Liam Plecak", "109 Bakersfield, San Francisco, CF", exampleList);
        ordersList.InsertTail("Bryce Hansen", "55 Fields Street, Saratoga, CT", exampleList2);
        ordersList.InsertTail("Adam Katz", "109 Vancouver Street, Vancouver, BC", exampleList3);

        /// Printing Orders
        System.out.println("\nPrinting Orders");
        cw.printOrders(ordersList);

        //Sorting Orders by Name
        System.out.println("\nSorting orders by name");
        ordersList.Sort(Comparator.comparing(o -> o.name));
        cw.printOrders(ordersList);

        //Searching for Order with name
        System.out.println("\nSearching order with name Liam Plecak");
        ordersList.Search(ordersList.head.next, order -> order.name.equalsIgnoreCase("liam plecak"));
    }

}



