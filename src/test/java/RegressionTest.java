import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class RegressionTest {

    @BeforeAll
    public static void setup() {
        // Canlı test API'miz (Veri tabanı simülasyonu sunar)
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    @DisplayName("POST Testi - Veri Tabanına Canlı Veri Yazma")
    public void testCreatePost() {
        // 1. Veri tabanına göndereceğimiz başlığı ve içeriği hazırlıyoruz
        JSONObject requestBody = new JSONObject();
        requestBody.put("title", "ERTUGRUL CAPAN - PROJE ODEVI");
        requestBody.put("body", "Yazilim test muhendisligi otomatik regresyon testi.");
        requestBody.put("userId", 44);

        System.out.println("\n==================================================");
        System.out.println("1. ASAMA: VERI TABANINA YENI KAYIT GONDERILIYOR...");
        System.out.println("==================================================");

        // 2. POST isteğiyle veriyi sunucuya yazıyoruz
        given()
            .log().all()
            .contentType(ContentType.JSON)
            .body(requestBody.toString()) //
        .when()
            .post("/posts")
        .then()
            .statusCode(201) // Başarıyla oluşturuldu
            .body("title", equalTo("ERTUGRUL CAPAN - PROJE ODEVI")); //
    }

    @Test
    @DisplayName("GET Testi - Veri Tabanından Canlı İsim Çekme ve Ayıklama")
    public void testGetSinglePost() {
        System.out.println("\n==================================================");
        System.out.println("2. ASAMA: VERI TABANINDAN CANLI VERI CEKILIYOR...");
        System.out.println("==================================================");

        // 1. GET isteği atıp gelen karmaşık JSON'ın içinden sadece 'title' alanını cımbızlıyoruz[cite: 2]
        String veritabanindanGelenBaslik = given()
            .log().all()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200) //[cite: 2]
            .extract()
            .path("title"); // JSON içindeki title verisini değişkene ata

        // 2. İŞTE GÖZLE GÖRÜLÜR KANIT: Çektiğimiz veriyi ekrana büyükçe basıyoruz
        System.out.println("\n==================================================");
        System.out.println("   VERI TABANINDAN OKUNAN CANLI ISIM/BASLIK:      ");
        System.out.println("   -> " + veritabanindanGelenBaslik.toUpperCase());
        System.out.println("==================================================\n");
    }
}