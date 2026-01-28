public class Place{
  private int idroof;
    private String location;
    private int roof;
    private int etage;
    Place(int idROOF, String location, int roof, int etage){
        this.idroof=idROOF;
        this.location=location;
        this.roof=roof;
        this.etage=etage;
    }
    public String toString(){
return "idroof:"+idroof + "n of roof :"+ roof + "n of etage" + etage;
    }
    
    }