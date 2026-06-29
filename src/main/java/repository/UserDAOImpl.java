package repository;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.User;
import orm.DatabaseBuilder;

public class UserDAOImpl implements UserDAO {
	private static final Logger log = LoggerFactory.getLogger(UserDAOImpl.class);
	
	private SqlSession sql;
	
	public UserDAOImpl() {
		new DatabaseBuilder();
		sql = DatabaseBuilder.getFactory().openSession();
	}
	
	@Override
	public int insert(User user) {
		log.info(">>> insert UserDAOImple in");
		int isOk = sql.insert("UserMapper.insert", user);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public User getUser(User user) {
		log.info(">>> getUser UserDAOImple in");
		return sql.selectOne("UserMapper.login",user);
	}

	@Override
	public int lastLoginUpdate(String id) {
		log.info(">>> lastLoginUpdate UserDAOImple in");
		int isOk = sql.insert("UserMapper.lastLogin", id);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public int updateUser(User user) {
		log.info(">>> updateUser UserDAOImple in");
		int isOk = sql.insert("UserMapper.updateUser", user);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public int deleteUser(String id) {
		log.info(">>> deleteUser UserDAOImple in");
		int isOk = sql.insert("UserMapper.deleteUser", id);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public int idCheck(String id) {
		log.info(">>> idCheck UserDAOImple in");
		return sql.selectOne("UserMapper.idCheck", id);
	}
}
