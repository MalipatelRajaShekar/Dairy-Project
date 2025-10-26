package com.twg.spring.mydiary.Business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.twg.spring.mydiary.Dao.EntryDaoInterface;
import com.twg.spring.mydiary.entities.Entry;

@Component
public class EntryBusinessInterfaceImp implements EntryBusinessInterface {
    @Autowired
	private EntryDaoInterface entryDaoInterface;
	@Override
	public void save(Entry entry) {
		// TODO Auto-generated method stub
		entryDaoInterface.save(entry);

	}

	@Override
	public void update(Entry entry) {
		// TODO Auto-generated method stub
		entryDaoInterface.update(entry);

	}

	@Override
	public void delete(Entry entry) {
		// TODO Auto-generated method stub
		entryDaoInterface.delete(entry);

	}

	@Override
	public Entry findById(int id) {
		// TODO Auto-generated method stub
		return entryDaoInterface.findById(id);
	}

	@Override
	public List<Entry> findAll() {
		// TODO Auto-generated method stub
		return entryDaoInterface.findAll();
	}

	@Override
	public List<Entry> findByUserid(int id) {
		// TODO Auto-generated method stub
		return entryDaoInterface.findByUserid(id);
	}

}
