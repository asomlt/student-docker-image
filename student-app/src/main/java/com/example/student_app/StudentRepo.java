package com.example.student_app;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<StudentEntity, Long> {

    // ❌ Remove any wrong methods like: get(), fetch(), retrieve()
    // ✔ Add correct methods if needed:
    // StudentEntity findByName(String name);

}
