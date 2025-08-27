🛡️ Cybersecurity Java Dashboard

A Java-based Cybersecurity Dashboard that simulates incidents, exports them to CSV, and allows visualization of cybersecurity risks using Excel pivot tables and charts. Perfect for demonstrations and reporting practice.


🚀 Features

Generates random cybersecurity incidents, including:

- Date (within last 30 days)

- Type (Malware Alert, Phishing Attempt, Failed Login, Unauthorized Access, System Downtime)

- Risk Level (Low, Medium, High)

- Status (Open, In Progress, Resolved)

- Recommended Action (e.g., Isolate machine, Lock account)

- Exports incidents to a CSV file (incidents.csv)

- Console summary of total incidents, risks, and statuses

- Excel-compatible for pivot tables and charts

⚡ Run the Program

Compile and run the Java files:

```bash
javac Incident.java CyberRiskDashboard.java
java CyberRiskDashboard
```
Output:

incidents.csv file created

Console summary example:

<img width="585" height="213" alt="image" src="https://github.com/user-attachments/assets/1192699e-5983-40de-a7bc-5f8697b6e3cd" />




📊 Excel Visualization

Open the CSV in Excel and use Pivot Tables and Charts to analyze data:

- Pivot Tables: group incidents by Risk, Status, or Type

- Charts: pie charts for Risk distribution, bar charts for Status counts, or line charts for trends

Example Visuals:
<img width="1583" height="996" alt="image" src="https://github.com/user-attachments/assets/1f7c61dc-f502-4a2c-a54b-9cdfc6c420ec" />

<img width="970" height="965" alt="image" src="https://github.com/user-attachments/assets/c45e32af-8a41-401e-838c-423e25150b5e" />


⚙️ Customization

Modify INCIDENT_TYPES, RISKS, STATUSES, or ACTIONS arrays in CyberRiskDashboard.java to generate different incidents

Change the number of generated incidents via generateIncidents(n)


💡 Use Cases

- Security training simulations

- Risk reporting demonstrations


📄 License

Open-source and free for educational or personal use.
