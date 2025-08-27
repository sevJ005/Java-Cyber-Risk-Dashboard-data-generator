public class Incident {
    private final String date;
    private final String type;
    private final String risk;
    private final String status;
    private final String action;

    public Incident(String date, String type, String risk, String status, String action){
        this.date = date;
        this.type = type;
        this.risk = risk;
        this.status = status;
        this.action = action;
    }

    public String getDate() { return date;}
    public String getType() { return type;}
    public String getRisk() { return risk;}
    public String getStatus() { return status;}
    public String getAction() { return action;}

    @Override
    public String toString(){
        return date + ", " + type + ", " + risk + ", " + status + ", " + action; 
    }
}

