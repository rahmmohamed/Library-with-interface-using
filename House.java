public class House{
   
    private String name;
    int idhouse;
    House( String name, int idhouse){
        this.name=name;
        this.idhouse=idhouse;
      
    }
    public String toString(){
         return "name :"+ name + "id  :"+ idhouse ;
      }
}