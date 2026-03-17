package tekoware.rest_api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tekoware.rest_api.Entity.Address;
import tekoware.rest_api.Entity.Contact;

@Repository
public interface AddressRepository extends JpaRepository<Address, String>{

    Optional<Address> findFirstByContactAndId(Contact contact, String id);

    List<Address> findAllByContact (Contact contact);
}
