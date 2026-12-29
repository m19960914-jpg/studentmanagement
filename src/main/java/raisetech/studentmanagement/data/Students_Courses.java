package raisetech.studentmanagement.data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter


public class Students_Courses {
    private String id;

    private int studentId;     // student_id にマッピングされます
    private String courseName; // course_name にマッピングされます
    private LocalDate startDate; // start_date にマッピングされます
    private LocalDate endDate;   // end_date にマッピングされます




}
