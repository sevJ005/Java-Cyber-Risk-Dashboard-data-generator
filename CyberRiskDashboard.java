import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class CyberRiskDashboard {
    private static final String[] INCIDENT_TYPES = {
        "Malware Alert", "Phishing Attempt", "Failed Login", "Unauthorized Access", "System Downtime"
    };
    private static final String[] RISKS = {"Low", "Medium", "High"};
    private static final String[] STATUSES = {"Open", "In Progress", "Resolved"};
    private static final String[] ACTIONS = {"Isolate machine", "Lock account", 
    "Train staff on phishing", "Restore backup", "Investigate access logs"
    };

    public static void main(String[] args) throws IOException {
        // Generating random incidents
        List<Incident> incidents = generateIncidents(30);

        //Exporting to CSV
        exportToCSV(incidents, "incidents.csv");

        //Printing summary report
        generateSummary(incidents);
    }

    private static List<Incident> generateIncidents(int n) {
        List<Incident> list = new ArrayList<>();
        Random rand = new Random();

        for(int i = 0; i< n; i++){
            String type = INCIDENT_TYPES[rand.nextInt(INCIDENT_TYPES.length)];
            String risk = RISKS[rand.nextInt(RISKS.length)];
            String status = STATUSES[rand.nextInt(STATUSES.length)];
            String action = ACTIONS[rand.nextInt(ACTIONS.length)];

            // picking a random date from the last 30 days
            LocalDate date = LocalDate.now().minusDays(rand.nextInt(30));

            list.add(new Incident(date.toString(), type, risk, status, action));
        }   
        return list;
    }

    private static void exportToCSV(List<Incident> incidents, String filename) throws IOException{
        try(PrintWriter writer = new PrintWriter(new FileWriter(filename))){
            // Header
            writer.println("Date,Type,Risk,Status,Action");

            // Write date
            for(Incident inc : incidents){
                writer.println(inc.toString());
            }
            System.out.println("CSV file created: " + filename);
        } catch (IOException e) {
            System.err.println("Error writing CSV: " + e.getMessage());
        }
    }

    private static void generateSummary(List<Incident> incidents) {
        int total = incidents.size();
        int high = 0; int medium = 0; int low = 0;
        int open = 0; int inProgress = 0; int resolved = 0;

        for(Incident inc : incidents){
            switch (inc.getRisk()) {
                case "High": high++; break;
                case "Medium": medium++; break;
                case "Low": low++; break;
            }

            switch (inc.getStatus()){
                case "Open": open++; break;
                case "In Progress": inProgress++; break;
                case "Resolved": resolved++; break;
            }
        }

        System.out.println("\n === Weekly Cyber Risk Summary ===");
        System.out.println("Total Incidents: " + total);
        System.out.println("High Risk: " + high + " | Medium: " + medium + " | Low: " + low);
        System.out.println("Open: " + open + " | In Progress: " + inProgress + " | Resolved: " + resolved);
    }
}