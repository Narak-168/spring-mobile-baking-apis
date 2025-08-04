package kh.edu.istad.mobileapi.service;
import kh.edu.istad.mobileapi.dto.AccountResponse;
import kh.edu.istad.mobileapi.dto.CreateAccountRequest;
import kh.edu.istad.mobileapi.dto.UpdateAccountRequest;


import java.util.List;

public interface AccountService {

    AccountResponse createNew(CreateAccountRequest createAccountRequest);

}