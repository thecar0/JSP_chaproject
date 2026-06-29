package handler;

import domain.PagingVO;
import lombok.Getter;
import lombok.ToString;

@ToString
@Getter
public class PagingHandler {
	private int startPage; 
	private int endPage; 
	private boolean prev;  
	private boolean next;
	private int realEndPage; 

	private PagingVO pagingVO;
	private int totalCount;
	
	public PagingHandler(PagingVO pagingVO, int totalCount) {
		this.pagingVO = pagingVO;
		this.totalCount = totalCount;
		
		this.endPage = (int)Math.ceil((double)pagingVO.getPageNo() / 10)*10;
		this.startPage = this.endPage - 9;
		
		this.realEndPage = (int)Math.ceil((double)totalCount / pagingVO.getQty());

		if(this.realEndPage < this.endPage) {
			this.endPage = this.realEndPage;
		}

		this.prev = this.startPage > 1; // startPage 1 11 21 ...
		this.next = this.endPage < this.realEndPage;
	}
}
