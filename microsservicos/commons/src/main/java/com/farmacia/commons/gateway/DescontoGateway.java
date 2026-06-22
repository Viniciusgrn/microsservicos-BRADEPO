package com.farmacia.commons.gateway;

import com.farmacia.commons.dto.DescontoRequest;
import com.farmacia.commons.dto.DescontoResponse;

public interface DescontoGateway {
    DescontoResponse calcular(DescontoRequest request);
}
