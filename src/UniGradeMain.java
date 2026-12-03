import java.util.Scanner;

public class UniGradeMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GradeManager manager = new GradeManager();
        Assessment assessment = null;

        String assessmentType;

        manager.loadFile("UniGradeEngine_txt");

        System.out.println("=== UniGradeEngine ===");

        System.out.print("Do you want to record your data (y/n): ");
        char input = sc.next().toUpperCase().charAt(0);

        if (input == 'Y') {
            while(true){
                sc.nextLine();

                System.out.print("1. Enter Assessment Type(Exam, Practical) or none: ");
                assessmentType = sc.nextLine();

                switch (assessmentType.toLowerCase()){
                    case "exam":
                        assessment = new ExamAssessment();
                        break;
                    case "practical":
                        assessment = new PracticalAssessment();
                        break;
                    default:
                        System.out.println("Invalid Assessment Type");
                        continue;
                }
                break;
            }

            while(true){
                System.out.print("Enter Module Code(e.g. PPA216D): ");
                String moduleCode = sc.nextLine();

                try{
                    assessment.setModuleCode(moduleCode);
                    break;
                }catch (InvalidGradeException e){
                    System.out.println(e.getMessage());
                }

            }

            while(true){
                System.out.print("Enter Assessment title: ");
                String title = sc.nextLine();

                try{
                    assessment.setTitle(title);
                    break;
                }catch (InvalidGradeException e){
                    System.out.println(e.getMessage());
                }
            }

            while(true){
                System.out.print("Enter Module score(0 - 100): ");
                double moduleScore = sc.nextDouble();

                try{
                    assessment.setScore(moduleScore);
                    break;
                }catch (InvalidGradeException e){
                    System.out.println(e.getMessage());
                }
            }

            while(true){
                System.out.print("Enter Weight: ");
                double moduleWeight = sc.nextDouble();

                try{
                    assessment.setWeight(moduleWeight);
                    break;
                }catch (InvalidGradeException e){
                    System.out.println(e.getMessage());
                }
            }

            if(assessment instanceof ExamAssessment exam){
                while(true){
                    sc.nextLine();

                    System.out.print("Enter Exam venue: ");
                    String venu = sc.nextLine();

                    try{
                        exam.setVenue(venu);
                        break;
                    }catch (InvalidGradeException e){
                        System.out.println(e.getMessage());
                    }
                }

                while(true){
                    System.out.print("Enter number of seats in that venue: ");
                    int seats = sc.nextInt();

                    try{
                        exam.setSeats(seats);
                        break;
                    }catch (InvalidGradeException e){
                        System.out.println(e.getMessage());
                    }
                }
            }else if(assessment instanceof PracticalAssessment practical){
                while(true){
                    sc.nextLine();

                    System.out.print("Enter your Repourl: ");
                    String url = sc.nextLine();

                    try{
                        practical.setRepoUrl(url);
                        break;
                    }catch (InvalidGradeException e){
                        System.out.println(e.getMessage());
                    }

                }
            }
            manager.addItem(assessment);
            System.out.println(assessment.toString());
        }

        manager.saveFile("UniGradeEngine_txt");

        System.out.print("Want to record your data (y/n): ");
        char input2 =  sc.next().toUpperCase().charAt(0);

        if (input2 == 'Y') {
            manager.printLogs();
        }

    }
}
