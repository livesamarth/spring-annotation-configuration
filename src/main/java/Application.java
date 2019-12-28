import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.jfs.service.CustomerService;
import com.jfs.service.CustomerServiceImpl;

public class Application {

	public static void main(String[] args) {
		ApplicationContext ac = new ClassPathXmlApplicationContext("applicationContext.xml");
		CustomerService service = ac.getBean("customerService", CustomerService.class);	
		System.out.println(service.findAll().get(0).getFirstName());
	}

}
