package com.farmacia.commons.gateway;

import java.math.BigDecimal;

public interface FarmaciaGateway {
    BigDecimal percentualProgressivo(Long farmaciaId, BigDecimal valorAcumulado);
}
