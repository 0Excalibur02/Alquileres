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
import org.springframework.web.bind.annotation.RequestParam;

import com.alquileres.alquileres.servicios.UsuarioService;
import com.alquileres.alquileres.Repositorios.UsuarioRepository;
import com.alquileres.alquileres.entidades.usuarioenty;
import jakarta.servlet.http.HttpSession;

@Controller
public class UsuariosControladores {

    @Autowired
    private UsuarioService UsuarioService;
	@Autowired
    private UsuarioRepository UsuarioRepository;

//-------------------------------listar usuarios----------------------------------

    @GetMapping("/listUsuarios")
    public String listarUsuarios(Model model) {
        try {
            List<usuarioenty> listaUsaurios = UsuarioService.findAll();
            model.addAttribute("Usuarios", listaUsaurios);
        }
        catch(Exception e) {
            System.out.println("Error al listar Usaurios: " + e);
        }

        return "/admin/can/ViewUsuario";
    }

//-------------------------------me muestra el formulario para eliminar usuarios----------------------------------

    @GetMapping("/deleteUsua/{id}")
	public String deleteUsuario(@PathVariable int id) {
		try {
			UsuarioService.deleteById(id);
		}
		catch(Exception e) {
			System.out.println("Error al eliminar usuario: " + e);
		}
		return "redirect:/listUsuarios";
	}

   
//-------------------------------me muestra el formulario para editar usuarios----------------------------------
    @GetMapping("/editUsua/{id}")
	public String editarUsuario(@PathVariable int id, Model model) {
		try {
			Optional<usuarioenty> objUsuario = UsuarioService.findById(id);
			model.addAttribute("Usuarios", objUsuario.get());
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
		return "/admin/can/Edit_Usuario";
	}

//-------------------------------me muestra el formulario para agregar usuarios----------------------------------

    @GetMapping("/addUsuario")//mostrar formulario para datos
	public String agregarUsuario(Model model) {
		try {

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
		return "/admin/can/Add_Usuario";
	}

//-------------------------------Actuliza base de datos el actualizar usuario----------------------------------

    @PostMapping("/updateUsua")
    public String updateUsuario(Model model, @Validated usuarioenty UsuarioActualizado) {
        try {
            UsuarioService.save(UsuarioActualizado);
        } catch (Exception e) {
            System.out.println("Error al actulizar usuario: " + e);
        }
        return "redirect:/listUsuarios";
    }

//-------------------------------Agrega base de datos usuario nuevo----------------------------------	

	@PostMapping("/insertUsua")
	public String insertUsuario(@Validated usuarioenty objActivo) {
		try {
			UsuarioService.save(objActivo);
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
		return "redirect:/listUsuarios";

	}



}//fin




