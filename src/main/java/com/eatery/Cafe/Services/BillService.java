package com.eatery.Cafe.Services;

// import java.util.List;
// import java.util.Optional;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.eatery.Cafe.Exception_Handling.RepositoryException;
// import com.eatery.Cafe.Exception_Handling.ServiceException;
// import com.eatery.Cafe.Models.Bill;
// import com.eatery.Cafe.Repositories.BillRepo;

// @Service
// public class BillService {

//     @Autowired
//     private BillRepo billRepo;

//     // Create a new bill
//     public Long createBill(Bill bill) {
//         try {
//             return billRepo.createBill(bill);
//         } catch (RepositoryException e) {
//             throw new ServiceException("Failed to create the bill.", e);
//         }
//     }

//     // Get a bill by ID
//     public Optional<Bill> findBillById(Long billId) {
//         try {
//             return billRepo.findBillById(billId);
//         } catch (RepositoryException e) {
//             throw new ServiceException("Failed to retrieve the bill by ID.", e);
//         }
//     }

//     // Get a bill by Order ID
//     public Optional<Bill> findBillByOrderId(Long orderId) {
//         try {
//             return billRepo.findBillByOrderId(orderId);
//         } catch (RepositoryException e) {
//             throw new ServiceException("Failed to retrieve the bill by Order ID.", e);
//         }
//     }

//     // Update a bill
//     public void updateBill(Bill bill) {
//         try {
//             billRepo.updateBill(bill);
//         } catch (RepositoryException e) {
//             throw new ServiceException("Failed to update the bill.", e);
//         }
//     }

//     // Delete a bill by ID
//     public void deleteBillById(Long billId) {
//         try {
//             billRepo.deleteBillById(billId);
//         } catch (RepositoryException e) {
//             throw new ServiceException("Failed to delete the bill.", e);
//         }
//     }

//     // Get all bills
//     public List<Bill> findAllBills() {
//         try {
//             return billRepo.findAllBills();
//         } catch (RepositoryException e) {
//             throw new ServiceException("Failed to retrieve all bills.", e);
//         }
//     }
// }

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eatery.Cafe.Models.Bill;
import com.eatery.Cafe.Models.Order_Dish;
import com.eatery.Cafe.Repositories.BillRepo;
import com.eatery.Cafe.Repositories.DishRepo;
import com.eatery.Cafe.Repositories.OrderDishRepo;

@Service
public class BillService {

    @Autowired
    private BillRepo billRepository;

    @Autowired
    private OrderDishRepo orderDishRepository;

    @Autowired
    private DishRepo dishRepository;

    // Generate a bill based on orderId
    public void generateBill(Long orderId) {
        List<Order_Dish> orderDishes = orderDishRepository.findByOrderId(orderId);
        double totalAmount = 0.0;

        for (Order_Dish orderDish : orderDishes) {
            Long dishId = orderDish.getDishId();
            int quantity = orderDish.getQuantityOrdered();
            double price = dishRepository.findPriceByDishId(dishId);
            totalAmount += price * quantity;
        }

        // Create a Bill object
        Bill bill = new Bill();
        bill.setDate(LocalDate.now());
        bill.setTime(LocalTime.now());
        bill.setTotalAmount(totalAmount);
        bill.setOrderId(orderId);
        bill.setPaymentMethod("Cash");  // Default payment method
        bill.setPaid(false);            // Default to unpaid

        // Insert into DB
        billRepository.insertBill(bill);
    }

    // Retrieve a bill based on orderId
    public Optional<Bill> getBill(Long orderId) {
        return billRepository.findByOrderId(orderId);
    }


    public String confirmPayment(Long orderId, String paymentMethod) {
        billRepository.updateBillPayment(orderId, paymentMethod);
        return "Payment confirmed successfully!";
    }

    public List<Bill> getAllPaidBills() {
        return billRepository.findAllPaidBills(); // Fetch all paid bills
    }

    public List<Bill> getAllPendingBills() {
        return billRepository.findAllPendingBills(); // Fetch all unpaid bills
    }
}
