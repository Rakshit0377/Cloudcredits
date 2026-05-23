public class Book {

    private int id;
    private String name;
    private String author;
    private boolean issued;
    private String issuedTo;
    private int issueDay;

    public Book(int id, String name, String author) {

        this.id = id;
        this.name = name;
        this.author = author;
        this.issued = false;
        this.issuedTo = "";
        this.issueDay = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public int getIssueDay() {
        return issueDay;
    }

    public void issueBook(String studentName, int day) {

        issued = true;
        issuedTo = studentName;
        issueDay = day;
    }

    public void returnBook() {

        issued = false;
        issuedTo = "";
        issueDay = 0;
    }

    public void displayBook() {

        System.out.println("\nBook ID : " + id);
        System.out.println("Book Name : " + name);
        System.out.println("Author : " + author);

        if (issued) {
            System.out.println("Status : Issued");
            System.out.println("Issued To : " + issuedTo);
        } else {
            System.out.println("Status : Available");
        }

        System.out.println("-----------------------------");
    }
}