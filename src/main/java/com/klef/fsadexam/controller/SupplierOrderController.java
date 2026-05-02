package com.klef.fsadexam.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsadexam.model.SupplierOrder;
import com.klef.fsadexam.service.SupplierOrderService;

@RestController
@RequestMapping("/orders")
public class SupplierOrderController
{
    @Autowired
    private SupplierOrderService s;

    @PostMapping
    public SupplierOrder add(@RequestBody SupplierOrder o)
    {
        return s.addOrder(o);
    }

    @GetMapping
    public List<SupplierOrder> get()
    {
        return s.getOrders();
    }
}