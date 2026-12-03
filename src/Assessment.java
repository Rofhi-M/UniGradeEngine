public class Assessment {
    private String  moduleCode;
    private String  title;
    private double score;
    private double weight;

    public Assessment() {
        this.moduleCode = "";
        this.title = "";
        this.score = 0.0;
        this.weight = 0.0;
    }

    public String getModuleCode(){
        return moduleCode;
    }

    public void setModuleCode(String module) {
        if(module == null || !module.trim().toUpperCase().matches("^[A-Z]{3,4}\\d{3}[A-Z]?$")){
            throw new InvalidGradeException("Invalid Module Code.");
        }
        this.moduleCode = moduleCode.trim().toUpperCase();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if(title == null || title.trim().isEmpty() || title.trim().toUpperCase().matches("\\d+")) {
            throw new  InvalidGradeException("Invalid Title, title cannot be empty or numbers only.");
        }
        this.title = title.trim().toUpperCase();
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score){
        if(score < 0.0 || score > 100.0){
            throw new InvalidGradeException("Invalid Score, score must be between 0.0 and 100.");
        }

        this.score = score;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight){
        if(weight < 1.0 || weight > 100.0) {
            throw new InvalidGradeException("Invalid Weight, weight should be between 1.0 and 100.");
        }

        this.weight = weight;
    }

    @Override
    public String toString() {
        return "ModuleCode: " + moduleCode + " | " + "Title: " + title + " | Score: " + score + "% | Weight: " + weight + "%";
    }

}
