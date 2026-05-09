package in.ashokit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.ashokit.entity.StudentEnqEntity;
import in.ashokit.entity.UserDtlsEntity;

@Repository
public interface StudentEnqRepo extends JpaRepository<StudentEnqEntity, Integer>{

	 List<StudentEnqEntity> findByUser(UserDtlsEntity user);
}
