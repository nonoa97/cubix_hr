package hu.cubix.hr.norbi.controller;

import hu.cubix.hr.norbi.dto.HolidayRequestDto;
import hu.cubix.hr.norbi.dto.LoginRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.reactive.server.WebTestClient;
import java.time.LocalDateTime;




@SpringBootTest( webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestDatabase
public class HolidayRequestControllerIT {

    @Autowired
    WebTestClient webTestClient;

    private static final String BASE_URL = "/api/holiday";

    public void handleRequest(long requestId, String username, HttpStatus expectedStatus ) {

        webTestClient.put()
                .uri(BASE_URL+"/handle/{id}?status=true",requestId)
                .headers(headers -> headers.setBearerAuth(getToken(username, "pass")))
                .exchange().expectStatus().isEqualTo(expectedStatus);


    }


    public HolidayRequestDto createHolidayRequest() {

        HolidayRequestDto holidayRequest = new HolidayRequestDto(0L, null, null, LocalDateTime.now(), LocalDateTime.now().plusDays(5),null,null, null);

        return webTestClient.post()
                .uri(BASE_URL)
                .headers(headers -> headers.setBearerAuth(getToken("user1", "pass")))
                .bodyValue(holidayRequest)
                .exchange()
                .expectStatus().isOk().expectBody(HolidayRequestDto.class).returnResult().getResponseBody();
    }



    @Test
    public void testUnauthorizedAccess() {

        webTestClient.get()
                .uri(BASE_URL)
                .exchange()
                .expectStatus().isForbidden();

    }

    @Test
    public void testAuthorizedAccess() {
        webTestClient.get()
                .uri(BASE_URL)
                .headers(headers -> headers.setBearerAuth(getToken("user1", "pass")))
                .exchange()
                .expectStatus().isOk();
    }


 @Test
    public void testHandleHolidayRequestWithGoodManager() {

        HolidayRequestDto holidayRequest = createHolidayRequest();

     handleRequest(holidayRequest.id(), "manager1", HttpStatus.OK);


 }


    @Test
    public void testHandleHolidayRequestWithBadManager() {

        HolidayRequestDto holidayRequest = createHolidayRequest();

        handleRequest(holidayRequest.id(), "manager2", HttpStatus.FORBIDDEN);

    }


    @Test
    public void testUpdateUnHandledHolidayRequest() {

        HolidayRequestDto holidayRequest = createHolidayRequest();

        HolidayRequestDto updatedHolidayRequest = new HolidayRequestDto(0L, null, null, LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(7),null,null,null);


        webTestClient.put()
                .uri(BASE_URL+"/{id}" ,holidayRequest.id())
                .headers(headers -> headers.setBearerAuth(getToken("user1", "pass")))
                .bodyValue(updatedHolidayRequest)
                .exchange()
                .expectStatus().isOk().expectBody(HolidayRequestDto.class).returnResult().getResponseBody();

    }

    @Test
    public void testUpdateHandledHolidayRequest() {

        HolidayRequestDto holidayRequest = createHolidayRequest();

        HolidayRequestDto updatedHolidayRequest = new HolidayRequestDto(0L, null, null, LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(7),null,null,null);

        handleRequest(holidayRequest.id(), "manager1", HttpStatus.OK);

        webTestClient.put()
                .uri(BASE_URL+"/{id}" ,holidayRequest.id())
                .headers(headers -> headers.setBearerAuth(getToken("user1", "pass")))
                .bodyValue(updatedHolidayRequest)
                .exchange()
                .expectStatus().isForbidden();

    }

    @Test
    public void testUpdateWithBadUserHolidayRequest() {

        HolidayRequestDto holidayRequest = createHolidayRequest();

        HolidayRequestDto updatedHolidayRequest = new HolidayRequestDto(0L, null, null, LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(7),null,null,null);


        webTestClient.put()
                .uri(BASE_URL+"/{id}" ,holidayRequest.id())
                .headers(headers -> headers.setBearerAuth(getToken("user2", "pass")))
                .bodyValue(updatedHolidayRequest)
                .exchange()
                .expectStatus().isForbidden();

    }

    @Test
    public void testDeleteUnHandledHolidayRequest() {
        HolidayRequestDto holidayRequest = createHolidayRequest();

        webTestClient.delete()
                .uri(BASE_URL+"/{id}" ,holidayRequest.id())
                .headers(headers -> headers.setBearerAuth(getToken("user1", "pass")))
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    public void testDeleteHandledHolidayRequest() {
        HolidayRequestDto holidayRequest = createHolidayRequest();

        handleRequest(holidayRequest.id(), "manager1", HttpStatus.OK);

        webTestClient.delete()
                .uri(BASE_URL+"/{id}" ,holidayRequest.id())
                .headers(headers -> headers.setBearerAuth(getToken("user1", "pass")))
                .exchange()
                .expectStatus().isForbidden();
    }

    @Test
    public void testDeleteWithBadUserHolidayRequest() {
        HolidayRequestDto holidayRequest = createHolidayRequest();


        webTestClient.delete()
                .uri(BASE_URL+"/{id}" ,holidayRequest.id())
                .headers(headers -> headers.setBearerAuth(getToken("user2", "pass")))
                .exchange()
                .expectStatus().isForbidden();
    }

    private String getToken(String username, String password) {

        LoginRequest loginReqeuset = new LoginRequest(username, password);

      return   webTestClient.post()
                .uri("/api/login")
                .bodyValue(loginReqeuset)
                .exchange()
                .expectBody(String.class)
                .returnResult().getResponseBody();
    }



















}
