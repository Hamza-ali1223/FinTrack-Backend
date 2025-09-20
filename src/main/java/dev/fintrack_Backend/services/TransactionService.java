package dev.fintrack_Backend.services;


import dev.fintrack_Backend.entities.Transactions;
import dev.fintrack_Backend.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService
{
    public final TransactionRepository transactionRepository;

    @Autowired
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Transactions> getAllTransactions()
    {
        List<Transactions> transactions=transactionRepository.findAll();
        if(transactions.isEmpty())
            return null;
        return transactions;
    }

    public Transactions getTransactionById(Long id)
    {
        Optional<Transactions> transaction=transactionRepository.findById(id);
        return transaction.orElse(null);
    }

    public Transactions saveTransaction(Transactions transaction)
    {
        return transactionRepository.save(transaction);
    }

    public String deleteTransactionById(Long id)
    {
        if(transactionRepository.existsById(id))
        {
            transactionRepository.deleteById(id);
            return "Successfully Deleted Transaction with Id: "+id;
        }

        return "Unable to Delete Transaction with Id: "+id;
    }



}
