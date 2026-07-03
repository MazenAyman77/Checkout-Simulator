package com.mazenscode.checkout.repo;

import com.mazenscode.checkout.entity.BillingShipping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BillingShippingRepository extends JpaRepository<BillingShipping, Long> {

    Optional<BillingShipping> findByOrderId(Long orderId);

}
