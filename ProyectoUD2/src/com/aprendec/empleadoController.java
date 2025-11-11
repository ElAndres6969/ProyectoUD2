package com.aprendec;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/ProyectoUD2"})
public class EmpleadoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public EmpleadoController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");
        if (opcion == null) {
            // Si no hay parámetro, redirige al index.jsp
            RequestDispatcher rd = request.getRequestDispatcher("/index.jsp");
            rd.forward(request, response);
            return;
        }

        if (opcion.equals("crear")) {
            RequestDispatcher rd = request.getRequestDispatcher("/views/crear.jsp");
            rd.forward(request, response);

        } else if (opcion.equals("listar")) {
            EmpleadoDAO empleadoDAO = new EmpleadoDAO();
            List<Empleado> lista = new ArrayList<>();

            try {
                lista = empleadoDAO.obtenerEmpleados();
                request.setAttribute("lista", lista);
                RequestDispatcher rd = request.getRequestDispatcher("/views/listar.jsp");
                rd.forward(request, response);
            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else if (opcion.equals("editar")) {
            String dni = request.getParameter("dni");
            EmpleadoDAO empleadoDAO = new EmpleadoDAO();
            try {
                Empleado e = empleadoDAO.obtenerEmpleado(dni);
                request.setAttribute("empleado", e);
                RequestDispatcher rd = request.getRequestDispatcher("/views/editar.jsp");
                rd.forward(request, response);
            } catch (SQLException e1) {
                e1.printStackTrace();
            }

        } else if (opcion.equals("eliminar")) {
            String dni = request.getParameter("dni");
            EmpleadoDAO empleadoDAO = new EmpleadoDAO();
            try {
                empleadoDAO.eliminar(dni);
                System.out.println("Registro eliminado satisfactoriamente...");
                RequestDispatcher rd = request.getRequestDispatcher("/index.jsp");
                rd.forward(request, response);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");

        if (opcion.equals("guardar")) {
            Empleado empleado = new Empleado();
            EmpleadoDAO empleadoDAO = new EmpleadoDAO();

            empleado.setDni(request.getParameter("dni"));
            empleado.setNombre(request.getParameter("nombre"));
            empleado.setSexo(request.getParameter("sexo"));
            empleado.setCategoria(Integer.parseInt(request.getParameter("categoria")));
            empleado.setAnios(Double.parseDouble(request.getParameter("anios")));

            try {
                empleadoDAO.guardar(empleado);
                RequestDispatcher rd = request.getRequestDispatcher("/index.jsp");
                rd.forward(request, response);
            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else if (opcion.equals("editar")) {
            Empleado empleado = new Empleado();
            EmpleadoDAO empleadoDAO = new EmpleadoDAO();

            empleado.setDni(request.getParameter("dni"));
            empleado.setNombre(request.getParameter("nombre"));
            empleado.setSexo(request.getParameter("sexo"));
            empleado.setCategoria(Integer.parseInt(request.getParameter("categoria")));
            empleado.setAnios(Double.parseDouble(request.getParameter("anios")));

            try {
                empleadoDAO.editar(empleado);
                RequestDispatcher rd = request.getRequestDispatcher("/index.jsp");
                rd.forward(request, response);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
