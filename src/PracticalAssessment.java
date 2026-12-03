public class PracticalAssessment extends Assessment {
    private String repoUrl;
    private String submissionStatus;

    public PracticalAssessment() {
        super();
        this.repoUrl = "";
    }

    public String getRepoUrl() {
        return repoUrl;
    }

    public final void setRepoUrl(String repoUrl) {
        if (repoUrl == null || repoUrl.trim().isEmpty()) {
            throw new InvalidGradeException("Repository URL cannot be empty (use 'N/A' if not pushed yet).");
        }

        String cleanedUrl = repoUrl.trim();

        if (cleanedUrl.equalsIgnoreCase("N/A")) {
            this.repoUrl = "N/A";
            return;
        }

        // Must start with https://github.com/<username>/<repo-name> with no spaces
        if (!cleanedUrl.matches("^https://github\\.com/[a-zA-Z0-9-]+/[a-zA-Z0-9._-]+/?$")) {
            throw new InvalidGradeException("Invalid GitHub URL. Expected format: https://github.com/username/repo");
        }

        this.repoUrl = cleanedUrl;
    }

    @Override
    public String toString(){
        return "RepoUrl: " + repoUrl;
    }
}
