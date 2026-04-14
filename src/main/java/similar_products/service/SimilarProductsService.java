package similar_products.service;


import org.springframework.stereotype.Service;
import similar_products.client.ProductClient;
import similar_products.model.ProductDetail;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class SimilarProductsService {

    private final ProductClient productClient;
    private final ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

    public SimilarProductsService(ProductClient productClient) {
        this.productClient = productClient;
    }

    public List<ProductDetail> getSimilarProducts(String productId) {
        List<String> similarIds = productClient.getSimilarIds(productId);

        List<CompletableFuture<Optional<ProductDetail>>> futures = similarIds.stream()
                .map(id -> CompletableFuture.supplyAsync(
                        () -> productClient.getProductDetail(id), executor))
                .toList();

        return futures.stream()
                .map(CompletableFuture::join)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();
    }
}