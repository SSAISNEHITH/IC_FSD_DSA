import java.util.List;
public interface ResultOperations {
    void insertResult(StudentResult student);
    List<StudentResult> retrieveResult(int studentId);
    void updateMarks(int studentId, String subject, int marks);
    void displayAbove80();
    void calculateAverageMarks();
}