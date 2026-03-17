package tekoware.rest_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tekoware.rest_api.Entity.User;
import tekoware.rest_api.model.ContactResponse;
import tekoware.rest_api.model.CreateContactRequest;
import tekoware.rest_api.model.PagingResponse;
import tekoware.rest_api.model.SearchContactRequest;
import tekoware.rest_api.model.UpdateContactRequest;
import tekoware.rest_api.model.WebResponse;
import tekoware.rest_api.repository.ContactRepository;
import tekoware.rest_api.service.ContactService;
import tekoware.rest_api.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class ContactController {

    private final ContactRepository contactRepository;

    private final UserService userService;

    @Autowired
    private ContactService contactService;

    ContactController(UserService userService, ContactRepository contactRepository) {
        this.userService = userService;
        this.contactRepository = contactRepository;
    }

    @PostMapping(
        path = "/api/contacts",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<ContactResponse> create (User user, @RequestBody CreateContactRequest request){
        ContactResponse ContactResponse = contactService.create(user, request);
        return WebResponse.<ContactResponse>builder().data(ContactResponse).build();
    }

    @GetMapping(
        path = "/api/contacts/{contactId}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<ContactResponse> get(User user, @PathVariable("contactId") String contctId) {
        ContactResponse contactResponse = contactService.get(user, contctId);
        return WebResponse.<ContactResponse>builder().data(contactResponse).build();
    }

    @PutMapping(
        path = "/api/contacts/{contactId}",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<ContactResponse> update(User user, @RequestBody UpdateContactRequest request, @PathVariable("contactId")String contactId) {
        request.setId(contactId);
        ContactResponse contactResponse = contactService.update(user, request);
        return WebResponse.<ContactResponse>builder().data(contactResponse).build();
    }

    @DeleteMapping(
        path = "/api/contacts/{contactId}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> delete(User user, @PathVariable("contactId") String contctId) {
        contactService.delete(user, contctId);
        return WebResponse.<String>builder().data("removed").build();
    }
    @GetMapping(
            path = "/api/contacts",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
      public WebResponse<List<ContactResponse>> search (User user,
                                                    @RequestParam(value = "name", required = false) String name,
                                                    @RequestParam(value = "email", required = false) String email,
                                                    @RequestParam(value = "phone", required = false) String phone,
                                                     @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
                                                    @RequestParam(value = "size", required = false, defaultValue = "10") Integer size){
        SearchContactRequest request = SearchContactRequest.builder()
        .page(page).size(size).name(name).email(email).phone(phone).build();
        Page<ContactResponse> contactResponses = contactService.search(user, request);
        return WebResponse.<List<ContactResponse>>builder()
        .data(contactResponses.getContent())
        .paging(PagingResponse.builder()
            .currentPage(contactResponses.getNumber())
            .totalPage(contactResponses.getTotalPages())
            .size(contactResponses.getSize())
            .build())
        .build();
    }
}
