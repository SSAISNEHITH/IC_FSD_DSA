import java.util.List;
public class Main {
    public static void main(String[] args) {
        ResultDAO dao = new ResultDAO();
        StudentResult s1 = new StudentResult(101, "Sai", "Java", 95, "Pass");
        StudentResult s2 = new StudentResult(102, "Rahul", "Python", 75, "Pass");
        StudentResult s3 = new StudentResult(103, "Kiran", "DBMS", 88, "Pass");
        dao.insertResult(s1);
        dao.insertResult(s2);
        dao.insertResult(s3);
        System.out.println("\nRetrieve Student Results:");
        List<StudentResult> list = dao.retrieveResult(101);
        for(StudentResult s : list) {
            s.display();
        }
        System.out.println("\nUpdate Marks:");
        dao.updateMarks(101, "Java", 98);
        System.out.println("\nStudents Scoring Above 80:");
        dao.displayAbove80();
        System.out.println("\nAverage Marks:");
        dao.calculateAverageMarks();
    }
}