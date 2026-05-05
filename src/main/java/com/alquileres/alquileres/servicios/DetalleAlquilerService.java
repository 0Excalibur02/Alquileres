package com.alquileres.alquileres.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.alquileres.alquileres.entidades.DetalleAlquiler;
//import com.alquileres.alquileres.entidades.DetalleAlquilerId;
import com.alquileres.alquileres.Repositorios.DetalleAlquilerRepository;
import java.util.List;

@Service
public class DetalleAlquilerService {

    @Autowired
    private DetalleAlquilerRepository detalleAlquilerRepository;

    public List<DetalleAlquiler> findAll() {
        return detalleAlquilerRepository.findAll();
    }

    public void deleteByAlquilerId(int id) {
        detalleAlquilerRepository.deleteByAlquiler_Id(id);
    }

    public DetalleAlquiler save(DetalleAlquiler detalle) {
        return detalleAlquilerRepository.save(detalle);
    }
}

