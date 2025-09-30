package org.example.spbootpr1.servise;

import lombok.RequiredArgsConstructor;
import org.example.spbootpr1.repository.CustomerRepo;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

private final CustomerRepo customerRepo;

}
