package repository;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Comment;
import orm.DatabaseBuilder;


public class CommentDAOImpl implements CommentDAO {
	private static final Logger log = LoggerFactory.getLogger(CommentDAOImpl.class);
	
	private SqlSession sql;
	
	public CommentDAOImpl() {
		new DatabaseBuilder();
		sql = DatabaseBuilder.getFactory().openSession();
	}

	@Override
	public int insert(Comment comment) {
		log.info(">>> insert CommentDAOImple in");
		int isOk = sql.insert("CommentMapper.post", comment);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public List<Comment> getList(int bno) {
		log.info(">>> getList CommentDAOImple in");
		return sql.selectList("CommentMapper.list", bno);
	}

	@Override
	public int update(Comment comment) {
		log.info(">>> update CommentDAOImple in");
		int isOk = sql.update("CommentMapper.update", comment);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public int delete(int cno) {
		log.info(">>> delete CommentDAOImple in");
		return sql.delete("CommentMapper.delete",cno);
	}
}
