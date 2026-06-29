package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.User;
import service.UserService;
import service.UserServiceImpl;

@WebServlet("/user/*")
public class UserController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(UserController.class);
	private RequestDispatcher rdp;
	private String destPage;
	private UserService usv;
    
	public UserController() {
		usv = new UserServiceImpl();
    }

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		String uri = request.getRequestURI();
		log.info(">>> uri >> {}", uri);
		
		String path = uri.substring(uri.lastIndexOf("/")+1);
		log.info(">>> user path >> {}", path);
		
		switch(path) {
		
		// 회원가입 (register page)
		case "register" :
			destPage = "/member/register.jsp";
			rdpForward(request,response);
			break;
		
		case "insert" :
			try {
				String id = request.getParameter("id");
				String pw = request.getParameter("pw");
				String email = request.getParameter("email");
				String phone = request.getParameter("phone");
				
				User user = new User();
				user.setId(id);
				user.setPw(pw);
				user.setEmail(email);
				user.setPhone(phone);
				
				int isOk = usv.insert(user);
				log.info(">>> user_insert {}", (isOk > 0) ? "성공" : "실패");
				
				
				destPage="/";
				response.sendRedirect(destPage);
				
			} catch (Exception e) {
				e.printStackTrace();
			}break;
			
		case "idCheck":{
			String id = request.getParameter("id");
			log.info(">>> id >> {}",id);
			boolean isExist = usv.idCheck(id);
			log.info(">>> isExist >> {}",isExist);
			if (isExist) {
				response.getWriter().write("DUPLICATE");
			} else {
				response.getWriter().write("OK");
			}
			return;		
		}
		
		// 로그인 (login page)
		case "loginpage" :
			log.info("loginpage in >>>>>>>>");
			
			destPage = "/member/login.jsp";
			rdpForward(request,response);
			break;
		
		case "login" : 
			try {
				String id = request.getParameter("id");
				String pw = request.getParameter("pw");
				
				User loginUser = usv.getUser(new User(id,pw));
				
				if(loginUser != null) {
					HttpSession ses = request.getSession();
					ses.setAttribute("ses", loginUser);
					
					ses.setMaxInactiveInterval(60*15); // 15분
					
					destPage="/";
					response.sendRedirect(destPage);
				}else {
					destPage = "/?login_msg=fail";
					response.sendRedirect(destPage);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}break;
			
		case "logout" :
			try {
				HttpSession ses = request.getSession();
				
				User loginUser = (User)ses.getAttribute("ses");
				
				int isOk = usv.lastLoginUpdate(loginUser.getId());
				
				ses.removeAttribute("ses");
				ses.invalidate();
				
				destPage = "/";
				response.sendRedirect(destPage);
			} catch (Exception e) {
				e.printStackTrace();
			}break;
			
		
		// 정보수정 (modify page)
		case "modify" :
			destPage = "/member/modify.jsp";
			rdpForward(request,response);
			break;
			
		case "reset" :
			destPage = "/";
			response.sendRedirect(destPage);			
			break;
			
		case "updateUser" : 
			try {
				String id = request.getParameter("id");
				String pw = request.getParameter("pw");
				String email = request.getParameter("email");
				String phone = request.getParameter("phone");
							
				User user = new User();
				user.setId(id);
				
				if (pw == null || pw.trim().isEmpty()) {
				    user.setPw(null);
				} else {
				    user.setPw(pw);
				}
				
				user.setEmail(email);
				user.setPhone(phone);
							
				int isOk = usv.updateUser(user);							
				log.info(">>> updateUser {}", (isOk > 0) ? "성공" : "실패");
							
				destPage="/";
				response.sendRedirect(destPage);
			} catch (Exception e) {
				e.printStackTrace();
			}break;
		
		case "deleteUser" :
			try {
				HttpSession ses = request.getSession(false);

		        if (ses == null || ses.getAttribute("ses") == null) {
		            response.sendRedirect("/loginpage");
		            return;
		        }

		        User loginUser = (User) ses.getAttribute("ses");

		        int isOk = usv.deleteUser(loginUser.getId());
		        log.info(">>> delete {}", (isOk > 0) ? "성공" : "실패");
		        
				if(isOk >0) {
					ses.removeAttribute("ses");
					ses.invalidate();
					destPage= "/?delete_msg=ok";
					response.sendRedirect(destPage);
				}else {
					destPage = "/member/modify?delete_msg=fail";
					response.sendRedirect(destPage);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}break;
		}
	}
	
	private void rdpForward(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		rdp = request.getRequestDispatcher(destPage);
		rdp.forward(request, response);
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		service(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		service(request, response);
	}

}
