package id.teduh.ibadah;

import android.app.Activity;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.PurchasesResponseListener;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@CapacitorPlugin(name = "TeduhSupport")
public class TeduhSupportPlugin extends Plugin implements PurchasesUpdatedListener {
    private static final List<String> PRODUCT_IDS = Arrays.asList(
            "teduh_tip_5000", "teduh_tip_10000", "teduh_tip_25000", "teduh_tip_50000"
    );

    private final Map<String, ProductDetails> products = new HashMap<>();
    private final Map<String, String> offerTokens = new HashMap<>();
    private final Set<String> processingTokens = new HashSet<>();
    private BillingClient billingClient;
    private PluginCall purchaseCall;
    private String activeProductId;

    @Override public void load() {
        billingClient = BillingClient.newBuilder(getContext())
                .setListener(this)
                .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
                .enableAutoServiceReconnection()
                .build();
    }

    @PluginMethod public void products(PluginCall call) {
        withBilling(call, () -> queryProducts(call));
    }

    @PluginMethod public void purchase(PluginCall call) {
        String productId = call.getString("productId", "");
        ProductDetails details = products.get(productId);
        String offerToken = offerTokens.get(productId);
        if (!PRODUCT_IDS.contains(productId) || details == null || offerToken == null) {
            call.reject("Produk dukungan belum tersedia di Google Play");
            return;
        }
        if (purchaseCall != null) {
            call.reject("Pembayaran lain sedang diproses");
            return;
        }

        Activity activity = getActivity();
        if (activity == null || billingClient == null || !billingClient.isReady()) {
            call.reject("Google Play belum siap");
            return;
        }

        purchaseCall = call;
        activeProductId = productId;
        BillingFlowParams.ProductDetailsParams item = BillingFlowParams.ProductDetailsParams.newBuilder()
                .setProductDetails(details)
                .setOfferToken(offerToken)
                .build();
        BillingFlowParams flow = BillingFlowParams.newBuilder()
                .setProductDetailsParamsList(Arrays.asList(item))
                .build();
        BillingResult result = billingClient.launchBillingFlow(activity, flow);
        if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
            clearPurchaseCall();
            call.reject("Google Play tidak dapat memulai pembayaran");
        }
    }

    private void withBilling(PluginCall call, Runnable onReady) {
        if (billingClient == null) {
            call.reject("Layanan Google Play belum siap");
            return;
        }
        if (billingClient.isReady()) {
            onReady.run();
            return;
        }
        billingClient.startConnection(new BillingClientStateListener() {
            @Override public void onBillingSetupFinished(BillingResult result) {
                if (result.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                    processExistingPurchases();
                    onReady.run();
                } else {
                    call.reject("Tidak dapat terhubung ke Google Play");
                }
            }

            @Override public void onBillingServiceDisconnected() { }
        });
    }

    private void queryProducts(PluginCall call) {
        List<QueryProductDetailsParams.Product> requested = new ArrayList<>();
        for (String id : PRODUCT_IDS) {
            requested.add(QueryProductDetailsParams.Product.newBuilder()
                    .setProductId(id)
                    .setProductType(BillingClient.ProductType.INAPP)
                    .build());
        }
        QueryProductDetailsParams params = QueryProductDetailsParams.newBuilder()
                .setProductList(requested)
                .build();
        billingClient.queryProductDetailsAsync(params, new ProductDetailsResponseListener() {
            @Override public void onProductDetailsResponse(BillingResult result, QueryProductDetailsResult response) {
                if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
                    call.reject("Pilihan dukungan Google Play belum dapat dimuat");
                    return;
                }
                products.clear();
                offerTokens.clear();
                JSArray items = new JSArray();
                for (ProductDetails details : response.getProductDetailsList()) {
                    if (!PRODUCT_IDS.contains(details.getProductId())) continue;
                    ProductDetails.OneTimePurchaseOfferDetails offer = firstOffer(details);
                    if (offer == null || offer.getOfferToken() == null || offer.getOfferToken().isEmpty()) continue;
                    products.put(details.getProductId(), details);
                    offerTokens.put(details.getProductId(), offer.getOfferToken());
                    JSObject item = new JSObject();
                    item.put("productId", details.getProductId());
                    item.put("title", details.getName());
                    item.put("formattedPrice", offer.getFormattedPrice());
                    items.put(item);
                }
                JSObject resultData = new JSObject();
                resultData.put("products", items);
                call.resolve(resultData);
            }
        });
    }

    private ProductDetails.OneTimePurchaseOfferDetails firstOffer(ProductDetails details) {
        List<ProductDetails.OneTimePurchaseOfferDetails> offers = details.getOneTimePurchaseOfferDetailsList();
        if (offers != null && !offers.isEmpty()) return offers.get(0);
        return details.getOneTimePurchaseOfferDetails();
    }

    private void processExistingPurchases() {
        QueryPurchasesParams params = QueryPurchasesParams.newBuilder()
                .setProductType(BillingClient.ProductType.INAPP)
                .build();
        billingClient.queryPurchasesAsync(params, new PurchasesResponseListener() {
            @Override public void onQueryPurchasesResponse(BillingResult result, List<Purchase> purchases) {
                if (result.getResponseCode() != BillingClient.BillingResponseCode.OK || purchases == null) return;
                for (Purchase purchase : purchases) processPurchase(purchase);
            }
        });
    }

    @Override public void onPurchasesUpdated(BillingResult result, List<Purchase> purchases) {
        if (result.getResponseCode() == BillingClient.BillingResponseCode.USER_CANCELED) {
            resolvePurchase("cancelled");
            return;
        }
        if (result.getResponseCode() != BillingClient.BillingResponseCode.OK || purchases == null) {
            rejectPurchase("Pembayaran tidak selesai");
            return;
        }
        for (Purchase purchase : purchases) processPurchase(purchase);
    }

    private void processPurchase(Purchase purchase) {
        String productId = null;
        for (String id : purchase.getProducts()) {
            if (PRODUCT_IDS.contains(id)) {
                productId = id;
                break;
            }
        }
        if (productId == null) return;
        if (purchase.getPurchaseState() == Purchase.PurchaseState.PENDING) {
            if (productId.equals(activeProductId)) resolvePurchase("pending");
            return;
        }
        if (purchase.getPurchaseState() != Purchase.PurchaseState.PURCHASED) return;
        if (!processingTokens.add(purchase.getPurchaseToken())) return;

        String purchasedId = productId;
        ConsumeParams params = ConsumeParams.newBuilder()
                .setPurchaseToken(purchase.getPurchaseToken())
                .build();
        billingClient.consumeAsync(params, (result, token) -> {
            processingTokens.remove(purchase.getPurchaseToken());
            if (result.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                if (purchasedId.equals(activeProductId)) resolvePurchase("completed");
            } else if (purchasedId.equals(activeProductId)) {
                rejectPurchase("Google Play belum mengonfirmasi dukungan");
            }
        });
    }

    private void resolvePurchase(String status) {
        PluginCall call = purchaseCall;
        String productId = activeProductId;
        clearPurchaseCall();
        if (call == null) return;
        JSObject result = new JSObject();
        result.put("status", status);
        if (productId != null) result.put("productId", productId);
        call.resolve(result);
    }

    private void rejectPurchase(String message) {
        PluginCall call = purchaseCall;
        clearPurchaseCall();
        if (call != null) call.reject(message);
    }

    private void clearPurchaseCall() {
        purchaseCall = null;
        activeProductId = null;
    }

    @Override public void handleOnDestroy() {
        if (billingClient != null) billingClient.endConnection();
        super.handleOnDestroy();
    }
}
