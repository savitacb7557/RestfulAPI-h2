package com.tcs.training.springboot.handson;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepositiry extends JpaRepository<Loan,Long> {

}
