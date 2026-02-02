import payment.CardPayment;
import payment.UPIPayment;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Random;

class Product {
    String name;
    double price;
    int quantity;
    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public double getTotalCost() {
        return price * quantity;
    }
    public String toString() {
        return name + " (Quantity:" + quantity + ", Total:   " + getTotalCost()  + ")";
    }
}

public class OnlineShopping {
    static Scanner sc = new Scanner(System.in);
    static double totalCost = 0;
    static List<Product> productList = new ArrayList<>();

    public static void main(String[] args)
	{
        System.out.println("Welcome to Online Textile Shopping!");

        boolean shopping = true;
        while (shopping) {
            selectCategory();

            System.out.println("\nDo you want to shop again? (true/false)");
            shopping = sc.nextBoolean();
        }

        placeOrder();
    }

    public static void selectCategory() {
        while (true) {
            System.out.println("Select Category");
            System.out.println("1. Men");
            System.out.println("2. Women");
	    System.out.println("3. Kids");
	    System.out.println("4. Infants");
	    System.out.println("5. Home Utilites");
            System.out.println("6. Quit");
            int category = sc.nextInt();

            if (category == 1) {
                menOptions();
                break;
            } else if (category == 2) {
                womenOptions();
                break;
            } else if (category == 3) {
		kidswearOptions();
		break;
	    }else if(category == 4){
		infantsOptions();
		break;
	   }else if(category == 5){
		homeUtilitiesOptions();
                break;
	   }else if(category == 6){
                System.out.println("Exiting the shopping process. Thank you!");
                System.exit(0);
            } else {
                System.out.println("Invalid option, please select again.");
            }
        }
    }

    public static void menOptions() {
        while (true) {
            System.out.println("Choose a product:");
            System.out.println("1. Shirt");
            System.out.println("2. Jeans");
            System.out.println("3. T-Shirt");
            System.out.println("4. Trousers");
	    System.out.println("5. Pyjama");
	    System.out.println("6. Dhoti");
	    System.out.println("7. Sherwani");
	    System.out.println("8. Blazers");
	    System.out.println("9. Sweatshirts");
	    System.out.println("10. Kurtas");
            int choice = sc.nextInt();
            if (choice >= 1 && choice <= 10) {
                int priceRange = getPriceRange();
                selectProduct("Men", choice, priceRange);
                break;
            } else {
                System.out.println("Please select a valid option.");
            }
	
        }
	selectSize();

    }

    public static void womenOptions() {
        while (true) {
            System.out.println("Choose a product:");
            System.out.println("1. Kurtas");
            System.out.println("2. Leggings");
            System.out.println("3. Chudidhar");
            System.out.println("4. Croptops");
            System.out.println("5. Lehenga");
            System.out.println("6. SweatShirts");
            System.out.println("7. Jackets");
            System.out.println("8. Jeans");
            System.out.println("9. T-Shirts");
            System.out.println("10. Nightwear");
            System.out.println("11. Sarees");

            int choice = sc.nextInt();
            if (choice == 11) {
                sareeOptions();
		int priceRange = getPriceRange();
            selectProduct("Women", choice, priceRange);

                break;
            } else if (choice >= 1 && choice <= 10) {
		selectSize();
		int priceRange = getPriceRange();
                selectProduct("Women", choice, priceRange);
                break;
            } else {
                System.out.println("Please select a valid option.");
            }
        }
    }

    public static void sareeOptions() {
        System.out.println("Choose a Saree type:");
        System.out.println("1. Cotton");
        System.out.println("2. Silk");
        System.out.println("3. Chiffon");
        System.out.println("4. Georgette");
        System.out.println("5. Linen");

        int sareeType = sc.nextInt();
        String sareeName = "";
        switch (sareeType) {
            case 1: sareeName = "Cotton Saree"; break;
            case 2: sareeName = "Silk Saree"; break;
            case 3: sareeName = "Chiffon Saree"; break;
            case 4: sareeName = "Georgette Saree"; break;
            case 5: sareeName = "Linen Saree"; break;
            default:
                System.out.println("Invalid selection. Returning to main menu.");
                return;
        }

        System.out.println("Choose a color:");
        System.out.println("1. Red");
        System.out.println("2. Green");
        System.out.println("3. Yellow");
        System.out.println("4. Pink");
        System.out.println("5. Blue");
        System.out.println("6. Black");
        System.out.println("7. Orange");

        int colorChoice = sc.nextInt();
        String color = "";
        switch (colorChoice) {
            case 1: color = "Red"; break;
            case 2: color = "Green"; break;
            case 3: color = "Yellow"; break;
            case 4: color = "Pink"; break;
            case 5: color = "Blue"; break;
            case 6: color = "Black"; break;
            case 7: color = "Orange"; break;
            default:
                System.out.println("Invalid color. Returning to main menu.");
                return;
        }
              }     
    
