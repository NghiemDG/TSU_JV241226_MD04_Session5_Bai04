package ra.md4_session5_ex01.repository;

import org.springframework.stereotype.Repository;
import ra.md4_session5_ex01.model.Student;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        Connection conn = null;
        CallableStatement cstmt = null;
        ResultSet rs = null;
        try {
            conn = Database.getConnection();
            cstmt = conn.prepareCall("{call getAllStudents()}");
            rs = cstmt.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setStudentName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                String birthdayStr = rs.getString("birthday");
                if (birthdayStr != null && !birthdayStr.isEmpty()) {
                    student.setBirthday(LocalDate.parse(birthdayStr));
                } else {
                    student.setBirthday(null);
                }
                student.setAvgMark(rs.getFloat("averageMark"));
                students.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Database.closeConnection(conn, cstmt);
        }
        return students;
    }

    public void save(Student student) {
        Connection conn = null;
        CallableStatement cstmt = null;
        try {
            conn = Database.getConnection();
            if (student.getId() != 0) {
                cstmt = conn.prepareCall("{call updateStudent(?,?,?,?,?)}");
                cstmt.setInt(5, student.getId());
            } else {
                cstmt = conn.prepareCall("{call addStudent(?,?,?,?)}");
            }
            cstmt.setString(1, student.getStudentName());
            cstmt.setString(2, student.getEmail());
            if (student.getBirthday() != null) {
                cstmt.setString(3, student.getBirthday().toString());
            } else {
                cstmt.setString(3, null);
            }
            cstmt.setFloat(4, student.getAvgMark());
            cstmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            Database.closeConnection(conn, cstmt);
        }
    }

    public Student findById(int id) {
        Student student = null;
        Connection conn = null;
        CallableStatement cstmt = null;
        ResultSet rs = null;
        try {
            conn = Database.getConnection();
            cstmt = conn.prepareCall("{call getStudent(?)}");
            cstmt.setInt(1, id);
            rs = cstmt.executeQuery();
            while (rs.next()) {
                student = new Student();
                student.setId(rs.getInt("id"));
                student.setStudentName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                String birthdayStr = rs.getString("birthday");
                if (birthdayStr != null && !birthdayStr.isEmpty()) {
                    student.setBirthday(LocalDate.parse(birthdayStr));
                } else {
                    student.setBirthday(null);
                }
                student.setAvgMark(rs.getFloat("averageMark"));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            Database.closeConnection(conn, cstmt);
        }
        return student;
    }

    public boolean deleteById(int id) {
        Connection conn = null;
        CallableStatement cstmt = null;
        int rows;
        try {
            conn = Database.getConnection();
            cstmt = conn.prepareCall("{call deleteById(?)}");
            cstmt.setInt(1, id);
            rows = cstmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            Database.closeConnection(conn, cstmt);
        }
        return rows > 0;
    }
    public List<Student> findByNameOrEmail(String iputString, int sortBy) {
        List<Student> students = new ArrayList<>();
        Connection conn = null;
        CallableStatement cstmt = null;
        ResultSet rs = null;
        try {
            conn = Database.getConnection();
            cstmt = conn.prepareCall("{call findByNameOrEmail(?,?)}");
            cstmt.setString(1, iputString);
            cstmt.setInt(2, sortBy);
            rs = cstmt.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setStudentName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                String birthdayStr = rs.getString("birthday");
                if (birthdayStr != null && !birthdayStr.isEmpty()) {
                    student.setBirthday(LocalDate.parse(birthdayStr));
                } else {
                    student.setBirthday(null);
                }
                student.setAvgMark(rs.getFloat("averageMark"));
                students.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Database.closeConnection(conn, cstmt);
        }
        return students;
    }
}
