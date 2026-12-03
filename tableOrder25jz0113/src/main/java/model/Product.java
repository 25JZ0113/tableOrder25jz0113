package model;

import java.io.Serializable;

/**
 * 商品(PRODUCTS テーブルの1行)を表す JavaBeans
 * 項目は G08(OrderSystem)のテーブルに合わせている
 */
public class Product implements Serializable {
    // Serializableで使用するバージョン管理用ID
    private static final long serialVersionUID = 1L;

    int    id;           // 商品ID
    int    categoryId;   // カテゴリid
    String categoryName; // カテゴリ名 PRODUCTSテーブルには存在しない項目
    String name;         // 商品名
    String sizeName;     // サイズ(S・M・L など。サイズがない商品は null)
    int    price;        // 価格(税込)
    String salesStatus;  // 販売状態(販売中・販売停止)
    String imageUrl;     // 画像URL

    public Product() {
        super();
    }

    public Product(int id, int categoryId, String categoryName, String name, String sizeName,
            int price, String salesStatus, String imageUrl) {
        super();
        this.id           = id;
        this.categoryId   = categoryId;
        this.categoryName = categoryName;
        this.name         = name;
        this.sizeName     = sizeName;
        this.price        = price;
        this.salesStatus  = salesStatus;
        this.imageUrl     = imageUrl;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSizeName() {
        return sizeName;
    }

    public void setSizeName(String sizeName) {
        this.sizeName = sizeName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getSalesStatus() {
        return salesStatus;
    }

    public void setSalesStatus(String salesStatus) {
        this.salesStatus = salesStatus;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    @Override
    public String toString() {
        return "Product [id=" + id + ", categoryId=" + categoryId + ", categoryName=" + categoryName
                + ", name=" + name + ", sizeName=" + sizeName + ", price=" + price
                + ", salesStatus=" + salesStatus + ", imageURL=" + imageUrl + "]";
    }

    public static void main(String[] args) {
        // 1. インスタンス生成
        Product product = new Product();

        // 2. Setterでテストデータを格納（DBのJOIN結果を詰める想定）
        product.setId(101);
        product.setCategoryId(1);
        product.setCategoryName("コーヒー(ホット)");
        product.setName("ブレンドコーヒー");
        product.setSizeName("M");
        product.setPrice(400);
        product.setSalesStatus("販売中");
        product.setImageUrl("blend.jpg");

        // 3. Getterで個別に取り出して確認
        System.out.println("=== 個別取得テスト ===");
        System.out.println("商品ID　　：" + product.getId());
        System.out.println("カテゴリID：" + product.getCategoryId());
        System.out.println("カテゴリ　：" + product.getCategoryName());
        System.out.println("商品名　　：" + product.getName());
        System.out.println("サイズ　　：" + product.getSizeName());
        System.out.println("価格　　　：" + product.getPrice() + "円");
        System.out.println("販売状態　：" + product.getSalesStatus());
        System.out.println("画像URL 　：" + product.getImageUrl());

        // 4. toString()で全項目をまとめて確認
        System.out.println("\n=== 一括出力テスト ===");
        System.out.println(product);  // toStringメソッドによる出力
    }

}
