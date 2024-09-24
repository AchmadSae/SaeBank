package com.sae.accounts.Repository;

import com.sae.accounts.entity.Accounts;
import com.sae.accounts.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountsRepository extends JpaRepository<Accounts, Long> {
}