    public static void kidswearOptions() {
        int ch = 0;
        while (true) {
            System.out.println("Choose an option:");
            System.out.println("1. Boys");
            System.out.println("2. Girls");
            ch = sc.nextInt();
            if (ch == 1 || ch == 2) {
                selectAgeRange(ch == 1 ? "Boy" : "Girl");
                break;
            } else {
                System.out.println("Please select a correct category:");
            }
        }
    }

    public static void selectAgeRange(String gender) {
        int ageChoice = 0;
        while (true) {
            System.out.println("Select Age Range:");
            System.out.println("1. 2-3 years");
            System.out.println("2. 4-5 years");
            System.out.println("3. 6-7 years");
            System.out.println("4. 8-9 years");
            System.out.println("5. 10-11 years");
            System.out.println("6. 12-13 years");
            ageChoice = sc.nextInt();
            if (ageChoice >= 1 && ageChoice <= 6) {
                kidsProducts(gender, ageChoice);
                break;
            } else {
                System.out.println("Invalid selection. Please choose a valid age range.");
            }
        }
    }

    public static void kidsProducts(String gender, int ageChoice) {
        System.out.println("Choose a product");
        if (gender.equals("Boy")) {
            System.out.println("1. T-Shirt");
            System.out.println("2. Shorts");
            System.out.println("3. Rompers");
            System.out.println("4. Jeans");
            System.out.println("5. Hoodies");
            System.out.println("6. Denim shorts");
            System.out.println("7. Shirts");
            System.out.println("8. Sweaters");
            System.out.println("9. Jackets");
            System.out.println("10. Jumpsuit");
        } else if (gender.equals("Girl")) {
            System.out.println("1. T-Shirt");
            System.out.println("2. Skirts");
            System.out.println("3. Lehengas");
            System.out.println("4. Tops");
            System.out.println("5. Frocks");
            System.out.println("6. Jeggings");
            System.out.println("7. Tunics");
            System.out.println("8. Sweaters");
            System.out.println("9. Shirts");
            System.out.println("10. Nightwear");
        }
        int choice = sc.nextInt();
        if (choice >= 1 && choice <= 10) {
            int priceRange = getPriceRange();
            selectProduct(gender.equals("Boy") ? "Boys" : "Girls", choice, priceRange);
        } else {
            System.out.println("Please select a valid option.");
        }
    }
    public static void infantsOptions() {
        System.out.println("Choose an infant product:");
        System.out.println("1. Onesies");
        System.out.println("2. Rompers");
        System.out.println("3. T-Shirts");
        System.out.println("4. Pants");
        System.out.println("5. Bibs");
        System.out.println("6. Sweaters");
        System.out.println("7. Gloves");
        System.out.println("8. Baby Bedsheets");
        System.out.println("9. Baby Pillow");
        System.out.println("10. Bath towels");
        int choice = sc.nextInt();
        if (choice >= 1 && choice <= 10) {
            selectAgeInMonths();
            int priceRange = getPriceRange();
            selectProduct("Infants", choice, priceRange);
        } else {
            System.out.println("Please select a valid option.");
        }
    }

    public static void homeUtilitiesOptions() {
        System.out.println("Choose a home utility product:");
        System.out.println("1. Bedsheets");
        System.out.println("2. Pillow Covers");
        System.out.println("3. Towels");
        System.out.println("4. Curtains");
        System.out.println("5. Cushions");
        System.out.println("6. Doormats");
        System.out.println("7. Wall Decor");
        System.out.println("8. Storage Bins");
        System.out.println("9. Kitchen Towels");
        System.out.println("10. Table Cloths");
        int choice = sc.nextInt();
        if (choice >= 1 && choice <= 10) {
            int priceRange = getPriceRange();
            selectProduct("Home Utilities", choice, priceRange);
        } else {
            System.out.println("Please select a valid option.");
        }
    }

    public static void selectAgeInMonths() {
        System.out.println("Select Age Range in Months:");
        System.out.println("1. 0-3 months");
        System.out.println("2. 3-6 months");
        System.out.println("3. 6-9 months");
        System.out.println("4. 9-12 months");
        System.out.println("5. 12-18 months");
        System.out.println("6. 18-24 months");
        int ageChoice = sc.nextInt();

        if (ageChoice < 1 || ageChoice > 6) {
            System.out.println("Invalid selection. Please choose a valid age range.");
            selectAgeInMonths();
        }
    }

    public static int getPriceRange() {
        while (true) {
            System.out.println("Select Price Range:");
            System.out.println("1. Below 1000");
            System.out.println("2. 1000-2000");
            System.out.println("3. Above 2000");
            int priceRange=sc.nextInt();
            if (priceRange >= 1 && priceRange <= 3) {
                return priceRange;
            } else {
                System.out.println("Invalid price range. Please select a valid price range.");
            }
        }
    }

