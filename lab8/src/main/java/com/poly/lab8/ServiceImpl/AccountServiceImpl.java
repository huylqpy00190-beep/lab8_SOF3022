package com.poly.lab8.ServiceImpl;

import com.poly.lab8.DAO.AccountDAO;
import com.poly.lab8.Service.AccountService;
import com.poly.lab8.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {
    @Autowired
    AccountDAO dao;
    @Override
    public Account findById(String username) {
        return dao.findById(username).orElse(null);
    }
}
