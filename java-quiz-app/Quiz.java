public class Quiz {
    private int id;
    private String title;
    private String description;
    private int timeLimit; // in minutes
    private int totalQuestions;
    private int createdBy;
    
    public Quiz() {}
    
    public Quiz(String title, String description, int timeLimit, int totalQuestions, int createdBy) {
        this.title = title;
        this.description = description;
        this.timeLimit = timeLimit;
        this.totalQuestions = totalQuestions;
        this.createdBy = createdBy;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public int getTimeLimit() { return timeLimit; }
    public void setTimeLimit(int timeLimit) { this.timeLimit = timeLimit; }
    
    public int getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }
    
    public int getCreatedBy() { return createdBy; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }
    
    @Override
    public String toString() {
        return "Quiz{id=" + id + ", title='" + title + "', description='" + description + 
               "', timeLimit=" + timeLimit + " minutes, totalQuestions=" + totalQuestions + "}";
    }
}
