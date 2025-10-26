package com.twg.spring.mydiary.Business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.twg.spring.mydiary.Dao.UserInterface;
import com.twg.spring.mydiary.entities.User;

@Component

public class UserInterfaceBusinessImp implements UserBusinessInterface {

	@Autowired
	private UserInterface userInterface;
	
	public UserInterface getUserInterface() {
		return userInterface;
	}

	public void setUserInterface(UserInterface userInterface) {
		this.userInterface = userInterface;
	}

	@Override
	public void save(User user) {
		// TODO Auto-generated method stub
		userInterface.save(user);

	}

	@Override
	public void update(User user) {
		// TODO Auto-generated method stub
		userInterface.update(user);

	}

	@Override
	public void delete(User user) {
		// TODO Auto-generated method stub
		userInterface.delete(user);

	}

	@Override
	public User findById(int id) {
		// TODO Auto-generated method stub
		return userInterface.findById(id);
	}

	@Override
	public List<User> findAll() {
		// TODO Auto-generated method stub
		return userInterface.findAll();
	}

	public User findByUsername(String username) {
		// TODO Auto-generated method stub
		return userInterface.findByUsername(username);
	}

}
