package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.repository.OrderRepository;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public ra.edu.entity.Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ra.edu.exception.ResourceNotFoundException("Order not found with id: " + id));
    }
}
