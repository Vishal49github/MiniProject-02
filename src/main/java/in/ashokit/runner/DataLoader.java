package in.ashokit.runner;

import java.util.Arrays;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import in.ashokit.entity.CourseEntity;
import in.ashokit.entity.EnquiryStatusEntity;
import in.ashokit.repo.CourseRepo;
import in.ashokit.repo.EnquiryStatusRepo;

@Component
public class DataLoader implements ApplicationRunner{
	
    private final CourseRepo courseRepo;
    private final EnquiryStatusRepo enqStatusRepo;

    // ✅ Constructor Injection
    public DataLoader(CourseRepo courseRepo, EnquiryStatusRepo enqStatusRepo) {
        this.courseRepo = courseRepo;
        this.enqStatusRepo = enqStatusRepo;
    }

	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		courseRepo.deleteAll();
		enqStatusRepo.deleteAll();
		
        CourseEntity c1 = new CourseEntity();
        c1.setCourseName("Java");

        CourseEntity c2 = new CourseEntity();
        c2.setCourseName("Python");

        CourseEntity c3 = new CourseEntity();
        c3.setCourseName("DevOps");
        
        courseRepo.saveAll(Arrays.asList(c1,c2,c3));
        
        // ✅ Add Enquiry Statuses
        EnquiryStatusEntity s1 = new EnquiryStatusEntity();
        s1.setAccStatus("New");

        EnquiryStatusEntity s2 = new EnquiryStatusEntity();
        s2.setAccStatus("Enrolled");

        EnquiryStatusEntity s3 = new EnquiryStatusEntity();
        s3.setAccStatus("Lost");

        enqStatusRepo.saveAll(Arrays.asList(s1, s2, s3));
		
	}

}
