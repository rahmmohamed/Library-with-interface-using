import java.util.ArrayList;
import java.util.List;

public class Lecteur extends Person{



Lecteur(String name,int id){
    super(name,id);
}
private List<Book> borrowedBooks = new ArrayList<>();

public void borrowBook(Book book) {
    borrowedBooks.add(book);
}
public void borrowedBook() {
    for(Book b:borrowedBooks)
    {
        System.out.println("Name"+b.getTitle()+"id"+b.getIdbook());
    }
}

public void borrowBook(int idc) {
    for (Book b : borrowedBooks) {
        if (b.getIdbook() == idc) {
            borrowedBooks.remove(b);
            return;
        }
    }
}
 public String toString(){
         return "name :"+ getname() + "id  :"+ getid();
      }
}