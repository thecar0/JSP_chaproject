package controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Board;
import domain.PagingVO;
import domain.User;
import handler.FileRemoveHandler;
import handler.PagingHandler;
import net.coobird.thumbnailator.Thumbnails;
import service.BoardService;
import service.BoardServiceImpl;

@WebServlet("/brd/*")
public class BoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(UserController.class);
	private RequestDispatcher rdp;
	private String destPage;
	private BoardService bsv;
       
    public BoardController() {
    	bsv = new BoardServiceImpl();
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
		
		// 글쓰기 (register page)
		case "register" : 
			destPage = "/board/register.jsp";
			rdpForward(request,response);
			break;
			
		case "insert" : 
			try {
				String savePath = getServletContext().getRealPath("/_fileUpload");
				
				File fileDir = new File(savePath);
				
				DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
				fileItemFactory.setRepository(fileDir);
				fileItemFactory.setSizeThreshold(1024*1024*3);
				
				Board board = new Board();
				
				ServletFileUpload fileupload = new ServletFileUpload(fileItemFactory);
				
				List<FileItem> fileItem = fileupload.parseRequest(request);

				for(FileItem item : fileItem) {
					switch(item.getFieldName()) {
					case "title" :
						String title = item.getString("utf-8");
						board.setTitle(title);
						break;
						
					case "writer" :
						board.setWriter(item.getString("utf-8"));
						break;
						
					case "contents" :
						board.setContents(item.getString("utf-8"));
						break;
						
					case "imagefile" :
						if(item.getSize() > 0) {
							String fileName = item.getName();
							
							fileName = System.currentTimeMillis()+"_"+fileName;
							
							File uploadFile = new File(fileDir + File.separator + fileName);
							
							try {
								item.write(uploadFile);
								board.setImagefile(fileName);
								
								Thumbnails.of(uploadFile).size(80, 80).toFile(new File(fileDir + File.separator +"th_"+ fileName));
								
							} catch (Exception e) {
								log.info(">>> file upload on disk error");
								e.printStackTrace();
							}
						}break;
					}
				}
				
				int isOk = bsv.insert(board);		
				log.info(">>> insert {}", (isOk > 0) ? "성공" : "실패");	
				
				destPage="list";
				response.sendRedirect(destPage);
			
			} catch (Exception e) {
				e.printStackTrace();
			}break;
			
		// 게시글 (list page)
		case "list" : 
			try {
				PagingVO pagingVO = new PagingVO();
				
				if(request.getParameter("pageNo") != null) {	
					int pageNo = Integer.parseInt(request.getParameter("pageNo"));
					int qty = Integer.parseInt(request.getParameter("qty"));
					String type = request.getParameter("type");
					String keyword = request.getParameter("keyword");
					
					pagingVO = new PagingVO(pageNo, qty, type, keyword);
				}
					
					String my = request.getParameter("my");
		            HttpSession session = request.getSession();
		            User ses = (User) session.getAttribute("ses");

		            if ("true".equals(my) && ses != null) {
		                pagingVO.setWriter(ses.getId());
		            }
					
					List<Board> list = bsv.getList(pagingVO);
					int totalCount = bsv.getTotalCount(pagingVO);
					
					PagingHandler ph = new PagingHandler(pagingVO, totalCount);
					
					request.setAttribute("list", list);
					request.setAttribute("ph", ph);
					
					destPage="/board/list.jsp";
					rdpForward(request,response);
					
			} catch (Exception e) {
				e.printStackTrace();
			}break;
			
		// 상세 페이지 (detail page)
		case "detail" : case "modify" : 
			try {
				int bno = Integer.parseInt(request.getParameter("bno"));
				
				Board board = bsv.getDetail(bno);
				
				request.setAttribute("board", board);
				
				destPage="/board/"+path+".jsp";
				rdpForward(request,response);
				
			} catch (Exception e) {
				e.printStackTrace();
			}break;
			
		case "update" : 
			try {
				String savePath = getServletContext().getRealPath("/_fileUpload");
				File fileDir = new File(savePath);
				int size = 1024*1024*3;
				
				DiskFileItemFactory fileItemFactory = new DiskFileItemFactory(size, fileDir);
				
				Board board = new Board();
				
				ServletFileUpload fileupload = new ServletFileUpload(fileItemFactory);
				
				List<FileItem> itemList = fileupload.parseRequest(request);
				
				String old_file = null;
				
				for(FileItem item : itemList){
					switch(item.getFieldName()) {
						case "bno" : 
							board.setBno(Integer.parseInt(item.getString("utf-8")));
							break;
						case "title" : 
							board.setTitle(item.getString("utf-8"));
							break;
						case "contents" : 
							board.setContents(item.getString("utf-8"));
							break;
						case "imagefile" : 
							old_file = item.getString("utf-8");
							break;
						case "newfile" :
							if(item.getSize() > 0) {
								if(old_file != null) {
									FileRemoveHandler fh = new FileRemoveHandler();
									boolean isDel = fh.deleteFile(savePath, old_file);
								}
								String fileName = System.currentTimeMillis()+"_"+item.getName();
								File uploadFile = new File(fileDir+File.separator+fileName);
								try {
									item.write(uploadFile);
									board.setImagefile(fileName);
									
									Thumbnails.of(uploadFile).size(80, 80).toFile(new File(fileDir + File.separator +"th_"+ fileName));
									
								} catch (Exception e) {
									log.info(">>> file upload update error");
									e.printStackTrace();
								}
							}else {
								board.setImagefile(old_file);
							}break;
					}
				}
				int isOk = bsv.update(board);
				log.info(">>> update {}", (isOk > 0) ? "성공" : "실패");
				
				destPage = "detail?bno="+board.getBno();
				response.sendRedirect(destPage);
				
			} catch (Exception e) {
				e.printStackTrace();
			}break;
			
		case "delete":
		    try {
		        int bno = Integer.parseInt(request.getParameter("bno"));
		        int isOk = bsv.delete(bno);

		        if (isOk > 0) {
		            response.sendRedirect("list");
		            return;
		        } else {
		            request.setAttribute("msg", "delete_fail");
		            destPage = "/board/detail.jsp";
		            rdpForward(request, response);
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
