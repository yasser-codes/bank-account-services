package org.sid.bank_account_service.web;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.sid.bank_account_service.dto.BankAccountRequestDTO;
import org.sid.bank_account_service.dto.BankAccountResponceDTO;
import org.sid.bank_account_service.entities.BankAccount;
import org.sid.bank_account_service.mappers.AccountMapper;
import org.sid.bank_account_service.repositories.BankAccountRepository;
import org.sid.bank_account_service.service.AccountService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AccountRestController {

	private BankAccountRepository bankAccountRepository;
	private AccountService accountService;
	private AccountMapper accountMapper;
	
	public AccountRestController(BankAccountRepository bankAccountRepository, AccountService accountService, AccountMapper accountMapper) {
		this.bankAccountRepository = bankAccountRepository;
		this.accountService = accountService;
		this.accountMapper = accountMapper;
	}
	
	@GetMapping("/bankAccounts")
	public List<BankAccount> bankAccounts(){
		return bankAccountRepository.findAll();
	}
	
	@GetMapping("/bankAccounts/{id}")
	public BankAccount bankAccount(@PathVariable String id){
		return bankAccountRepository.findById(id)
				.orElseThrow(()->new RuntimeException(String.format("Account %s not found", id)));
	}
	
//	@PostMapping("/bankAccounts")
//	public BankAccount save(@RequestBody BankAccount bankAccount) {
//		if(bankAccount.getId()==null) bankAccount.setId(UUID.randomUUID().toString());
//		return bankAccountRepository.save(bankAccount);
//
//	}

	@PostMapping("/bankAccounts")
	public BankAccountResponceDTO save(@RequestBody BankAccountRequestDTO requestDTO) {
		return accountService.addAccount(requestDTO);
	}
	
	@PutMapping("/bankAccounts/{id}")
	public BankAccount update(@PathVariable String id, @RequestBody BankAccount bankAccount) {
		BankAccount account = bankAccountRepository.findById(id).orElseThrow();
		if (bankAccount.getBalance()!=null) account.setBalance(bankAccount.getBalance());
		if (bankAccount.getCreatedAt()!=null) account.setCreatedAt(new Date());
		if (bankAccount.getType()!=null) account.setType(bankAccount.getType());
		if (bankAccount.getCurrency()!=null) account.setCurrency(bankAccount.getCurrency());
		return bankAccountRepository.save(account);
	}
	
	@DeleteMapping("/bankAccounts/{id}")
	public void deleteAccount(@PathVariable String id){
		bankAccountRepository.deleteById(id);
	}
}

