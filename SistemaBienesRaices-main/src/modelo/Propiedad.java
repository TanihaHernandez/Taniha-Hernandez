package modelo;

    import java.time.LocalDate;
    import java.time.format.DateTimeFormatter;
    import java.time.format.DateTimeParseException;
    import java.time.format.ResolverStyle;
    import java.util.ArrayList;
    import java.util.List;

/**
 *
 * @author rocio
 */
public abstract class Propiedad implements ICalculable {

    private String codigo;
    private String inquilino;
    private String ubicacion;
    private double precioAlquiler;
    private LocalDate fechaContrato;
    private double cuotaMantenimiento;
    private List<Mantenimiento> mantenimientos;

    public Propiedad() {
        this.mantenimientos = new ArrayList<>();
    }

    public Propiedad(String codigo, String inquilino, String ubicacion,
                     double precioAlquiler, String fechaContrato, double cuotaMantenimiento) {
        
        this.mantenimientos = new ArrayList<>();
        
        setCodigo(codigo);
        setInquilino(inquilino);
        setUbicacion(ubicacion);
        setPrecioAlquiler(precioAlquiler);
        setFechaContrato(fechaContrato);
        setCuotaMantenimiento(cuotaMantenimiento);
    }

    //Metodo validar fecha
    public static LocalDate validarFecha(String textoFecha) {
        if (textoFecha == null || textoFecha.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha no puede estar vacía.");
        }
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        try {
            return LocalDate.parse(textoFecha.trim(), formato);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Formato de fecha inválido. Use dd/MM/uuuu.");
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
           if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código es obligatorio.");
    }
            this.codigo = codigo.trim();
    }

    public String getInquilino() {
        return inquilino;
    }

    public void setInquilino(String inquilino) {
        if (inquilino == null || inquilino.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del inquilino es obligatorio.");
    }
     this.inquilino = inquilino.trim();
    }
    
    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        if (ubicacion == null || ubicacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La ubicación es obligatoria.");
        }
        this.ubicacion = ubicacion.trim();
    }

    public double getPrecioAlquiler() {
        return precioAlquiler;
    }

    public void setPrecioAlquiler(double precioAlquiler) {
    if (precioAlquiler < 0) {
            throw new IllegalArgumentException("El precio de alquiler no puede ser negativo.");
        }
        this.precioAlquiler = precioAlquiler;
    }
    public LocalDate getFechaContrato() {
        return fechaContrato;
    }

    public void setFechaContrato(String fechaContrato) {
        this.fechaContrato = validarFecha(fechaContrato);
    }

    public double getCuotaMantenimiento() {
        return cuotaMantenimiento;
    }

    public void setCuotaMantenimiento(double cuotaMantenimiento) {
        this.cuotaMantenimiento = cuotaMantenimiento;
    }

    public List<Mantenimiento> getMantenimientos() {
         return new ArrayList<>(mantenimientos);
    }

    public void agregarMantenimiento(Mantenimiento mantenimiento) {
         if (mantenimiento == null) {
            throw new IllegalArgumentException(
                    "El mantenimiento no puede estar vacío.");
        }
        this.mantenimientos.add(mantenimiento);
    }

    public abstract String getTipoPropiedad();

    @Override
    public abstract double calcularTotal();
}