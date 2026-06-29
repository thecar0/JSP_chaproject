package service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.User;
import repository.UserDAO;
import repository.UserDAOImpl;

public class UserServiceImpl implements UserService {
	
	private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

	private UserDAO udao;
	
	public UserServiceImpl() {
		udao = new UserDAOImpl();
	}

	@Override
	public int insert(User user) {
		log.info(">>> insert UserServiceImpl in");
		return udao.insert(user);
	}

	@Override
	public User getUser(User user) {
		log.info(">>> getUser UserServiceImpl in");
		return udao.getUser(user);
	}

	@Override
	public int lastLoginUpdate(String id) {
		log.info(">>> lastLoginUpdate UserServiceImpl in");
		return udao.lastLoginUpdate(id);
	}

	@Override
	public int updateUser(User user) {
		log.info(">>> updateUser UserServiceImpl in");
		return udao.updateUser(user);
	}

	@Override
	public int deleteUser(String id) {
		log.info(">>> deleteUser UserServiceImpl in");
		return udao.deleteUser(id);
	}

	@Override
	public boolean idCheck(String id) {
		return udao.idCheck(id) > 0;
	}
}
