package domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Setter
@Getter
public class PagingVO {
	private int pageNo;
	private int qty;

	private String type;
	private String keyword;
	
	private String writer;
	
	public PagingVO() {
		this.pageNo = 1;
		this.qty = 10;
	}
	
	public PagingVO(int pageNo, int qty, String type, String keyword) {
		this.pageNo = pageNo;
		this.qty = qty;
		this.type = type;
		this.keyword = keyword;
	}
	
	public PagingVO(int pageNo, int qty, String type, String keyword, String writer) {
		this.pageNo = pageNo;
		this.qty = qty;
		this.type = type;
		this.keyword = keyword;
		this.writer = writer;
	}

	public int getPageIndex() {
		return (this.pageNo - 1) * this.qty;
	}
	
	public String[] getTypeToArray() {
		return this.type == null? new String[] {}: this.type.split("");
	}
}
