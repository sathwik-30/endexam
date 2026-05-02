package com.klef.fsadexam.service;

import java.util.List;
import com.klef.fsadexam.model.SupplierOrder;

public interface SupplierOrderService
{
    public SupplierOrder addOrder(SupplierOrder o);
    public List<SupplierOrder> getOrders();
}