package com.alquileres.alquileres.controladores;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.alquileres.alquileres.servicios.ClienteService;
import com.alquileres.alquileres.entidades.clienteenty;

@Controller
public class ClienteControladores {

    @Autowired
    private ClienteService ClienteService;

//-----------------------------------------------------------------------------listar clientes----------------------------------------------------------------------------
    @GetMapping("/listCliente")
    public String listarCliente(Model model) {
        try {
            List<clienteenty> listaClientes = ClienteService.findAll();
            model.addAttribute("cliente", listaClientes);
        }
        catch(Exception e) {
            System.out.println("Error al listar clientes: " + e);;
        }

        return "/admin/can/ViewClientes";
    }

//-----------------------------------------------------------------------------Elimina clientes----------------------------------------------------------------------------

    @GetMapping("/deleteCliente/{id}")
	public String deleteCliente(@PathVariable int id) {
		try {
			ClienteService.deleteById(id);
		}
		catch(Exception e) {
			System.out.println("Error al eliminar Cliente: " + e);
		}
		return "redirect:/listCliente";
	}

   
//-----------------------------------------------------------------------------Edita me muestra el formulario para editar usuarios------------------------------------------
    @GetMapping("/editCliente/{id}")
	public String EditarCliente(@PathVariable int id, Model model) {
		try {
			Optional<clienteenty> objCliente = ClienteService.findById(id);
			model.addAttribute("Cliente", objCliente.get());
		} catch (Exception e) {
			System.out.println("Error al editar Cliente: " + e);
		}
		return "/admin/can/Edit_Cliente";
	}

//-----------------------------------------------------------------------------agrega me muestra el formulario para agregar usuarios------------------------------------------

    @GetMapping("/addCliente")
	public String agregarUsuario(Model model) {
		try {
			
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
		return "/admin/can/Add_Cliente";
	}

//-----------------------------------------------------------------------------Actuliza base de datos el actualizar usuario------------------------------------------

    @PostMapping("/updateCliente")
    public String updateUsuario(Model model, @Validated clienteenty ClienteActualizado) {
        try {
            ClienteService.save(ClienteActualizado);
        } catch (Exception e) {
            System.out.println("Error al actualizar Cliente: " + e);
        }
        return "redirect:/listCliente";
    }

//--------------------------------------------------------------------------------------Agrega base de datos usuario nuevo------------------------------------------	

	@PostMapping("/insertCliente")//agregar base de datos
	public String insertUsuario(@Validated clienteenty objCliente) {
		try {
			ClienteService.save(objCliente);
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
		return "redirect:/listCliente";
	}

}