    public static void selectProduct(String Category, int choice, int priceRange) {
        Random rand = new Random();
        String productType = "";
       switch (choice) {
    case 1:
        productType = Category.equals("Men") ? "Shirt" 
                     : (Category.equals("Women") ? "Kurtas" 
                     : (Category.equals("Boys") ? "T-Shirt" 
                     : (Category.equals("Girls") ? "T-Shirt" 
                     : (Category.equals("Infants")? "Onesies" 
                     : "Bedsheets"))));
        break;
    case 2:
        productType = Category.equals("Men") ? "Jeans" 
                     : (Category.equals("Women") ? "Leggings" 
                     : (Category.equals("Boys") ? "Shorts" 
                     : (Category.equals("Girls") ? "Skirts" 
                     : (Category.equals("Infants") ? "Rompers" 
                     : "Pillow Covers"))));
        break;
    case 3:
        productType = Category.equals("Men") ? "T-Shirt" 
                     : (Category.equals("Women") ? "Chudidhar" 
                     : (Category.equals("Boys") ? "Rompers" 
                     : (Category.equals("Girls") ? "Lehengas" 
                     : (Category.equals("Infants") ? "T-Shirts" 
                     : "Towels"))));
        break;
    case 4:
        productType = Category.equals("Men") ? "Trousers" 
                     : (Category.equals("Women") ? "Croptops" 
                     : (Category.equals("Boys") ? "Jeans" 
                     : (Category.equals("Girls") ? "Tops" 
                     : (Category.equals("Infants") ? "Pants" 
                     : "Curtains"))));
        break;
    case 5:
        productType = Category.equals("Men") ? "Pyjama" 
                     : (Category.equals("Women") ? "Lehanga" 
                     : (Category.equals("Boys") ? "Hoodies" 
                     : (Category.equals("Girls") ? "Frocks" 
                     : (Category.equals("Infants") ? "Bibs" 
                     : "Cushions"))));
        break;
    case 6:
        productType = Category.equals("Men") ? "Dhoti" 
                     : (Category.equals("Women") ? "SweatShirts" 
                     : (Category.equals("Boys") ? "Denim Shorts" 
                     : (Category.equals("Girls") ? "Jeggings" 
                     : (Category.equals("Infants") ? "Sweaters" 
                     : "Doormats"))));
        break;
    case 7:
        productType = Category.equals("Men") ? "Sherwani" 
                     : (Category.equals("Women") ? "Jackets" 
                     : (Category.equals("Boys") ? "Shirts" 
                     : (Category.equals("Girls") ? "Tunics" 
                     : (Category.equals("Infants") ? "Gloves" 
                     : "Wall Decor"))));
        break;
    case 8:
        productType = Category.equals("Men") ? "Blazers" 
                     : (Category.equals("Women") ? "Jeans" 
                     : (Category.equals("Boys") ? "Sweaters" 
                     : (Category.equals("Girls") ? "Sweaters" 
                     : (Category.equals("Infants") ? "Baby Bedsheets" 
                     : "Storage Bins"))));
        break;
    case 9:
        productType = Category.equals("Men") ? "Sweatshirts" 
                     : (Category.equals("Women") ? "Shirts" 
                     : (Category.equals("Boys") ? "Jackets" 
                     : (Category.equals("Girls") ? "Shirts" 
                     : (Category.equals("Infants") ? "Baby pillow" 
                     : "Kitchen Towels"))));
        break;
    case 10:
        productType = Category.equals("M") ? "Kurtas" 
                     : (Category.equals("Women") ? "Nightwear" 
                     : (Category.equals("Boys") ? "Jumpsuit" 
                     : (Category.equals("Girls") ? "Nightwear" 
                     : (Category.equals("Infants") ? "Bath towels" 
                     : "Table Cloths"))));
        break;
    default:
        productType = "Saree";
        break;
}

        System.out.println("Here are 10 products in your selected price range:");
        List<Double> prices = new ArrayList<>();
        double price;

        for (int i = 1; i <= 10; i++) {
            switch (priceRange) {
                case 1: price = rand.nextInt(1000); break;
                case 2: price = 1000 + rand.nextInt(1001); break;
                case 3: price = 2000 + rand.nextInt(2001); break;
                default: price = 0; break;
            }
            prices.add(price);
            System.out.println(i + ". " + productType + " - Price: Rs." + price);

        }
            int productNo=0;
            while(productNo <1 || productNo >10)
            {
            System.out.println("Select a product number:");
            productNo = sc.nextInt();
            if (productNo < 1 || productNo >=11) {
                System.out.println("Invalid product number. Please select a valid product number.");
            }
          }
        while (true) {
            System.out.println("Enter the price of the product you selected:");
            double enteredPrice = sc.nextDouble();

            if (enteredPrice == prices.get(productNo - 1)) {
                price = enteredPrice;
                break;
            } else {
                System.out.println("Please enter the correct amount that matches the selected product's price.");
            }
        }

        
        int quantity = 0;
        while (quantity <= 0) {
            System.out.println("Enter quantity:");
            quantity = sc.nextInt();
            if (quantity <= 0) {
                System.out.println("Quantity must be greater than 0.");
            }
        }

        productList.add(new Product(productType, price, quantity));
        totalCost += price * quantity;

        System.out.println("Total cost so far: " + totalCost);
    }

