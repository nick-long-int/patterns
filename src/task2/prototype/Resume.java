package task2.prototype;

import java.util.ArrayList;
import java.util.List;

public class Resume implements Cloneable{
    private String name;
    private String position;
    private List<String> skills;

    public Resume() {
    }

    public Resume(String name, String position) {
        this.name = name;
        this.position = position;
        try {
            System.out.println("Slow operation....");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        this.skills = List.of("skill1",
                "skill2",
                "skill3",
                "skill4");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    @Override
    protected Resume clone() throws CloneNotSupportedException {
        List<String> skills = new ArrayList<>();
        System.out.println("Fast operation");
        this.skills
                .forEach(skill -> skills.add(skill));
        Resume resume = new Resume();
        resume.setSkills(skills);
        return resume;
    }

    @Override
    public String toString() {
        return "Resume{" +
                "name='" + name + '\'' +
                ", position='" + position + '\'' +
                ", skills=" + skills +
                '}';
    }
}
