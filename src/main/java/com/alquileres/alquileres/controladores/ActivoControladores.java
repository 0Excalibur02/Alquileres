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

import com.alquileres.alquileres.servicios.ActivoService;
import com.alquileres.alquileres.servicios.CategoriaService;
import com.alquileres.alquileres.servicios.EstadoService;
import com.alquileres.alquileres.servicios.MarcaService;
import com.alquileres.alquileres.entidades.activoenty;
import com.alquileres.alquileres.entidades.categoriaenty;
import com.alquileres.alquileres.entidades.estadoenty;
import com.alquileres.alquileres.entidades.marcaenty;


@Controller
public class ActivoControladores {

	@Autowired
	private ActivoService ActivoService;
	@Autowired
	private CategoriaService CategoriaService;
	@Autowired
	private EstadoService EstadoService;
	@Autowired
	private MarcaService MarcaService;
	
//-------------------------------------------------------------------------------------listar activos----------------------------------------------------------------------------

	@GetMapping("/listActivos")
	public String listarActivo(Model model) {
		try {
			
			
			List<activoenty> listaActivos = ActivoService.findAll();
			model.addAttribute("Activos", listaActivos);
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
		return "/admin/can/ViewActivo";
	}

	//-----------------------------------------------------------------------------agregar activos----------------------------------------------------------------------------

	@GetMapping("/addActivo")//mostrar formulario para datos
	public String agregarCandidato(Model model) {
		try {
			List<marcaenty> listaMarca = MarcaService.findAll();  //List<entidad> listaMarca(Nom Objeto) = MarcaService.findAll();
			model.addAttribute("marca", listaMarca);	//model.addAttribute("marca"(tener en cuenta en el html), listaMarca);

			List<estadoenty> listaEstado = EstadoService.findAll();
			model.addAttribute("estado", listaEstado);

			List<categoriaenty> listaCategorias = CategoriaService.findAll();
			model.addAttribute("categoria", listaCategorias);
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
		return "/admin/can/Add_Activo";
	}
    
//-----------------------------------------------------------------------------Editar me muestra el formulario para editar activos------------------------------------------	
	@GetMapping("/editAct/{id}")
	public String editarCandidato(@PathVariable int id, Model model) {
		try {
			List<categoriaenty> listaCategorias = CategoriaService.findAll();
			model.addAttribute("categoria", listaCategorias);

			List<estadoenty> listaEstado = EstadoService.findAll();
			model.addAttribute("estado", listaEstado);

			List<marcaenty> listaMarca = MarcaService.findAll();
			model.addAttribute("marca", listaMarca);

			Optional<activoenty> objActivo = ActivoService.findById(id);
			model.addAttribute("Activos", objActivo.get());
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
		return "/admin/can/Edit_Activo";
	}
//-----------------------------------------------------------------------------Agrega base de datos el actualizar activo------------------------------------------
	@PostMapping("/insertAct")//agregar base de datos
	public String insertCandidato(@Validated activoenty objActivo) {
		try {
			ActivoService.save(objActivo);
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
		return "redirect:/listActivos";
	}
//-----------------------------------------------------------------------------Actualiza base de datos el actualizar activo------------------------------------------
	@PostMapping("/updateAct")
	public String updateActivo(Model model, @Validated activoenty activoActualizado) {
    	try {
        	ActivoService.save(activoActualizado);
    	} catch (Exception e) {
       		System.out.println("Error: " + e);
    	}
    return "redirect:/listActivos";
	}

//-----------------------------------------------------------------------------Eliminar me muestra el formulario para eliminar activos------------------------------------------	
	@GetMapping("/deleteAct/{id}")
	public String deleteCandindate(@PathVariable int id) {
		try {
			ActivoService.deleteById(id);
		}
		catch(Exception e) {
			System.out.println("Error: "+e);
		}
		return "redirect:/listActivos";
	}

}
