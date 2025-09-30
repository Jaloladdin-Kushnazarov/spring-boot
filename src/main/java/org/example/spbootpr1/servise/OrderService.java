package org.example.spbootpr1.servise;

import lombok.RequiredArgsConstructor;
import org.example.spbootpr1.repository.OrderRepo;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepo orderRepo;
}
