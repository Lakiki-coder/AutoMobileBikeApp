public class ZoneDriver {
    public static String checkForState(String state){
        String unknownState = "Unknown State";
        for(Zones zone : Zones.values()){
            for(String states :zone.getStates()){
                if(state.equalsIgnoreCase(states)){
                    unknownState = zone.name();
                    return  unknownState;
                }

            }
        }
        return unknownState;
    }
}
