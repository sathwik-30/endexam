package com.klef.fsadexam.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsadexam.model.SupplierOrder;
import com.klef.fsadexam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderServiceImpl implements SupplierOrderService
{
    @Autowired
    private SupplierOrderRepository r;

    public SupplierOrder addOrder(SupplierOrder o)
    {
        return r.save(o);
    }

    public List<SupplierOrder> getOrders()
    {
        return r.findAll();
    }
}