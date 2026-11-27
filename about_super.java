class plane {
   String ariline;
   String  flying_alt;
   String fuel_type;
   int maxspeed = 500; 



   plane(String ariline, String flying_alt,String fuel_type){
    this.ariline = ariline;
    this.flying_alt = flying_alt;
    this.fuel_type = fuel_type;
   }

   protected void takeoff(){
    System.out.println(ariline + " plane takeoffs");
   }

   void land(){
    System.out.println(ariline + " plane lands");
   }
}

class cargo_plane extends plane {
    String cargo_load_capacity;
    int maxspeed = 800;

    cargo_plane(String ariline,String flying_alt,String fuel_type,String cargo_load_capacity) {
    super(ariline,flying_alt,fuel_type);
      /*
      this.ariline = ariline;
      this.flying_alt = flying_alt;
      this.fuel_type = fuel_type;
      */
      this.cargo_load_capacity = cargo_load_capacity;
     
    }

    

    void Carry_cargo(){
        super.takeoff();
        System.out.println(ariline + "cargo plane carrries " + cargo_load_capacity + " of cargos at max speed of " + super.maxspeed + " km/hr");
        super.land();
    }

}

class passenger_plane extends plane {
    int seating_capcity;
    int Maxspeed = 700;

   passenger_plane(String ariline,String flying_alt,String fuel_type,int seating_capcity) {
       super(ariline,flying_alt,fuel_type);
      /*
      this.ariline = ariline;
      this.flying_alt = flying_alt;
      this.fuel_type = fuel_type;
      */
      this.seating_capcity = seating_capcity;
      
   }
    

    void Carry_passenger(){
        super.takeoff();
        System.out.println(ariline + " plane carries " + seating_capcity + " passengers");
        super.land();
    }
}
class Militay_plane extends plane {
    int Carry_wepons_capacity;
    int max_speed;

    Militay_plane(String ariline,String flying_alt,String fuel_type , int Carry_wepons_capacity , int max_speed) {
        super(ariline, flying_alt, flying_alt);
        this.Carry_wepons_capacity = Carry_wepons_capacity;
        this.max_speed = max_speed;
    }

    
    void Carry_wepons(){
        super.takeoff();
        System.out.println(ariline + " plane carries " + Carry_wepons_capacity+ " wepons");
        super.land();
    }

   void fuel_type(){
      System.out.println(ariline + "uses " + fuel_type + " for fliying ");
}




public class about_super {
    public static void main(String[] args) {
        passenger_plane pl1 = new passenger_plane("indigo passenger", "1230ft" , "Disel", 245);
        /* 
        pl1.ariline = "vistra passenger";
        pl1.flying_alt = "1300ft";
        pl1.fuel_type = "Dissel";
        pl1.seating_capcity = 220;
        */
        
        pl1.Carry_passenger();

        cargo_plane cp1 = new cargo_plane("kingfisher cargo","800ft","CNG","60tons");
        cp1.Carry_cargo();


        Militay_plane MP1 = new Militay_plane("HAL Tejas", "45447ft", "Petrol" ,450 , 550);
        MP1.Carry_wepons();
       MP1.fuel_type();

    }
}

/*
uses of super keyword
1.super keyword is used to access parent class variables

2..super keyword is used to access parent class methods

3.super keyword is used to call parent class constructor
*/
