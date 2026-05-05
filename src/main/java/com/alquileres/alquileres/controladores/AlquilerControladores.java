package com.alquileres.alquileres.controladores;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

//servicios
import com.alquileres.alquileres.servicios.AlquileresService;
import com.alquileres.alquileres.servicios.DetalleAlquilerService;
import com.alquileres.alquileres.servicios.UsuarioService;

import jakarta.servlet.http.HttpSession;

import com.alquileres.alquileres.servicios.ClienteService;
import com.alquileres.alquileres.servicios.ActivoService;
import com.alquileres.alquileres.Repositorios.DetalleAlquilerRepository;
import com.alquileres.alquileres.Repositorios.UsuarioRepository;
import com.alquileres.alquileres.Repositorios.ClienteRepository;
import com.alquileres.alquileres.Repositorios.ActivoRepository;
import com.alquileres.alquileres.Repositorios.AlquilerRepository;


//entidades
import com.alquileres.alquileres.entidades.alquilerenty;
import com.alquileres.alquileres.entidades.DetalleAlquiler;
import com.alquileres.alquileres.entidades.DetalleAlquilerId;
import com.alquileres.alquileres.entidades.usuarioenty;
import com.alquileres.alquileres.entidades.clienteenty;
import com.alquileres.alquileres.entidades.activoenty;

@Controller
public class AlquilerControladores {
    @Autowired
    private DetalleAlquilerRepository DetalleAlquilerRepository;
    @Autowired
    private AlquileresService AlquileresService;
    @Autowired
    private DetalleAlquilerService DetalleAlquilerService;
    @Autowired
    private UsuarioService UsuarioService;
    @Autowired
    private ClienteService ClienteService;
    @Autowired
    private ActivoService ActivoService;
    @Autowired
    private UsuarioRepository UsuarioRepository;
    @Autowired
    private ActivoRepository ActivoRepository;
    @Autowired
    private AlquilerRepository AlquilerRepository;
    
    @Autowired
    private ClienteRepository ClienteRepository;

    @GetMapping("/listAlquileres")
    public String listarAlquileres(Model model) {
        try {
            List<DetalleAlquiler> listaAlquileres = DetalleAlquilerRepository.findAll();
            model.addAttribute("Alquileres", listaAlquileres);
        } catch (Exception e) {
            System.out.println("Error al listar alquileres: " + e);
        }
        return "admin/can/ViewAlquileres";
    }
//------------------------------------------------------------------------------------------------Agregar Alquileres---------------------------------------------------------
    @GetMapping("/addAlquiler")
public String mostrarFormularioAlquiler(Model model) {
    try {
        model.addAttribute("alquiler", new alquilerenty());
    } catch (Exception e) {
        System.out.println("Error al cargar datos para el formulario: " + e.getMessage());
    }
    return "admin/can/Add_Alquiler";
}


    @GetMapping("/addAlquiler1")
    public String mostrarFormularioAlquiler1(@RequestParam("id") Long idAlquiler, Model model) {
        model.addAttribute("idAlquiler", idAlquiler);
    List<activoenty> listaActivos = ActivoService.findAll();
    model.addAttribute("activos", listaActivos);
        return "admin/can/Add_Alquiler1";
    }

 @GetMapping("/deleteAlquiler/{id}")
	public String deleteUsuario(@PathVariable int id) {
		try {
			AlquileresService.deleteById(id);
		}
		catch(Exception e) {
			System.out.println("Error al eliminar usuario: " + e);
		}
		return "redirect:/listAlquileres";
	}
        
        

    @PostMapping("/guardarDetalle")
public String guardarDetalle(@ModelAttribute DetalleAlquiler detalleAlquiler) {
    try {
        // Crear nuevo ID compuesto si no existe
        if (detalleAlquiler.getId() == null) {
            detalleAlquiler.setId(new DetalleAlquilerId());
        }

        // Obtener las entidades completas
        alquilerenty alquiler = AlquilerRepository.findById(detalleAlquiler.getAlquiler().getId())
            .orElseThrow(() -> new RuntimeException("Alquiler no encontrado"));
            
        activoenty activo = ActivoRepository.findById(detalleAlquiler.getActivo().getId())
            .orElseThrow(() -> new RuntimeException("Activo no encontrado"));

        // Establecer las relaciones
        detalleAlquiler.setAlquiler(alquiler);
        detalleAlquiler.setActivo(activo);
        
        // Configurar el ID compuesto
        detalleAlquiler.getId().setAlquilerId(alquiler.getId());
        detalleAlquiler.getId().setActivoId(activo.getId());

        // Guardar el detalle
        DetalleAlquilerRepository.save(detalleAlquiler);
        
        return "redirect:/listAlquileres";
    } catch (Exception e) {
        e.printStackTrace();
        return "error";
    }
}


