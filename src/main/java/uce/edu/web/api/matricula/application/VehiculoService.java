package uce.edu.web.api.matricula.application;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.web.api.matricula.application.representation.VehiculoRepresentation;
import uce.edu.web.api.matricula.domain.Vehiculo;
import uce.edu.web.api.matricula.infraestructure.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    public List<VehiculoRepresentation> listarTodos() {
        List<VehiculoRepresentation> list = new ArrayList<>();
        for (Vehiculo ve : this.vehiculoRepository.listAll()) {
            list.add(this.mapperToER(ve));
        }
        return list;
    }

    
    

    @Transactional
    public void crear(VehiculoRepresentation ve){
        this.vehiculoRepository.persist(this.mapperToVehiculo(ve));
    }

   

   

    @Transactional
    public void eliminar(Integer id){
        this.vehiculoRepository.deleteById(id.longValue());
    }

    

    private VehiculoRepresentation mapperToER (Vehiculo ve){
        VehiculoRepresentation veR = new VehiculoRepresentation();
        veR.id=ve.id;
        veR.marca=ve.marca;
        veR.modelo=ve.modelo;
        veR.chasis=ve.chasis;
        veR.fechaMatricula=ve.fechaMatricula;
        veR.fechaFabricacion=ve.fechaFabricacion;

        
       
        
        return veR;
    }



  private Vehiculo mapperToVehiculo (VehiculoRepresentation ve){
    Vehiculo veR = new Vehiculo();
    
    veR.marca = ve.marca;
    veR.modelo = ve.modelo;
    veR.chasis = ve.chasis;
    veR.fechaMatricula = ve.fechaMatricula;
    veR.fechaFabricacion = ve.fechaFabricacion;
    
    return veR;
}




   
   

}
