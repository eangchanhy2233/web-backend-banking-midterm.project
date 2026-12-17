package chanthy.spring.banking.service;

import org.springframework.stereotype.Service;
import chanthy.spring.banking.dto.AccountRequest;
import chanthy.spring.banking.dto.AccountResponse;

import java.util.List;

@Service
//@RequiredArgsConstructor
public interface AccountService {
    AccountResponse saveAccount(AccountRequest request);

    List<AccountResponse> getAll();

    AccountResponse getAccountById(Integer id);

    AccountResponse updatedAccount(Integer id, AccountRequest request);

    void deletedAccount(Integer id);

}