    @GetMapping("/validarCliente/{documento}")
    @ResponseBody
    public ResponseEntity<?> validarCliente(@PathVariable String documento) {
        try {
            Optional<clienteenty> clienteEncontrado = ClienteRepository.findBydocumento(documento);

            System.out.println(documento);
            System.out.println(clienteEncontrado.get().getNomCliente());
            System.out.println(clienteEncontrado.isPresent());
            if (clienteEncontrado.isPresent()) {
                return ResponseEntity.ok(clienteEncontrado.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap("error", "Cliente no registrado"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Collections.singletonMap("error", "Error al validar cliente"));
        }


    }


    @PostMapping("/insertAlquiler")
public String insertarAlquiler(@ModelAttribute alquilerenty alquiler, RedirectAttributes redirectAttributes) {
    try {
        if (alquiler.getUsuario() == null || alquiler.getUsuario().getId() == 0) {
            throw new RuntimeException("Usuario no especificado");
        }
        if (alquiler.getCliente() == null || alquiler.getCliente().getIdCliente() == null) {
            throw new RuntimeException("Cliente no especificado");
        }

        usuarioenty usuario = UsuarioRepository.findById(alquiler.getUsuario().getId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        clienteenty cliente = ClienteRepository.findById(alquiler.getCliente().getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        alquiler.setUsuario(usuario);
        alquiler.setCliente(cliente);

        alquilerenty nuevoAlquiler = AlquileresService.save(alquiler);
        redirectAttributes.addAttribute("id", nuevoAlquiler.getId());
        return "redirect:/addAlquiler1";
    } catch (Exception e) {
        e.printStackTrace();
        return "error";
    }
}

    @PostMapping("/insertDetalleAlquiler")
    public String insertarDetalleAlquiler(@Validated DetalleAlquiler nuevoDetalle) {
        try {
            // Guardar el detalle del alquiler directamente
            DetalleAlquilerService.save(nuevoDetalle);
        } catch (Exception e) {
            System.out.println("Error al insertar alquiler: " + e);
        }
        return "redirect:/listAlquileres";
    }
 
       

//---------------------------------------------------------------------------------------------------------Login---------------------------------------------------------	
	
	@GetMapping("/login")  
	public String mostrarFormularioLogin(Model model) {
	    // Agregar el modelo para manejar errores
	    model.addAttribute("error", null);
	    return "admin/can/login";  // Ruta completa a la vista
	}
	
	@PostMapping("/login")
	public String procesarLogin(@RequestParam String correo,
                          @RequestParam String password,
                          Model model,
                          HttpSession session) {
	    try {
            Optional<usuarioenty> usuarioOpt = UsuarioRepository.findByCorreoAndPassword(correo, password);
	        if (usuarioOpt.isPresent()) {
	            usuarioenty usuario = usuarioOpt.get();
	            session.setAttribute("usuarioId", usuario.getId());
		            session.setAttribute("usuarioNombre", usuario.getNomUsuario());
            String nomCargo = usuario.getCargo() != null ? usuario.getCargo().getNomCargo() : null;
	            // Redirigir según el cargo
	            if (nomCargo != null && nomCargo.equalsIgnoreCase("Administrador")) {
	                return "redirect:/paneladmin";
	            } else {
	                return "redirect:/panelUsuario";
	            }
	        } else {
	            model.addAttribute("error", "Correo o contraseña incorrectos");
	            return "admin/can/login";
	        }
	    } catch (Exception e) {
	        model.addAttribute("error", "Error en el sistema. Por favor, intente más tarde.");
	        System.out.println("Error en login: " + e.getMessage());
	        return "admin/can/login";
	    }
	}
	
	// Agregar método para logout
	@GetMapping("/logout")
	public String logout(HttpSession session) {
	    session.invalidate();
	    return "redirect:/login";
	}

	@GetMapping("/paneladmin")  
	public String paneladmin(Model model) {
	    return "admin/can/PanelAdmin";  // Sin barra inicial
	}
	
	@GetMapping("/panelUsuario")  
	public String panelUsuario(Model model) {
	    return "admin/can/PanelUsuario";  // Sin barra inicial
	}




}
