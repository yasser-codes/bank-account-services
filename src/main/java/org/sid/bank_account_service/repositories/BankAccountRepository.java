package org.sid.bank_account_service.repositories;

import java.util.List;

import org.sid.bank_account_service.entities.BankAccount;
import org.sid.bank_account_service.enums.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import jakarta.annotation.Resource;

@RepositoryRestResource
public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
	@RestResource(path = "/byType")
	List<BankAccount> findByType(@Param("t") AccountType type);

}
