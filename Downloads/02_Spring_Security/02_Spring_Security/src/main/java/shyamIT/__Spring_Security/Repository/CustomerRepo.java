package shyamIT.__Spring_Security.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
//import Module.Customer;
import org.springframework.stereotype.Repository;
import shyamIT.__Spring_Security.Module.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer,Integer> {

    public Customer findByEmail(String email);
}
