package similar_products.client;


import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import similar_products.model.ProductDetail;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class ProductClient {

    private final RestTemplate restTemplate;
    private static final String BASE_URL = "http://simulado:80";

    public ProductClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<String> getSimilarIds(String productId) {
        String url = BASE_URL + "/product/" + productId + "/similarids";
        String[] ids = restTemplate.getForObject(url, String[].class);
        return ids != null ? Arrays.asList(ids) : List.of();
    }

    public Optional<ProductDetail> getProductDetail(String productId) {
        try {
            String url = BASE_URL + "/product/" + productId;
            ProductDetail detail = restTemplate.getForObject(url, ProductDetail.class);
            return Optional.ofNullable(detail);
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();
        }
    }
}