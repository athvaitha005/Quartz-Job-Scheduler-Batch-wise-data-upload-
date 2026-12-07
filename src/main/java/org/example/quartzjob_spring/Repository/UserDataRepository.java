package org.example.quartzjob_spring.Repository;

import org.example.quartzjob_spring.Entity.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDataRepository extends JpaRepository<UserData, String> {
}
