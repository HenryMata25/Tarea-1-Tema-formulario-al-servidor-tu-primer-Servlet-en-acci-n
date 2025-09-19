/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pack.servlet.app;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Henry
 */
@WebServlet(name = "FormularioServlet", urlPatterns = {"/FormularioServlet"})
public class FormularioServlet extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
            // Leer los parámetros del formulario
            String nombre = request.getParameter("nombre");
            String edadStr = request.getParameter("edad");
            String email = request.getParameter("email");
            
            // Validar que los datos no sean nulos
            if (nombre == null || edadStr == null || email == null) {
                mostrarError(out, "Error: Faltan datos en el formulario");
                return;
            }
            
            // Convertir la edad a entero y validar
            int edad;
            try {
                edad = Integer.parseInt(edadStr);
                if (edad <= 0 || edad > 120) {
                    mostrarError(out, "Error: La edad debe estar entre 1 y 120 años");
                    return;
                }
            } catch (NumberFormatException e) {
                mostrarError(out, "Error: La edad debe ser un número válido");
                return;
            }
            
            // Validar datos usando la clase Procesador
            if (!Procesador.validarDatos(nombre, email)) {
                mostrarError(out, "Error: Datos inválidos. Verifica el nombre y el email");
                return;
            }
            
            // Procesar los datos usando método propio y clase Procesador
            String mensajeProcesado = procesarDatosFormulario(nombre, edad, email);
            
            // Generar la respuesta HTML
            generarRespuestaHTML(out, mensajeProcesado);
        }
    }
    
   
    private String procesarDatosFormulario(String nombre, int edad, String email) {
        // Llamar al método de la clase Procesador
        return Procesador.procesarDatos(nombre, edad, email);
    }
    
    
    private void generarRespuestaHTML(PrintWriter out, String contenido) {
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Resultado del Formulario</title>");
        out.println("<meta charset='UTF-8'>");
        out.println("</head>");
        out.println("<body>");
        
        out.println("<h1>Resultado del Procesamiento</h1>");
        out.println("<p>Los datos han sido procesados correctamente</p>");
        
        // Insertar el contenido procesado
        out.println(contenido);
        
        out.println("<br><br>");
        out.println("<a href='javascript:history.back()'>Volver al Formulario</a>");
        
        out.println("</body>");
        out.println("</html>");
    }
    
  
    private void mostrarError(PrintWriter out, String mensaje) {
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Error en el Formulario</title>");
        out.println("<meta charset='UTF-8'>");
        out.println("</head>");
        out.println("<body>");
        
        out.println("<h2>Error en el Procesamiento</h2>");
        out.println("<p>" + mensaje + "</p>");
        out.println("<br>");
        out.println("<a href='javascript:history.back()'>Volver e Intentar de Nuevo</a>");
        
        out.println("</body>");
        out.println("</html>");
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet FormularioServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Formulario Servlet</h1>");
            out.println("<p>Accede al formulario para enviar datos:</p>");
            out.println("<a href='formulario.html'>Ir al Formulario</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Servlet que procesa datos de formulario HTML";
    }// </editor-fold>

}