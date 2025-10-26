package com.twg.spring.mydiary.Dao;

import java.util.List;

import org.hibernate.Hibernate;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.twg.spring.mydiary.entities.Entry;

@Component
public class EntryDaoInterfaceImp implements EntryDaoInterface {

	@Autowired
	private HibernateTemplate hibernateTemplate;
	@Override
	@Transactional(readOnly = false)
	public void save(Entry entry) {
		// TODO Auto-generated method stub
		hibernateTemplate.save(entry);

	}

	@Override
	@Transactional(readOnly = false)
	public void update(Entry entry) {
		// TODO Auto-generated method stub
		hibernateTemplate.update(entry);

	}

	@Override
	@Transactional(readOnly = false)
	public void delete(Entry entry) {
		// TODO Auto-generated method stub
		hibernateTemplate.delete(entry);

	}

	@Override
	public Entry findById(int id) {
		// TODO Auto-generated method stub
		return hibernateTemplate.get(Entry.class, id);
	}

	@Override
	public List<Entry> findAll() {
		// TODO Auto-generated method stub
		return hibernateTemplate.loadAll(Entry.class);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Entry> findByUserid(int id) {
		// TODO Auto-generated method stub
		DetachedCriteria criteria=DetachedCriteria.forClass(Entry.class);
		criteria.add(Restrictions.eq("userid", id));
		List<Entry> entries=(List<Entry>)hibernateTemplate.findByCriteria(criteria);
		return entries;
	}

}
