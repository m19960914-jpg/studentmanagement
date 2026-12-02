package raisetech.studentmanagement.controller;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import raisetech.studentmanagement.controller.converter.StudentConverter;
import raisetech.studentmanagement.data.Student;
import raisetech.studentmanagement.data.Students_Courses;
import raisetech.studentmanagement.domain.StudentDetail;
import raisetech.studentmanagement.repository.StudentRepository;
import raisetech.studentmanagement.service.StudentService;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import java.util.List;
import java.util.Arrays;

@Controller
public class StudentController {

    private  StudentService service;
    private StudentConverter converter;

    @Autowired
    public StudentController(StudentService service,StudentConverter converter) {
     this.service = service;
     this.converter = converter;
    }

    @GetMapping("/studentList")
public String getStudentList(Model model) {
        List<Student> students = service.searchStudentList();
        List<Students_Courses> studentsCourses = service.searchStudentsCourseList();
        model.addAttribute("studentList",converter.convertStudentDetail(students,studentsCourses));
        return "StudentList"; // Mapperを呼び出して全員分のリストをそのまま返す
}


@GetMapping("/students_CourseList")
public List<Students_Courses> getStudentsCourseList() {
    return service.searchStudentsCourseList(); // Mapperを呼び出して全員分のリストをそのまま返す
}

@GetMapping("/newStudent")
public String newStudent(Model model) {
     StudentDetail studentDetail = new StudentDetail();
     studentDetail.setStudent(new Student());
        studentDetail.setStudentsCourses(Arrays.asList(new Students_Courses()));
        model.addAttribute
                ("studentDetail" ,new StudentDetail());
        return "resisterStudent";
}

@PostMapping("/resisterStudent")
    public String resisterStudent(@ModelAttribute StudentDetail studentDetail, BindingResult result) {
       if(result.hasErrors()){
           return "resisterStudent";
       }

       //System.out.println(studentDetail.getStudent().getName()+"sangasinkizyukouseitositetourokusaremasita");
    service.resisterstudent(studentDetail);
    return "redirect:/studentList";

}

}
