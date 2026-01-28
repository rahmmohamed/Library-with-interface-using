import java.util.ArrayList;
import java.util.List;
public class Bibliotheque {
    private List<Book> books;
    private List<Author> authors;
     private List<Lecteur> lecteurs;
    private List<Place> places;
    private List<House> houses;

    public Bibliotheque() {
        books = new ArrayList<>();
        authors = new ArrayList<>();lecteurs = new ArrayList<>();

        places = new ArrayList<>();
        houses = new ArrayList<>();
    }

    // Getters
    public void getBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
    for (Book b :books)
    {System.out.println(b.toString() + "\n");}}

 public void getPlace() {
        if (places.isEmpty()) {
            System.out.println("No place  available.");
            return;
        }
    for (Place b :places)
    {System.out.println(b.toString());}}
    
    
    public void getAuthors() {
        if (authors.isEmpty()) {
            System.out.println("No person  available.");
            return;
        }
    for (Author b :authors)
    {System.out.println(b.toString());}}


 public void getLecteurs() {
        if (lecteurs.isEmpty()) {
            System.out.println("No person  available.");
            return;
        }
    for (Lecteur b :lecteurs)
    {System.out.println(b.toString());}}

    public void getHouses() {
        if (houses.isEmpty()) {
            System.out.println("No house  available.");
            return;
        }
    for (House b :houses)
    {System.out.println(b.toString());}}




    
    // Methods to add items
    public void add(Book book) {
        books.add(book);
    }

    public void add(Lecteur person) {
        lecteurs.add(person);
    }
public void add(Author person) {
        authors.add(person);
    }
    public void add(Place place) {
        places.add(place);
    }

    public void add(House house) {
        houses.add(house);
    }

    // Methods to remove items
    public void remove(Book book) {
        books.remove(book);
    }

   public void remove(Lecteur person) {
        lecteurs.add(person);
    }
public void remove(Author person) {
        authors.add(person);
    }
    public void remove(Place place) {
        places.remove(place);
    }

    public void remove(House house) {
        houses.remove(house);
    }
   
    public void authorbook(int idauthore){
for(Author a :authors)
{if(a.getIdauthor()==idauthore)
{
    for(Book b:books){
        if(b.getAuthor().getIdauthor()==idauthore)
        {System.out.println("books "+ b.toString()+"\n");}
    }
}
}
    }
}