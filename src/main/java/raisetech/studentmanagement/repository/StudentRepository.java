package raisetech.studentmanagement.repository;

import org.apache.ibatis.annotations.*;
import raisetech.studentmanagement.data.Student;
import raisetech.studentmanagement.data.Students_Courses;

import java.util.List;


/**
 * 受講生情報を扱うリポジトリ。
 * 全権検索や単一条件での検索、コース情報の検索が行えるクラスです
 */
@Mapper
public interface StudentRepository {

    @Select("select * from student where name =#{name}")
    Student SearchByName(String name);


    @Insert("insert student values (#{name},#{age})")
    void registerStudent(String name, int age);

    /*@Update("update student set age = #{age} where name = #{name}")
          void updateStudent(String name, int age);*/

    @Delete("delete from  student  where name = #{name}")
    void deleteStudent(String name);

    /**
     * 全権検索します。
     *
     * @return 全権検索した受講生情報の一覧
     */

    @Select("select * from students")
    List<Student> searchStudentList();

    @Select("select * from students_courses")
    List<Students_Courses> searchStudentsCourseList();


    @Select("select * from students where age BETWEEN 30 AND 39")
    List<Student> search();


    @Select("select * from students_courses where course_name = 'Java'")
    List<Students_Courses> searchj();

    @Insert(
            "INSERT INTO students(name,age,nickname,kana,email,region,gender,bikou,sakuzyo) "
                    + "VALUES(#{name}, #{age},#{nickname}, #{kana},#{email}, #{region},#{gender}, #{bikou},false)"
    )


    @Options(useGeneratedKeys = true, keyProperty = "id")
    void register(Student student);

    @Insert("INSERT INTO students_courses(student_id, course_name, start_date, end_date) " +
            "VALUES(#{studentId}, #{courseName}, #{startDate}, #{endDate})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void registerStudentsCourses(Students_Courses studentsCourses);


    @Select("select * from students where id = #{id}")
    Student searchStudent(int id);


    @Update("UPDATE students SET name = #{name}, kana = #{kana} ," +
            "nickname = #{nickname}, email = #{email}, region = #{region}, age = #{age}, gender = #{gender}, bikou = #{bikou}" + " WHERE id = #{id}")
    void updateStudent(Student student);

}