package service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Comment;
import repository.CommentDAO;
import repository.CommentDAOImpl;

public class CommentServiceImpl implements CommentService {
	private static final Logger log = LoggerFactory.getLogger(CommentServiceImpl.class);

	private CommentDAO cdao;
	
	public CommentServiceImpl() {
		cdao = new CommentDAOImpl();
	}

	@Override
	public int insert(Comment comment) {
		log.info(">>> insert CommentServiceImpl in");
		return cdao.insert(comment);
	}

	@Override
	public List<Comment> getList(int bno) {
		log.info(">>> getList CommentServiceImpl in");
		return cdao.getList(bno);
	}

	@Override
	public int update(Comment comment) {
		log.info(">>> update CommentServiceImpl in");
		return cdao.update(comment);
	}

	@Override
	public int delete(int cno) {
		log.info(">>> delete CommentServiceImpl in");
		return cdao.delete(cno);
	}

}
