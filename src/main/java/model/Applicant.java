package model;

public class Applicant {

    private int id;
    private String name;
    private String email;
    private String background_experience;
    private String resume;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBackground_experience() {
        return background_experience;
    }

    public void setBackground_experience(String background_experience) {
        this.background_experience = background_experience;
    }

    public String getResume() {
        return resume;
    }

    public void setResume(String resume) {
        this.resume = resume;
    }
}
