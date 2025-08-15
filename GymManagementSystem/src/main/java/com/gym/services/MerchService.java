package com.gym.services;

import com.gym.dao.MerchDAO;
import com.gym.models.Merch;

import java.math.BigDecimal;
import java.util.List;

public class MerchService {
    private final MerchDAO dao = new MerchDAO();

    public Merch addItem(String name, String type, BigDecimal price, int qty) {
        return dao.create(new Merch(null, name, type, price, qty));
    }

    public List<Merch> listAll() { return dao.listAll(); }

    public BigDecimal totalStockValue() { return dao.totalStockValue(); }
}