    public static void selectSize() {
	while(true){
        System.out.println("Select Size:");
        System.out.println("1. S");
        System.out.println("2. M");
        System.out.println("3. L");
        System.out.println("4. XL");
        System.out.println("5. XXL");
        int size = sc.nextInt();
	
	if(size >0 && size <= 5){
		break;
	}else{
		System.out.println("Please Enter a valid size");
	}
	}

    }

    public static void placeOrder() {
        System.out.println("Enter your Name:");
        String name = sc.next();
        sc.nextLine();

	long phone;
        while (true) {
            System.out.println("Enter your Phone Number:");
            phone = sc.nextLong();
            if (phone >= 1000000000L && phone <= 9999999999L) {
                break;
            } else {
                System.out.println("Please enter a correct 10-digit mobile number.");
            }
	}
	sc.nextLine();
	
	System.out.println("Enter your Landmark:");
	String landmark=  sc.nextLine();
	
	System.out.println("Enter your Address:");
        String address = sc.nextLine();
	
	System.out.println("Enter your pincode:");
	int pincode = sc.nextInt();
	

       	int paymentMode = 0;
	while(true)
	{
        System.out.println("Select Payment Mode:");
        System.out.println("1. COD");
        System.out.println("2. UPI");
        System.out.println("3. Card Payment");
        paymentMode = sc.nextInt();
	if (paymentMode == 1) {
            System.out.println("Total cost: " + totalCost); break;
        } else if (paymentMode == 2) {
            UPIPayment.enterUPIDetails(sc, totalCost); break;
        } else if (paymentMode == 3) {             
            CardPayment.enterCardDetails(sc, totalCost); break;
        }  else{
	    System.out.println("Invalid payment..please select again");
	}
	}
	      System.out.println("\nYour order is placed successfully!");

	displayReceipt(name, phone, landmark, address, pincode, paymentMode);


        try {
            saveReceiptToFile(name, phone, landmark, address, pincode, paymentMode);
        } catch (IOException e) {
            System.out.println("Error writing receipt to file: " + e.getMessage());
        }
    }
	public static void displayReceipt(String name, long phone, String landmark, String address, int pincode, int paymentMode) {
    System.out.println("=============== RECEIPT ===============");
    System.out.println("Name                 : " + name);
    System.out.println("Phone Number         : " + phone);
    System.out.println("Landmark             : " + landmark);
    System.out.println("Address              : " + address);
    System.out.println("Pincode              : " + pincode);
    System.out.println("Products Bought      :");

    for (Product product : productList) {
        System.out.println(product);
    }

    System.out.println("Total Cost           : " + totalCost);

    switch (paymentMode) {
        case 1:
            System.out.println("Payment Mode         : COD");
            break;
        case 2:
            System.out.println("Payment Mode         : UPI");
            break;
        case 3:
            System.out.println("Payment Mode         : Card");
            break;
    }

    System.out.println("=======================================");
}


    public static void saveReceiptToFile(String name, long phone, String landmark, String address, int pincode, int paymentMode) throws IOException {
        FileWriter writer = new FileWriter("receipt.txt");

        writer.write("=============== RECEIPT ===============\n");
        writer.write("Name                 : " + name + "\n");
        writer.write("Phone Number         : " + phone + "\n");
	writer.write("Landmark             : " + landmark + "\n");
        writer.write("Address              : " + address + "\n");
	writer.write("pincode              : " + pincode + "\n");
        writer.write("Products Bought      :\n");

        for (Product product : productList) {
            writer.write(product + "\n");
        }

        writer.write("Total Cost           : " + totalCost + "\n");


        switch (paymentMode) {
            case 1:
                writer.write("Payment Mode : COD\n");
                break;
            case 2:
                writer.write("Payment Mode : UPI\n");
                break;
            case 3:
                writer.write("Payment Mode : Card\n");
                break;
        }

        writer.write("===========================\n");
        writer.close();

        System.out.println("Receipt saved to receipt.txt");
    }
}