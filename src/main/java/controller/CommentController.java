package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Comment;
import service.CommentService;
import service.CommentServiceImpl;

@WebServlet("/cmt/*")
public class CommentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(CommentController.class);

	private CommentService csv;
	
    public CommentController() {
        csv = new CommentServiceImpl();
    }

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		String uri = request.getRequestURI();
		log.info(">>> comment uri >> {}", uri);
		
		String path = uri.substring(uri.lastIndexOf("/")+1);
		
		switch(path){
		case "post":
			try {
				BufferedReader br = request.getReader();

				JSONParser parser = new JSONParser();
				JSONObject jsonobj = (JSONObject)parser.parse(br);
				
				int bno = Integer.parseInt(jsonobj.get("bno").toString());
				String writer = jsonobj.get("writer").toString();
				String contents = jsonobj.get("contents").toString();
				
				Comment comment = new Comment();
				comment.setBno(bno);
				comment.setWriter(writer);
				comment.setContents(contents);
				
				int isOk = csv.insert(comment);
				log.info(">>> comment insert {}", (isOk > 0) ? "성공" : "실패");

				PrintWriter pw = response.getWriter();
				pw.print(isOk);
				
			} catch (Exception e) {
				e.printStackTrace();
			}break;
			
		case "list":
			try {
				int bno = Integer.parseInt(request.getParameter("bno"));
				
				List<Comment> list = csv.getList(bno);
				log.info(">>> list >> {}", list);

				JSONArray jsonArray = new JSONArray(); // [] => arrayList
				for(Comment c : list) {
					JSONObject obj = new JSONObject(); // {} map
					obj.put("cno", c.getCno());
					obj.put("bno", c.getBno());
					obj.put("writer", c.getWriter());
					obj.put("contents", c.getContents());
					obj.put("regdate", c.getRegdate());
					
					jsonArray.add(obj);
				}
				String jsonData = jsonArray.toJSONString();
				PrintWriter pw = response.getWriter();
				pw.print(jsonData);
				
			} catch (Exception e) {
				e.printStackTrace();
			}break;
			
		case "modify":
			try {
				BufferedReader br = request.getReader();
				JSONParser parser = new JSONParser();
				JSONObject jsonobj = (JSONObject)parser.parse(br);
				
				int cno = Integer.parseInt(jsonobj.get("cno").toString());
				String contents = jsonobj.get("contents").toString();
				
				Comment comment = new Comment();
				comment.setCno(cno);
				comment.setContents(contents);
				
				int isOk = csv.update(comment);
				
				log.info(">>> update {}", (isOk > 0) ? "성공" : "실패");
				PrintWriter pw = response.getWriter();
				pw.print(isOk);
				
			} catch (Exception e) {
				e.printStackTrace();
			}break;
				
		case "delete":
		    try {
		        BufferedReader br = request.getReader();
		        JSONParser parser = new JSONParser();
		        JSONObject jsonobj = (JSONObject)parser.parse(br);

		        int cno = Integer.parseInt(jsonobj.get("cno").toString());
//		        int bno = Integer.parseInt(request.getParameter("bno"));
		        
		        int isOk = csv.delete(cno);

		        log.info(">>> delete {}", (isOk > 0) ? "성공" : "실패");

		        PrintWriter pw = response.getWriter();
		        pw.print(isOk);

		    } catch (Exception e) {
		        e.printStackTrace();
		    }break;
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
