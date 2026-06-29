package service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Board;
import domain.PagingVO;
import repository.BoardDAO;
import repository.BoardDAOImpl;

public class BoardServiceImpl implements BoardService {

	private static final Logger log = LoggerFactory.getLogger(BoardServiceImpl.class);
	
	private BoardDAO bdao;
	
	public BoardServiceImpl() {
		bdao = new BoardDAOImpl();
	}
	
	@Override
	public int insert(Board board) {
		log.info(">>> insert BoardServiceImpl in");
		return bdao.insert(board);
	}

	@Override
	public List<Board> getList(PagingVO pagingVO) {
		log.info(">>> getList BoardServiceImpl in");
		return bdao.getList(pagingVO);
	}

	@Override
	public int getTotalCount(PagingVO pagingVO) {
		log.info(">>> getTotalCount BoardServiceImpl in");
		return bdao.getTotalCount(pagingVO);
	}

	@Override
	public Board getDetail(int bno) {
		log.info(">>> getDetail BoardServiceImpl in");
		return bdao.getDetail(bno);
	}

	@Override
	public int update(Board board) {
		log.info(">>> update BoardServiceImpl in");
		return bdao.update(board);
	}

	@Override
	public int delete(int bno) {
		log.info(">>> delete BoardServiceImpl in");
		return bdao.delete(bno);
	}
}
