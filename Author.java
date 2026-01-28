 public class Author extends Person{
    String nationality;
    Author(String name, int id, String nationality){
        super(name,id);
        this.nationality=nationality;}
        public String toString(){
         return "name :"+ getname() + "id  :"+ getid() ;
      }

    public int getIdauthor() {
        return getid();
    }
      
}