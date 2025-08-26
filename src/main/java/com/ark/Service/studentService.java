package com.ark.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ark.Repo.StudentRepository;
import com.ark.Repo.UserRepo;
import com.ark.dto.StudentDto;
import com.ark.model.StudentProfile;
import com.ark.model.User;

@Service
public class studentService{

@Autowired
private StudentRepository studentRepository;

@Autowired
private UserRepo userRepository;

public String createOrUpdate(StudentDto dto){
//Studen student = new Student();
	Optional<User> user = userRepository.findByEmail(dto.getEmail());
	
	System.out.println(user.get());
	
Optional<StudentProfile> student = Optional.of(studentRepository.findByEmail(dto.email).orElse( new StudentProfile("not Student datails..")));

student.get().setCourse(dto.course);
student.get().setUniversity(dto.university);
student.get().setResumeUrl(dto.resumeUrl);
student.get().setName(dto.name);
student.get().setEmail(user.get().getEmail());
student.get().setYearOfStudy(dto.getYearOfStudy());
student.get().setDegree(dto.getDegree());


student.get().setUser(user.get());


studentRepository.save(student.get());
System.out.println(student);


return "Student Profile got saved";


}


//public void createOrUpdate(StudentDto dto, int i) {
//    Optional<User> optionalStudent = studentRepository.findByEmail(dto.getEmail());
//
//    Student student;
//    if (optionalStudent.isPresent()) {
//        student = optionalStudent.get(); // existing record → update
//    } else {
//        student = new Student(); // new student → create
//        student.setEmail(dto.getEmail());
//    }
//
//    student.setName(dto.getName());
//    student.setCourse(dto.getCourse());
//    student.setUniversity(dto.getUniversity());
//    student.setResumeUrl(dto.getResumeUrl());
//    student.setDegree(dto.getDegree());
//    student.setYearOfStudy(dto.getYearOfStudy());
//
//    studentRepository.save(student);
//}


public Optional <StudentProfile> getByUserId(Long userId) {
return studentRepository.findById(userId);
}

public StudentProfile saveStudent(StudentProfile student) {
return studentRepository.save(student);
}



public StudentDto getProfile(String email) {
    StudentProfile s = studentRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("Student profile not found for email: " + email));

    StudentDto dto = new StudentDto();
    dto.name = s.user.getName();
    dto.email = s.getEmail();
    dto.course = s.getCourse();
    dto.university = s.getUniversity();
    dto.resumeUrl = s.getResumeUrl();
    dto.setDegree(s.getDegree());
    dto.setYearOfStudy(s.getYearOfStudy());

    return dto;
}


//public StudentDto getProfile(String email)
//{
//	
//StudentProfile s =studentRepository.findByEmail(email).orElseThrow();
//System.out.println(s);
//StudentDto dto= new StudentDto();
//dto.name=s.user.getName();
//dto.email=s.getEmail();
//dto.course=s.getCourse();
//dto.university=s.getUniversity();
//dto.resumeUrl=s.getResumeUrl();
//dto.setDegree(s.getDegree());
//dto.setYearOfStudy(s.getYearOfStudy());
//
//return dto;
//}

}







