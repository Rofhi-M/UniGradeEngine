import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

public class GradeManager {
    private ArrayList<Assessment> assessments;
    private Map<String, Assessment> assessmentMap;
    private Set<String> registeredModules;
    private final List<GradeAuditLog> registeredAssessments;


    public GradeManager() {
        assessments = new ArrayList<>();
        assessmentMap = new HashMap<>();
        registeredModules = new HashSet<>();
        registeredAssessments = new ArrayList<>();

    }

    public boolean addItem(Assessment assessment) {
        String moduleCode = assessment.getModuleCode().trim().toUpperCase();
        String uniqueKeys = moduleCode + ":" + assessment.getTitle().trim().toUpperCase();
        boolean isUnique = registeredModules.add(uniqueKeys);

        if (!isUnique) {
            throw new InvalidGradeException("ModuleCode has already been registered: " + moduleCode);

        }

        this.assessments.add(assessment);
        assessmentMap.put(uniqueKeys, assessment);
        this.registeredAssessments.add(new GradeAuditLog("ADDED", assessment.getModuleCode(), assessment.getTitle(), assessment.getScore()));
        return true;
    }

    public Assessment getAssessment(String moduleCode, String assessmentTitle) {
        String uniqueKeys = moduleCode.trim().toUpperCase() + ":" + assessmentTitle.trim().toUpperCase();
        return assessmentMap.get(uniqueKeys);
    }

    public void printLogs() {
        System.out.println("\n=== Data logged === ");
        if(registeredAssessments.isEmpty()) {
            System.out.println("No activity recorded yet.");
            return;
        }

        for(GradeAuditLog log : registeredAssessments) {
            System.out.println(log);
        }
    }

    public void saveFile(String fileName) {
        try(PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for(Assessment assessment : assessments) {
                if(assessment instanceof PracticalAssessment) {
                    PracticalAssessment pa = (PracticalAssessment) assessment;
                    pw.println("Practical, " + pa.getModuleCode() + ", " + pa.getTitle() + ", " + pa.getScore() + ", " + pa.getWeight() + ", " + pa.getRepoUrl());
                }
                else if(assessment instanceof ExamAssessment) {
                    ExamAssessment ea = (ExamAssessment) assessment;
                    pw.println("Exam ," + ea.getModuleCode() + ", " + ea.getTitle() + ", " + ea.getScore() + ", " + ea.getVenue() + ", " + ea.getSeats());
                }
            }
            System.out.println("Data successfully saved! to " + fileName);
        }catch (IOException e) {
            System.out.println("Error writing file: " + fileName);
        }
    }

    public void loadFile(String fileName) {
        File file = new File(fileName);
        if(!file.exists()) {
            return;
        }

        try(BufferedReader bf = new BufferedReader(new FileReader(fileName))) {
            String line;

            while((line = bf.readLine()) != null) {
                String[] data = line.split(",");

                if(data.length > 0) {
                    String type = data[0];

                    if(type.equalsIgnoreCase("PracticalAssessment") && data.length == 7) {
                        String moduelCode =  data[1];
                        String title = data[2];
                        int score = Integer.parseInt(data[3]);
                        int weight = Integer.parseInt(data[4]);
                        String repoUrl = data[5];
                        String submission = data[6];

                    }else if(type.equalsIgnoreCase("ExamAssessment") && data.length == 5) {
                        String  moduleCode = data[1];
                        String title = data[2];
                        String venue = data[3];
                        int seatNumber = Integer.parseInt(data[4]);
                    }
                }
            }
            System.out.println("Data successfully loaded from " + fileName);
        }catch (IOException e) {
            System.out.println("An error occurred while loading: " + e.getMessage());
        }
    }

}
