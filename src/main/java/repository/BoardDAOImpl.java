package repository;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Board;
import domain.PagingVO;
import orm.DatabaseBuilder;

public class BoardDAOImpl implements BoardDAO {
	private static final Logger log = LoggerFactory.getLogger(BoardDAOImpl.class);
	
	private SqlSession sql;
	
	public BoardDAOImpl() {
		new DatabaseBuilder();
		sql = DatabaseBuilder.getFactory().openSession();
	}

	@Override
	public int insert(Board board) {
		log.info(">>> insert BoardDAOImple in");
		int isOk = sql.insert("BoardMapper.insert", board);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public List<Board> getList(PagingVO pagingVO) {
		log.info(">>> getList BoardDAOImple in");
		return sql.selectList("BoardMapper.getList", pagingVO);
	}

	@Override
	public int getTotalCount(PagingVO pagingVO) {
		log.info(">>> getTotalCount BoardDAOImple in");
		return sql.selectOne("BoardMapper.getTotalCount", pagingVO);
	}

	@Override
	public Board getDetail(int bno) {
		log.info(">>> getDetail BoardDAOImple in");
		return sql.selectOne("BoardMapper.getDetail", bno);
	}

	@Override
	public int update(Board board) {
		log.info(">>> update BoardDAOImple in");
		int isOk = sql.update("BoardMapper.update", board);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public int delete(int bno) {
		log.info(">>> delete BoardDAOImple in");
		int isOk = sql.delete("BoardMapper.delete", bno);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}
}
