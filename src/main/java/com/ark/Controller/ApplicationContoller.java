package com.ark.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ark.Repo.NotificationRepository;
import com.ark.Service.ApplicationService;
import com.ark.dto.ApplicationRequest;
import com.ark.dto.ApplicationResponse;
import com.ark.model.Notification;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "http://localhost:3000")

 public class ApplicationContoller{



@Autowired


private ApplicationService applicationService;




@Autowired
private NotificationRepository notificationRepo; // 🔸 Inject repo

@PostMapping("/apply")
public ApplicationResponse apply(@RequestBody ApplicationRequest request) {
    ApplicationResponse response = applicationService.apply(request);

    // 🔔 Create and save notification
    Notification note = new Notification();
    note.setMessage("You applied to Job ID: " + request.JobId);
    note.setRead(false);
    note.setTimestamp(LocalDateTime.now());
    notificationRepo.save(note);

    return response;
}



@GetMapping("/student/{studentEmail}")
public List<ApplicationResponse>getByStudentEmail(@PathVariable String studentEmail)
{
return applicationService.getApplicationsByStudent(studentEmail);
}


@GetMapping("/job/{jobId}")

public List<ApplicationResponse>getByJobId(@PathVariable Long jobId)
{
return applicationService.getApplicationByJob(jobId);
}

}

