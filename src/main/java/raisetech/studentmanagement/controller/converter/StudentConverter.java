package raisetech.studentmanagement.controller.converter;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import raisetech.studentmanagement.data.Student;
import raisetech.studentmanagement.data.Students_Courses; // ※パッケージ名はご自身の環境に合わせてください
import raisetech.studentmanagement.domain.StudentDetail;   // ※パッケージ名はご自身の環境に合わせてください


@Component
public class StudentConverter {

    /**
     * 受講生リストと受講コースリストを、受講生詳細（StudentDetail）のリストに変換します。
     */
    public List<StudentDetail> convertStudentDetail(List<Student> students, List<Students_Courses> studentsCourses) {
        List<StudentDetail> studentDetails = new ArrayList<>();

        for (Student student : students) {
            StudentDetail studentDetail = new StudentDetail();
            studentDetail.setStudent(student);

            // 受講生に紐づくコースをフィルタリングしてセットする処理
            List<Students_Courses> convertCourses = new ArrayList<>();
            for (Students_Courses studentCourse : studentsCourses) {
                if (student.getId() == studentCourse.getStudentId()) { // ※IDの型やゲッター名は環境に合わせてください
                    convertCourses.add(studentCourse);
                }
            }

            studentDetail.setStudentsCourses(convertCourses);
            studentDetails.add(studentDetail);
        }

        return studentDetails;
    }
}
