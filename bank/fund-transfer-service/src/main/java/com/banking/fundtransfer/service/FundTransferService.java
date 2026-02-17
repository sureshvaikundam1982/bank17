package com.banking.fundtransfer.service;

import org.springframework.stereotype.Service;
import com.banking.fundtransfer.model.TransferRequest;
import com.banking.fundtransfer.feign.AccountClient;

@Service
public class FundTransferService {

    private final AccountClient accountClient;

    public FundTransferService(AccountClient accountClient) {
        this.accountClient = accountClient;
    }

    public String transfer(TransferRequest request) {

        Object from = accountClient.getAccount(request.getFromAccountId());
        Object to = accountClient.getAccount(request.getToAccountId());

        if (from == null || to == null) {
            throw new RuntimeException("Invalid account");
        }

        accountClient.debit(request.getFromAccountId(), request.getAmount());
        accountClient.credit(request.getToAccountId(), request.getAmount());

        return "Transfer Successful";
    }
}
