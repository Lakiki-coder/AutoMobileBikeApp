public enum Zones {
    NORTHCENTRAL("Benue","FCT","kogi","Kwara","Nasarawa","Niger","Plateau"),
    NORTHEAST("Adamawa,Bauchi,Burnu,Gombe,Taraba,Yobe"),
    NORTHWEST ("Kaduna,Kastina,Kano,Kebbi,Sokoto,Zamfara"),
    SOUTHEAST("Abia","Anambra","Ebonyi","Enugu","Imo"),
    SOUTHSOUTH("Akwa-Ibom","Bayelsa","Cross-River","Delte","Edo","Rivers"),
    SOUTHWEST("Ekiti","Lagos","Osun","Ondo","Ogun","Oyo");

    private String [] states;

    Zones(String... states){
        this.states = states;
    }



    public void seteState(String [] states){
                  this.states = states;
    }
    public String[] getStates(){
                  return this.states;
    }
}
