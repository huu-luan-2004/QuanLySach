import java.util.Scanner;

public class Book {
    private int id;
    private String title;
    private String author;
    private double price;

    public Book() {
    }

    public Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void input(Scanner sc) {
        while (true) {
            System.out.print("Nhap ma sach: ");
            String idRaw = sc.nextLine().trim();
            try {
                this.id = Integer.parseInt(idRaw);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen cho ma sach!");
            }
        }

        System.out.print("Nhap ten sach: ");
        this.title = sc.nextLine();

        System.out.print("Nhap tac gia: ");
        this.author = sc.nextLine();

        while (true) {
            System.out.print("Nhap don gia: ");
            String priceRaw = sc.nextLine().trim();
            try {
                this.price = Double.parseDouble(priceRaw);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so thuc cho don gia!");
            }
        }
    }

    public void output() {
        String msg = """
                BOOK: id=%d, title=%s, author=%s, price=%.2f
                """.formatted(id, title, author, price);
        System.out.print(msg);
    }
}
