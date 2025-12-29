package com.paya.EncouragementService.repository;



import org.springframework.data.domain.Page;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import com.paya.EncouragementService.entity.Employee;
import org.springframework.data.domain.Pageable;

@Repository
public interface EmployeeRepository extends PagingAndSortingRepository<Employee, Long> {
    Page<Employee> findByIsActiveTrue(Pageable pageable);
}
