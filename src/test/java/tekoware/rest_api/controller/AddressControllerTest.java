package tekoware.rest_api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import tekoware.rest_api.Entity.Address;
import tekoware.rest_api.Entity.Contact;
import tekoware.rest_api.Entity.User;
import tekoware.rest_api.model.AddressResponse;
import tekoware.rest_api.model.CreateAddressRequest;
import tekoware.rest_api.model.UpdateAddressRequest;
import tekoware.rest_api.model.UpdateUserRequest;
import tekoware.rest_api.model.WebResponse;
import tekoware.rest_api.repository.AddressRepository;
import tekoware.rest_api.repository.ContactRepository;
import tekoware.rest_api.repository.UserRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class AddressControllerTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp (){
        addressRepository.deleteAll();
        contactRepository.deleteAll();
        userRepository.deleteAll();


        User user = new User();
        user.setUsername("test");
        user.setPassword(BCrypt.hashpw("test", BCrypt.gensalt()));
        user.setName("Test");
        user.setToken("test");
        user.setTokenExpiredAt(System.currentTimeMillis() + 100000000L);
        userRepository.save(user);

        Contact contact = new Contact();
        contact.setId("test");
        contact.setUser(user);
        contact.setFirstName("Riki");
        contact.setLastName("Olsen");
        contact.setEmail("arillalbuhori@gmail.com");
        contact.setPhone("085668307328");
        contactRepository.save(contact);
    }

    @Test
    void createAddressBadRequest () throws Exception {
        CreateAddressRequest request = new CreateAddressRequest();
        request.setCountry("");

        mockMvc.perform(
            post("/api/contacts/test/addresses")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request))
            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isBadRequest()
        ).andDo( result -> {
            WebResponse<String> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {
            }); 
            assertNotNull(response.getErrors());
    });
    }

    @Test
    void createAddressSucces () throws Exception {
        CreateAddressRequest request = new CreateAddressRequest();
        
        request.setStreet("jalan");
        request.setCity("jakarta");
        request.setProvince("DKI");
        request.setCountry("indonsia");
        request.setPostalCode("1234");

        mockMvc.perform(
            post("/api/contacts/test/addresses")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request))
            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isOk()
        ).andDo( result -> {
            WebResponse<AddressResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {
            }); 
            assertNull(response.getErrors());
            assertEquals(request.getStreet(), response.getData().getStreet());
            assertEquals(request.getCity(), response.getData().getCity());
            assertEquals(request.getProvince(), response.getData().getProvince());
            assertEquals(request.getCountry(), response.getData().getCountry());
            assertEquals(request.getPostalCode(), response.getData().getPostalCode());

            assertTrue(addressRepository.existsById(response.getData().getId()));
    });
    }

     @Test
    void getAddressNotFound () throws Exception {
        mockMvc.perform(
            get("/api/contacts/{contactId}/addresses/{addressId}", "test", "test")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)
            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isNotFound()
        ).andDo(result -> {
        String body = result.getResponse().getContentAsString();
        System.out.println("Response body: " + body);

        WebResponse<String> response = objectMapper.readValue(body, new TypeReference<>() {});
        assertNotNull(response.getErrors());
    });

    }

     @Test
    void getAddressSucces () throws Exception {
        Contact contact = contactRepository.findById("test").orElseThrow();

        Address address = new Address();
        address.setId("test");
        address.setContact(contact);
        address.setStreet("jalan");
        address.setCity("jakarta");
        address.setProvince("dki");
        address.setCountry("indo");
        address.setPostalCode("234");
        addressRepository.save(address);

        mockMvc.perform(
            get("/api/contacts/{contactId}/addresses/{addressId}", "test", "test")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)

            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isOk()
        ).andDo(result -> {
        String body = result.getResponse().getContentAsString();
        System.out.println("Response body: " + body);

        WebResponse<AddressResponse> response = objectMapper.readValue(body, new TypeReference<>() {});
        assertNull(response.getErrors());
        assertEquals(address.getId(), response.getData().getId());
        assertEquals(address.getStreet(), response.getData().getStreet());
        assertEquals(address.getCity(), response.getData().getCity());
        assertEquals(address.getProvince(), response.getData().getProvince());
        assertEquals(address.getCountry(), response.getData().getCountry());
        assertEquals(address.getPostalCode(), response.getData().getPostalCode());

    });

    }

     @Test
    void updateAddressBadRequest () throws Exception {
        UpdateAddressRequest request = new UpdateAddressRequest();
        request.setCountry("");;

        mockMvc.perform(
            put("/api/contacts/test/addresses/test")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request))
            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isBadRequest()
        ).andDo( result -> {
            WebResponse<String> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {
            }); 
            assertNotNull(response.getErrors());
    });
    }
    @Test
    void updateAddressSucces () throws Exception {
         Contact contact = contactRepository.findById("test").orElseThrow();

        Address address = new Address();
        address.setId("test");
        address.setContact(contact);
        address.setStreet("lama");
        address.setCity("sumedang");
        address.setProvince("dki");
        address.setCountry("anjir");
        address.setPostalCode("234");
        addressRepository.save(address);

        
        UpdateAddressRequest request = new UpdateAddressRequest();
        request.setStreet("jalan");
        request.setCity("jakarta");
        request.setProvince("DKI");
        request.setCountry("indonsia");
        request.setPostalCode("1234");

        mockMvc.perform(
            put("/api/contacts/test/addresses/test")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request))
            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isOk()
        ).andDo( result -> {
            WebResponse<AddressResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {
            }); 
            assertNull(response.getErrors());
            assertEquals(request.getStreet(), response.getData().getStreet());
            assertEquals(request.getCity(), response.getData().getCity());
            assertEquals(request.getProvince(), response.getData().getProvince());
            assertEquals(request.getCountry(), response.getData().getCountry());
            assertEquals(request.getPostalCode(), response.getData().getPostalCode());

            assertTrue(addressRepository.existsById(response.getData().getId()));
    });
    }

     @Test
    void udeleteAddressNotFound () throws Exception {
        mockMvc.perform(
            delete("/api/contacts/test/addresses/test")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)
            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isNotFound()
        ).andDo(result -> {
        String body = result.getResponse().getContentAsString();
        System.out.println("Response body: " + body);

        WebResponse<String> response = objectMapper.readValue(body, new TypeReference<>() {});
        assertNotNull(response.getErrors());
    });

    }

     @Test
    void deleteAddressSucces () throws Exception {
        Contact contact = contactRepository.findById("test").orElseThrow();

        Address address = new Address();
        address.setId("test");
        address.setContact(contact);
        address.setStreet("jalan");
        address.setCity("jakarta");
        address.setProvince("dki");
        address.setCountry("indo");
        address.setPostalCode("234");
        addressRepository.save(address);

        mockMvc.perform(
            delete("/api/contacts/{contactId}/addresses/{addressId}", "test", "test")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)

            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isOk()
        ).andDo(result -> {
        String body = result.getResponse().getContentAsString();
        System.out.println("Response body: " + body);

        WebResponse<String> response = objectMapper.readValue(body, new TypeReference<>() {});
        assertNull(response.getErrors());
        assertEquals("OK", response.getData());
        assertFalse(addressRepository.existsById("test"));

    });

    }

     @Test
    void listAddressNotFound () throws Exception {
        mockMvc.perform(
            get("/api/contacts/{contactId}/addresses", "salah")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)
            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isNotFound()
        ).andDo(result -> {
        String body = result.getResponse().getContentAsString();
        System.out.println("Response body: " + body);

        WebResponse<String> response = objectMapper.readValue(body, new TypeReference<>() {});
        assertNotNull(response.getErrors());
    });

    }

     @Test
    void listAddressSucces () throws Exception {
        Contact contact = contactRepository.findById("test").orElseThrow();

        for(int i = 0; i < 5; i++){
        Address address = new Address();
        address.setId("test" + i);
        address.setContact(contact);
        address.setStreet("jalan");
        address.setCity("jakarta");
        address.setProvince("dki");
        address.setCountry("indo");
        address.setPostalCode("234");
        addressRepository.save(address);

        }
        
        mockMvc.perform(
            get("/api/contacts/{contactId}/addresses", "test")
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON)

            .header("X-API-TOKEN", "test")
        ).andExpectAll(
            status().isOk()
        ).andDo(result -> {
        String body = result.getResponse().getContentAsString();
        System.out.println("Response body: " + body);

        WebResponse<List<AddressResponse>> response = objectMapper.readValue(body, new TypeReference<>() {});
        assertNull(response.getErrors());
        assertEquals(5, response.getData().size());
    });

    }
}
