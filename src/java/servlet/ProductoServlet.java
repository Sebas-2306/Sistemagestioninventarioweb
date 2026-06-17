package servlet;

import dao.ProductoDAO;
import modelo.Producto;
import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/producto")
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("lista.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String nombre   = request.getParameter("nombre");
            int cantidad    = Integer.parseInt(request.getParameter("cantidad"));
            double precio   = Double.parseDouble(request.getParameter("precio"));

            new ProductoDAO().insertar(new Producto(nombre, cantidad, precio));
            response.sendRedirect("success.jsp");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
