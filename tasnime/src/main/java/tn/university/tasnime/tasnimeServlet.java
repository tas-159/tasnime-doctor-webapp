package tn.university.tasnime;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;   // ← ADD THIS
import myBeans.doctor; 

/**
 * Servlet implementation class tasnimeServlet
 */
@WebServlet("/tasnimeServlet")
public class tasnimeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public tasnimeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    		throws ServletException, IOException {
    	doctor doctor = new doctor();
    	doctor.setName("Bachir");
    	doctor.setSurname("Toujani");
    	doctor.setActif(false);
    		// Put the doctor object inside the request so that the JSP page can use it
    	request.setAttribute("doctor", doctor);
    		// Prepare the transfer to doctorInfo.jsp
    	RequestDispatcher dispatcher = request.getRequestDispatcher("doctorInfo.jsp");
    		// Send the request and the response to the JSP page to display the result
    	dispatcher.forward(request, response);
    		}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
