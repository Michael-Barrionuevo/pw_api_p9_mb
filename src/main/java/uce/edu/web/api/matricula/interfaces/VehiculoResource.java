package uce.edu.web.api.matricula.interfaces;
 
import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import uce.edu.web.api.matricula.application.VehiculoService;

import uce.edu.web.api.matricula.application.representation.VehiculoRepresentation;

import uce.edu.web.api.matricula.domain.Vehiculo;

@Path("/vehiculos")
public class VehiculoResource {
    @Inject
    private VehiculoService vehiculoService;
    

    @Context
    private UriInfo uriInfo;
 
    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({"admin","user","vehiculo"})
    public List<VehiculoRepresentation> listarTodos() {
        System.out.println("LISTAR TODOS XXXXX");

        List<VehiculoRepresentation> lista = new ArrayList<>();

            for(VehiculoRepresentation er : vehiculoService.listarTodos()){
                this.construirLinks(er);
                lista.add(er);
            }
        return lista;
    }
 
   
    

    @POST
    @Path("")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response guardar(VehiculoRepresentation vehiculoRepresentation) {
        this.vehiculoService.crear(vehiculoRepresentation);
        return Response.status(Response.Status.CREATED).entity(vehiculoRepresentation).build();
    }
 
 
    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    public void borrar(@PathParam("id") Integer id) {
        this.vehiculoService.eliminar(id);
    }
 
    
    
 
    
   

    private VehiculoRepresentation construirLinks(VehiculoRepresentation er) {
        if (er == null) {
            return null;
        }
        String self = this.uriInfo.getBaseUriBuilder().path(VehiculoResource.class).path(String.valueOf(er.id)).build().toString();

        return er;

    }
 
}