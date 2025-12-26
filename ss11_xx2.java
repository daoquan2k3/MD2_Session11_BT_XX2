package ss11;

import java.util.Date;
import java.util.Scanner;

public class ss11_xx2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
    }

    public enum Status {
        AVAILABLE,
        OUT_OF_STOCK,
        STOP_SELLING
    }

    static class Product {
        private String productId;
        private String productName;
        private double price;
        private Status status;

        public Product() {
        }

        public Product(String productId, String productName, double price, Status status) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
            this.status = status;
        }

        public String getProductId() {
            return this.productId;
        }

        public String getProductName() {
            return this.productName;
        }

        public double getPrice() {
            return this.price;
        }

        public Status getStatus() {
            return this.status;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public void setStatus(Status status) {
            this.status = status;
        }

        void inputData(Scanner sc, Product[] products, int index) {
        }

        void displayData() {
        }

        ;
    }

    static class InvoiceDetails {
        private Product product;
        private int quantity;
        private double subTotal;//thành tiền(price*quantity)

        public InvoiceDetails() {
        }

        public InvoiceDetails(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
            updateSubTotal();
        }

        private void updateSubTotal() {
            if (this.product != null) {
                this.subTotal = this.product.getPrice() * this.quantity;
            } else {
                this.subTotal = 0;
            }
        }

        public Product getProduct() {
            return this.product;
        }

        public int getQuantity() {
            return this.quantity;
        }

        public double getSubTotal() {
            return this.subTotal;
        }

        public void setProduct(Product product) {
            this.product = product;
            updateSubTotal();
        }

        public void setQuantity(int quantity) {
            if (quantity >= 0) {
                this.quantity = quantity;
                updateSubTotal();
            } else {
                System.err.println("Số lượng không được âm!");
            }
        }

        void inputData(Scanner sc, Product[] products, int index) {}
        void displayData() {}
    }
    static class Invoice {
        private String invoiceId;
        private String customerName;
        private Date invoiceDate;
        private InvoiceDetails[] invoiceDetails;
        private double totalAmount;//tính tổng tiền dựa trên invoiceDetails
        public Invoice (){}
        public Invoice(String invoiceId, String customerName, Date invoiceDate, InvoiceDetails[] invoiceDetails) {
            this.invoiceId = invoiceId;
            this.customerName = customerName;
            this.invoiceDate = invoiceDate;
            this.invoiceDetails = invoiceDetails;
        }
        public void updateTotalAmount() {
            this.totalAmount = 0;
            if (invoiceDetails != null) {
                for (InvoiceDetails detail : invoiceDetails) {
                    if (detail != null) {
                        this.totalAmount += detail.getSubTotal();
                    }
                }
            }
        }
        public String getInvoiceId() {return this.invoiceId;}
        public String getCustomerName() {return this.customerName;}
        public Date getInvoiceDate() {return this.invoiceDate;}
        public InvoiceDetails[] getInvoiceDetails() {return this.invoiceDetails;}
        public double getTotalAmount() {return this.totalAmount;}
        public void setInvoiceId(String invoiceId) {this.invoiceId = invoiceId;}
        public void setCustomerName(String customerName) {this.customerName = customerName;}
        public void setInvoiceDate(Date invoiceDate) {this.invoiceDate = invoiceDate;}
        public void setInvoiceDetails(InvoiceDetails[] invoiceDetails) {this.invoiceDetails = invoiceDetails;updateTotalAmount();}
        public void setTotalAmount(double totalAmount) {this.totalAmount = totalAmount;}

        void inputData(Scanner sc, Product[] arrProd, int index) {
            updateTotalAmount();
        }
        void displayData() {}
        double calculateTotalAmount() {
            return this.totalAmount;
        }
    }
}
