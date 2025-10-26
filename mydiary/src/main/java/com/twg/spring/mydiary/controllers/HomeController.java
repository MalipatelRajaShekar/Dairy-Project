package com.twg.spring.mydiary.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.twg.spring.mydiary.Business.EntryBusinessInterface;
import com.twg.spring.mydiary.Business.UserBusinessInterface;
import com.twg.spring.mydiary.entities.Entry;
import com.twg.spring.mydiary.entities.User;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	private static final String entry = null;

	@Autowired
	private UserBusinessInterface userBusinessInterface;
	
	@Autowired
	HttpSession session;
	
	@RequestMapping("/home")
	public ModelAndView homepage() {
		
		ModelAndView model=new ModelAndView("loginpage");
		return model;
	}
	@RequestMapping("/register")
	public ModelAndView Registerpage() {
		
		ModelAndView model=new ModelAndView("registerpage");
		return model;
	}
	@RequestMapping("/signout")
	public ModelAndView signout() {
		
		ModelAndView model=new ModelAndView("loginpage");
		session.invalidate();
		return model;
	}
	
	@RequestMapping(value="/saveuser",method = RequestMethod.POST)
	public ModelAndView saveuser(@ModelAttribute("user") User user) {
		ModelAndView model=new ModelAndView("registersuccess");
		userBusinessInterface.save(user);
		return model;
		
	}
	
	@Autowired
	private EntryBusinessInterface entryBusinessInterface;
	
	@RequestMapping(value="/authenticate",method = RequestMethod.POST)
	public ModelAndView authenticateuser(@ModelAttribute("user") User user) {
		ModelAndView model=new ModelAndView("loginpage");
		User user1 = userBusinessInterface.findByUsername(user.getUsername());
		if(user1!=null && user.getPassword().equals(user1.getPassword())) {
			 System.out.println("Login successful!");
			model.setViewName("userhomepage");
			model.addObject("user", user1);
			session.setAttribute("user", user1);
			List<Entry> entries=null;
			try {
				entries=entryBusinessInterface.findByUserid(user1.getId());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			model.addObject("entrieslist", entries);
		}
		return model;
		
	}
	
	@RequestMapping("/addentry")
	public ModelAndView addEntry() {
		ModelAndView model=new ModelAndView("addentryform");
		return model;
		
	}
	
	@RequestMapping(value="/saveentry", method = RequestMethod.POST)
	public ModelAndView saveEntry(@ModelAttribute("entry") Entry entry) {
	    ModelAndView model = new ModelAndView("userhomepage");

	    // Get current logged-in user from session
	    User user1 = (User) session.getAttribute("user");

	    // Set the user for this entry
	    entry.setId(user1.getId());  // if using int userid
	    // OR
	    // entry.setUser(user1);          // if using @ManyToOne User user

	    // Save the entry
	    entryBusinessInterface.save(entry);

	    // Reload updated list of entries for this user
	    List<Entry> entries = null;
	    try {
	        entries = entryBusinessInterface.findByUserid(user1.getId());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    model.addObject("user", user1);
	    model.addObject("entrieslist", entries);

	    return model;
	}
	
	@RequestMapping(value="/viewentry")
	public ModelAndView viewEntry(@RequestParam("id") int id) {
		
		ModelAndView model = new ModelAndView("displayentry");
		 Entry entry=entryBusinessInterface.findById(id);
		 model.addObject("entry", entry);
		return model;
		
		
	}
	
	@RequestMapping(value="/updateentry")
	public ModelAndView updateEntry(@RequestParam("id") int id) {
		
		ModelAndView model = new ModelAndView("displayupdateentry");
		 Entry entry=entryBusinessInterface.findById(id);
		 model.addObject("entry", entry);
		    User user1 = (User) session.getAttribute("user");
		    if(user1==null) {
		    	model.setViewName("loginpage");
		    }
		return model;
		
		
	}

	@RequestMapping(value="/deleteentry")
	public ModelAndView deleteEntry(@RequestParam("id") int id) {
		
		ModelAndView model = new ModelAndView("userhomepage");
		 Entry entry=entryBusinessInterface.findById(id);
		 entryBusinessInterface.delete(entry);
		 User user1 = (User) session.getAttribute("user");
		 List<Entry> entries=null;
			try {
				entries=entryBusinessInterface.findByUserid(user1.getId());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			model.addObject("entrieslist", entries);
		return model;
		
		
	}
	@RequestMapping("/userhome")
	public ModelAndView userhomepage() {
		
		ModelAndView model=new ModelAndView("userhomepage");
		 User user1 = (User) session.getAttribute("user");
		List<Entry> entries=null;
		try {
			entries=entryBusinessInterface.findByUserid(user1.getId());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		model.addObject("entrieslist", entries);
		 return model;
	}
	@RequestMapping(value="/processentryupdate")
	public ModelAndView processentryupdate(@ModelAttribute("entry") Entry entry) {
	    ModelAndView model = new ModelAndView("userhomepage");

	    // Get current logged-in user from session
	    User user1 = (User) session.getAttribute("user");

	    // Set the user for this entry
	    entry.setId(user1.getId());  // if using int userid
	    // OR
	    // entry.setUser(user1);          // if using @ManyToOne User user

	    // Save the entry
	    entryBusinessInterface.update(entry);

	    // Reload updated list of entries for this user
	    List<Entry> entries = null;
	    try {
	        entries = entryBusinessInterface.findByUserid(user1.getId());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    model.addObject("user", user1);
	    model.addObject("entrieslist", entries);

	    return model;
	}
	
	


	public UserBusinessInterface getUserBusinessInterface() {
		return userBusinessInterface;
	}
	public void setUserBusinessInterface(UserBusinessInterface userBusinessInterface) {
		this.userBusinessInterface = userBusinessInterface;
	}
	public EntryBusinessInterface getEntryBusinessInterface() {
		return entryBusinessInterface;
	}
	public void setEntryBusinessInterface(EntryBusinessInterface entryBusinessInterface) {
		this.entryBusinessInterface = entryBusinessInterface;
	}

}
