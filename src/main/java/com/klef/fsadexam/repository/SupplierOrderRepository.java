package com.klef.fsadexam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsadexam.model.SupplierOrder;

public interface SupplierOrderRepository extends JpaRepository<SupplierOrder,Integer>
{
}