public class App {
    public static void main(String[] args) throws Exception {
        java.util.List<Book> listBook = new java.util.ArrayList<>();
        java.util.Scanner sc = new java.util.Scanner(System.in);

        String msg = """
                Chuong trinh quan ly sach
                1. Them 1 cuon sach
                2. Xoa 1 cuon sach
                3. Thay doi sach
                4. Xuat thong tin
                5. Tim sach Lap trinh
                6. Lay sach toi da theo gia
                7. Tim kiem theo tac gia
                0. Thoat
                Chon chuc nang: 
                """;

        int choice;
        do {
            System.out.print(msg);
            String raw = sc.nextLine().trim();
            choice = raw.isEmpty() ? -1 : Integer.parseInt(raw);

            switch (choice) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input(sc);
                    boolean exists = listBook.stream().anyMatch(b -> b.getId() == newBook.getId());
                    if (exists) {
                        System.out.println("Ma sach da ton tai.");
                    } else {
                        listBook.add(newBook);
                        System.out.println("Da them sach.");
                    }
                }
                case 2 -> {
                    System.out.print("Nhap ma sach can xoa: ");
                    int bookId = Integer.parseInt(sc.nextLine().trim());
                    boolean removed = listBook.removeIf(b -> b.getId() == bookId);
                    System.out.println(removed ? "Da xoa sach." : "Khong tim thay sach de xoa.");
                }
                case 3 -> {
                    System.out.print("Nhap ma sach can thay doi: ");
                    int bookId = Integer.parseInt(sc.nextLine().trim());
                    java.util.Optional<Book> found = listBook.stream().filter(b -> b.getId() == bookId).findFirst();
                    if (found.isEmpty()) {
                        System.out.println("Khong tim thay sach de thay doi.");
                    } else {
                        Book b = found.get();
                        updateBook(b, sc);
                        System.out.println("Da cap nhat sach.");
                    }
                }
                case 4 -> {
                    if (listBook.isEmpty()) {
                        System.out.println("Danh sach rong.");
                    } else {
                        System.out.println("\nXuat thong tin danh sach:");
                        listBook.forEach(Book::output);
                    }
                }
                case 5 -> {
                    String key = "lap trinh";
                    java.util.List<Book> result = listBook.stream()
                            .filter(b -> b.getTitle() != null && b.getTitle().toLowerCase().contains(key))
                            .toList();

                    if (result.isEmpty()) {
                        System.out.println("Khong tim thay sach.");
                    } else {
                        System.out.println("Ket qua tim kiem:");
                        result.forEach(Book::output);
                    }
                }
                case 6 -> {
                    System.out.print("Nhap K: ");
                    int k = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Nhap gia P: ");
                    double p = Double.parseDouble(sc.nextLine().trim());

                    java.util.List<Book> result = listBook.stream()
                            .filter(b -> b.getPrice() <= p)
                            .sorted(java.util.Comparator.comparingDouble(Book::getPrice))
                            .limit(Math.max(0, k))
                            .toList();

                    if (result.isEmpty()) {
                        System.out.println("Khong co sach thoa dieu kien.");
                    } else {
                        System.out.println("Danh sach lay duoc:");
                        result.forEach(Book::output);
                    }
                }
                case 7 -> {
                    System.out.print("Nhap so luong tac gia: ");
                    int n = Integer.parseInt(sc.nextLine().trim());
                    java.util.Set<String> authors = new java.util.HashSet<>();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhap tac gia thu " + (i + 1) + ": ");
                        String a = sc.nextLine().trim();
                        if (!a.isEmpty()) {
                            authors.add(a.toLowerCase());
                        }
                    }

                    java.util.List<Book> result = listBook.stream()
                            .filter(b -> b.getAuthor() != null && authors.contains(b.getAuthor().toLowerCase()))
                            .toList();

                    if (result.isEmpty()) {
                        System.out.println("Khong co sach cua cac tac gia da nhap.");
                    } else {
                        System.out.println("Cac sach tim duoc:");
                        result.forEach(Book::output);
                    }
                }
                case 0 -> System.out.println("Thoat chuong trinh.");
                default -> System.out.println("Chuc nang khong hop le.");
            }
        } while (choice != 0);

        sc.close();
    }

    private static void updateBook(Book b, java.util.Scanner sc) {
        System.out.print("Nhap ten sach moi (bo trong de giu nguyen): ");
        String title = sc.nextLine();
        if (!title.isBlank()) {
            b.setTitle(title);
        }

        System.out.print("Nhap tac gia moi (bo trong de giu nguyen): ");
        String author = sc.nextLine();
        if (!author.isBlank()) {
            b.setAuthor(author);
        }

        System.out.print("Nhap don gia moi (bo trong de giu nguyen): ");
        String priceRaw = sc.nextLine().trim();
        if (!priceRaw.isEmpty()) {
            b.setPrice(Double.parseDouble(priceRaw));
        }
    }
}
