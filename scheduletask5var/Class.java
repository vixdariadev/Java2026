package scheduletask5var;

public class Class {
    private String classCode;
    private String subjectName;
    private String time;

    public Class(String classCode, String subjectName, String time) {
        this.classCode = classCode;
        this.subjectName = subjectName;
        this.time = time;
    }

    public String getClassCode() {
        return classCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getTime() {
        return time;
    }

    @Override
    public String toString() {
        return "Код: " + classCode + " | Предмет: " + subjectName + " | Час: " + time;
    }
}
