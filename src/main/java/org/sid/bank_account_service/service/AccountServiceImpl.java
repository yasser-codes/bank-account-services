package org.sid.bank_account_service.service;

import org.sid.bank_account_service.dto.BankAccountRequestDTO;
import org.sid.bank_account_service.dto.BankAccountResponceDTO;
import org.sid.bank_account_service.entities.BankAccount;
import org.sid.bank_account_service.mappers.AccountMapper;
import org.sid.bank_account_service.repositories.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.UUID;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {
    @Autowired
    private BankAccountRepository bankAccountRepository;
    @Autowired
    private AccountMapper accountMapper;
    @Override
    public BankAccountResponceDTO addAccount(BankAccountRequestDTO bankAccountDTO) {
        BankAccount bankAccount = BankAccount.builder()
                .id(UUID.randomUUID().toString())
                .createdAt(new Date())
                .balance(bankAccountDTO.getBalance())
                .type(bankAccountDTO.getType())
                .currency(bankAccountDTO.getCurrency())
                .build();
        BankAccount saveBankAccount = bankAccountRepository.save(bankAccount);
//        BankAccountResponceDTO bankAccountResponceDTO = BankAccountResponceDTO.builder()
//                .id(saveBankAccount.getId())
//                .createdAt(saveBankAccount.getCreatedAt())
//                .balance(saveBankAccount.getBalance())
//                .currency(saveBankAccount.getCurrency())
//                .type(saveBankAccount.getType())
//                .build();
//        return bankAccountResponceDTO;
        BankAccountResponceDTO bankAccountResponceDTO =  accountMapper.fromBankAccount(saveBankAccount);
        return bankAccountResponceDTO;
    }
    
    @Override
    public BankAccountResponceDTO updateAccount(String id, BankAccountRequestDTO bankAccountDTO) {
        BankAccount bankAccount = BankAccount.builder()
                .id(id)
                .createdAt(new Date())
                .balance(bankAccountDTO.getBalance())
                .type(bankAccountDTO.getType())
                .currency(bankAccountDTO.getCurrency())
                .build();
        BankAccount saveBankAccount = bankAccountRepository.save(bankAccount);
        BankAccountResponceDTO bankAccountResponceDTO =  accountMapper.fromBankAccount(saveBankAccount);
        return bankAccountResponceDTO;
    }
}
