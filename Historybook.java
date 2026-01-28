public class Historybook implements Book{

 private String title; 
    private Author author; 
    private int publicationYear; 
    House house;
     Place place;
    private int idbook;
    Historybook(String title, Author author, int publicationYear, House house, Place place, int idbook){ 
        this.title=title; 
        this.author=author; 
        this.publicationYear=publicationYear; 
        this.house=house;
        this.place=place;
        this.idbook=idbook;
    } 
@Override
public String getTitle(){return title;};
@Override

public  Author getAuthor() {return author;};
@Override

 public  int getIdbook() {return idbook ;};
 @Override
public String gettype(){return "Historybook";};
@Override
public String toString(){
        return "Book :"+title  + " bookid "+ idbook + "Type"+ gettype()  ;
         }






}