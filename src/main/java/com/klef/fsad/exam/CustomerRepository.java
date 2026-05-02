package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<CustomerAccount, Integer> {
}