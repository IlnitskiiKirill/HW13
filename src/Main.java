// Класс Author
class Author {
    private String firstName;
    private String lastName;

    public Author(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}

// Класс Book
class Book {
    private String title;
    private Author author;
    private int publicationYear;

    public Book(String title, Author author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
}

// Главный класс для запуска приложения
public class Main {
    public static void main(String[] args) {
        // Создаем авторов
        Author author1 = new Author("Александр", "Пушкин");
        Author author2 = new Author("Михаил", "Лермонтов");

        // Создаем книги
        Book book1 = new Book("Медный всадник", author1, 1837);
        Book book2 = new Book("Герой нашего времени", author2, 1840);

        // Выводим информацию о книгах
        System.out.println("Книга 1: " + book1.getTitle() + ", автор: " +
                book1.getAuthor().getFirstName() + " " +
                book1.getAuthor().getLastName() + ", год: " +
                book1.getPublicationYear());

        System.out.println("Книга 2: " + book2.getTitle() + ", автор: " +
                book2.getAuthor().getFirstName() + " " +
                book2.getAuthor().getLastName() + ", год: " +
                book2.getPublicationYear());

        // Изменяем год публикации одной из книг
        book1.setPublicationYear(1876);
        System.out.println("Обновленный год публикации для книги 1: " + book1.getPublicationYear());
    }
}