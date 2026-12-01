package com.example.sample;

import com.example.sample.model.User;
import info.shyamkumar.securedata.SecureData;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SecureDataSampleTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldMaskSingleObjectUsingProcessData() {
        User user = new User(
                "Shyam Kumar",
                "shyamkumar@example.com",
                "9876543210",
                "4111111111111234",
                "123-45-6789"
        );

        User masked = SecureData.processData(user);

        assertThat(masked.getName()).isEqualTo("Shyam Kumar");
        assertThat(masked.getEmail()).isEqualTo("sh*******r@example.com");
        assertThat(masked.getPhone()).isEqualTo("******3210");
        assertThat(masked.getCardNumber()).isEqualTo("41************34");
        assertThat(masked.getSsn()).isEqualTo("#######6789");
    }

    @Test
    void shouldMaskCollectionUsingProcessData() {
        List<User> users = List.of(
                new User("Shyam Kumar", "shyamkumar@example.com", "9876543210", "4111111111111234", "123-45-6789"),
                new User("Aman Verma", "amanverma@example.com", "9123456789", "5500000000005678", "987-65-4321")
        );

        List<User> maskedUsers = SecureData.processData(users);

        assertThat(maskedUsers).hasSize(2);
        assertThat(maskedUsers.get(0).getEmail()).isEqualTo("sh*******r@example.com");
        assertThat(maskedUsers.get(1).getPhone()).isEqualTo("******6789");
    }

    @Test
    void api1_shouldAutomaticallyMaskSingleUserResponse() throws Exception {
        mockMvc.perform(get("/api/users/me"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Shyam Kumar"))
                .andExpect(jsonPath("$.email").value("sh*******r@example.com"))
                .andExpect(jsonPath("$.phone").value("+**-******3210"))
                .andExpect(jsonPath("$.cardNumber").value("41************34"))
                .andExpect(jsonPath("$.ssn").value("#######6789"));
    }

    @Test
    void api2_shouldAutomaticallyMaskUserListResponse() throws Exception {
        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("sh*******r@example.com"))
                .andExpect(jsonPath("$[1].cardNumber").value("55************78"));
    }

    @Test
    void api3_shouldMaskPostRequestResponse() throws Exception {
        String payload = """
                {
                  "name": "Ravi Sharma",
                  "email": "ravisharma@gmail.com",
                  "phone": "9988776655",
                  "cardNumber": "4242424242424242",
                  "ssn": "111-22-3333"
                }
                """;

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ravi Sharma"))
                .andExpect(jsonPath("$.email").value("ra*******a@gmail.com"))
                .andExpect(jsonPath("$.phone").value("******6655"))
                .andExpect(jsonPath("$.cardNumber").value("42************42"))
                .andExpect(jsonPath("$.ssn").value("#######3333"));
    }

    @Test
    void api4_shouldMaskUsingManualProcessDataEndpoint() throws Exception {
        String payload = """
                {
                  "name": "Neha Singh",
                  "email": "nehasingh@yahoo.com",
                  "phone": "8877665544",
                  "cardNumber": "5105105105105100",
                  "ssn": "444-55-6666"
                }
                """;

        mockMvc.perform(post("/api/users/manual-mask")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("ne******h@yahoo.com"))
                .andExpect(jsonPath("$.phone").value("******5544"))
                .andExpect(jsonPath("$.cardNumber").value("51************00"))
                .andExpect(jsonPath("$.ssn").value("#######6666"));
    }

    @Test
    void api5_shouldMaskEmailDomainWhenConfigured() throws Exception {
        mockMvc.perform(get("/api/users/masked-domain"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("sh*******r@e******.com"))
                .andExpect(jsonPath("$.phone").value("******3210"));
    }

    @Test
    void ecommerceApi_shouldMaskOrderDetails() throws Exception {
        mockMvc.perform(get("/api/ecommerce/orders/latest"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value("ORD-1001"))
                .andExpect(jsonPath("$.customerEmail").value("bu**r@shopmail.com"))
                .andExpect(jsonPath("$.shippingPhone").value("+**-******3210"))
                .andExpect(jsonPath("$.paymentCard").value("41************99"));
    }

    @Test
    void ecommerceCheckout_shouldMaskPostedOrder() throws Exception {
        String orderPayload = """
                {
                  "orderId": "ORD-2002",
                  "productName": "Smart Watch",
                  "amount": 4999.0,
                  "customerEmail": "anita.roy@shop.in",
                  "shippingPhone": "9811223344",
                  "paymentCard": "5500112233445566"
                }
                """;

        mockMvc.perform(post("/api/ecommerce/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(orderPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerEmail").value("an******y@shop.in"))
                .andExpect(jsonPath("$.shippingPhone").value("******3344"))
                .andExpect(jsonPath("$.paymentCard").value("55************66"));
    }

    @Test
    void bankingApi_shouldMaskAccountAndPanDetails() throws Exception {
        mockMvc.perform(get("/api/banking/account"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountHolder").value("Shyam Kumar"))
                .andExpect(jsonPath("$.accountNumber").value("12******9012"))
                .andExpect(jsonPath("$.panNumber").value("XXXXXX234F"))
                .andExpect(jsonPath("$.debitCard").value("55************21"))
                .andExpect(jsonPath("$.registeredPhone").value("******3210"))
                .andExpect(jsonPath("$.registeredEmail").value("sh*******k@mybank.com"));
    }

    @Test
    void bankingApi_shouldMaskAccountList() throws Exception {
        mockMvc.perform(get("/api/banking/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].panNumber").value("XXXXXX234F"))
                .andExpect(jsonPath("$[1].debitCard").value("41************65"));
    }

    @Test
    void healthcareApi_shouldMaskPatientRecord() throws Exception {
        mockMvc.perform(get("/api/healthcare/patient"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.patientName").value("Rohan Mehta"))
                .andExpect(jsonPath("$.nationalId").value("##########9012"))
                .andExpect(jsonPath("$.insurancePolicyNumber").value("POL******321"))
                .andExpect(jsonPath("$.emergencyContact").value("******6655"))
                .andExpect(jsonPath("$.patientEmail").value("ro********a@care.org"));
    }
}
