package projectscom.sambhavi.servicemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projectscom.sambhavi.servicemanagement.entity.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByDeletedFalse();
}