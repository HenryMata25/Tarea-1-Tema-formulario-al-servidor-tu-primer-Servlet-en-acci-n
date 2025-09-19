package pack.servlet.app;

/**
 * Clase utilitaria para procesar datos del formulario
 * @author Henry
 */
public class Procesador {
    

    public static String procesarDatos(String nombre, int edad, String email) {
        StringBuilder mensaje = new StringBuilder();
        
        // Personalizar saludo según la edad
        String saludo = obtenerSaludoSegunEdad(edad);
        
        mensaje.append("<h2>Datos Procesados Exitosamente</h2>");
        
        mensaje.append("<p>").append(saludo).append(" <strong>").append(nombre).append("</strong>!</p>");
        
        mensaje.append("<h3>Información Registrada:</h3>");
        mensaje.append("<p><strong>Nombre:</strong> ").append(nombre).append("</p>");
        mensaje.append("<p><strong>Edad:</strong> ").append(edad).append(" años</p>");
        mensaje.append("<p><strong>Email:</strong> ").append(email).append("</p>");
        
        // Agregar mensaje adicional según la edad
        mensaje.append(obtenerMensajePersonalizado(edad));
        
        mensaje.append("<p><em>Gracias por utilizar nuestro sistema de registro.</em></p>");
        
        return mensaje.toString();
    }
    
    private static String obtenerSaludoSegunEdad(int edad) {
        if (edad < 18) {
            return "¡Hola joven";
        } else if (edad < 30) {
            return "¡Hola";
        } else if (edad < 60) {
            return "¡Saludos";
        } else {
            return "¡Mis respetos";
        }
    }
    
   
    private static String obtenerMensajePersonalizado(int edad) {
        String mensaje = "<p><strong>Mensaje personalizado:</strong> ";
        
        if (edad < 18) {
            mensaje += "Que bueno verte por aquí! Tienes toda una vida por delante para aprender y crecer.";
        } else if (edad < 25) {
            mensaje += "Excelente edad para nuevas aventuras! Es momento de explorar todas las posibilidades.";
        } else if (edad < 40) {
            mensaje += "En la mejor etapa de tu vida! Experiencia y energía van de la mano.";
        } else if (edad < 60) {
            mensaje += "La sabiduría que tienes es invaluable! Tu experiencia puede inspirar a muchos.";
        } else {
            mensaje += "Un honor tenerte aquí! Tu experiencia de vida es un tesoro para todos nosotros.";
        }
        
        mensaje += "</p>";
        return mensaje;
    }
   
    public static boolean validarDatos(String nombre, String email) {
        return nombre != null && !nombre.trim().isEmpty() && 
               email != null && !email.trim().isEmpty() && email.contains("@");
    }
}