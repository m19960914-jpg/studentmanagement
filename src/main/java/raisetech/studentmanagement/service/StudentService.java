package raisetech.studentmanagement.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import raisetech.studentmanagement.data.Student;
import raisetech.studentmanagement.data.Students_Courses;
import raisetech.studentmanagement.domain.StudentDetail;
import raisetech.studentmanagement.repository.StudentRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {
    private   StudentRepository repository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.repository = studentRepository;
    }

    public List<Student> searchStudentList()
    {

        // 絞り込みをする。年齢が30代の人のみを抽出する。
        // 抽出したリストをコントローラーに返す。
        //ここで何かしらの処理を実行42
      //  return repository.search();
        return repository.searchStudentList();
    }
    public List<Students_Courses> searchStudentsCourseList()
    {

        // 絞り込み検索で「Javaコース」のコース情報のみを抽出する。
        // 抽出したリストをコントローラーに返す。
        return repository.searchj();

        //return repository.searchStudentsCourseList();
    }

    @Transactional
    public void resisterstudent(StudentDetail studentDetail) {
      Student student = studentDetail.getStudent();


        repository.register(student);


        for (Students_Courses studentsCourses : studentDetail.getStudentsCourses()){
            if(studentsCourses.getCourseName()!= null && !studentsCourses.getCourseName().isEmpty())
            {studentsCourses.setStudentId(student.getId());
                studentsCourses.setStartDate(LocalDate.now());

                studentsCourses.setEndDate(LocalDate.now().plusYears(1));
                repository.registerStudentsCourses(studentsCourses);

            }}

    }
    public StudentDetail searchStudent(int id) {
        StudentDetail studentDetail = new StudentDetail();
        Student student = repository.searchStudent(id);
        List<Students_Courses> studentsCourses = repository.searchStudentsCourses(student.getId());
        studentDetail.setStudent(student);
        studentDetail.setStudentsCourses(studentsCourses);
        return studentDetail;
    }

    @Transactional
    public void updateStudentDetail(StudentDetail studentDetail) {
        repository.updateStudent(studentDetail.getStudent());
    }
}
