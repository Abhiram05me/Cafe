package com.eatery.Cafe.Controllers;

import java.util.List;
import java.util.Optional;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.eatery.Cafe.Exception_Handling.ServiceException;
// import com.eatery.Cafe.Models.Bill;
// import com.eatery.Cafe.Services.BillService;

// @RestController
// @RequestMapping("/api/bills")
// public class BillController {

//     @Autowired
//     private BillService billService;

//     // Create a new bill
//     @PostMapping("/create")
//     public ResponseEntity<Long> createBill(@RequestBody Bill bill) {
//         try {
//             Long billId = billService.createBill(bill);
//             return ResponseEntity.status(HttpStatus.CREATED).body(billId);
//         } catch (ServiceException e) {
//             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
//         }
//     }

//     // Get a bill by ID
//     @GetMapping("/{billId}")
//     public ResponseEntity<Bill> getBillById(@PathVariable Long billId) {
//         try {
//             return billService.findBillById(billId)
//                 .map(ResponseEntity::ok)
//                 .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
//         } catch (ServiceException e) {
//             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//         }
//     }

//     // Get a bill by Order ID
//     @GetMapping("/order/{orderId}")
//     public ResponseEntity<Bill> getBillByOrderId(@PathVariable Long orderId) {
//         try {
//             return billService.findBillByOrderId(orderId)
//                 .map(ResponseEntity::ok)
//                 .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
//         } catch (ServiceException e) {
//             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//         }
//     }

//     // Update a bill
//     @PutMapping("/{billId}")
//     public ResponseEntity<String> updateBill(@PathVariable Long billId, @RequestBody Bill bill) {
//         try {
//             bill.setBillId(billId);
//             billService.updateBill(bill);
//             return ResponseEntity.ok("Bill updated successfully");
//         } catch (ServiceException e) {
//             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to update bill");
//         }
//     }

//     // Delete a bill
//     @DeleteMapping("/{billId}")
//     public ResponseEntity<String> deleteBillById(@PathVariable Long billId) {
//         try {
//             billService.deleteBillById(billId);
//             return ResponseEntity.ok("Bill deleted successfully");
//         } catch (ServiceException e) {
//             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to delete bill");
//         }
//     }

//     // Get all bills
//     @GetMapping("/all")
//     public ResponseEntity<List<Bill>> getAllBills() {
//         try {
//             return ResponseEntity.ok(billService.findAllBills());
//         } catch (ServiceException e) {
//             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
//         }
//     }
// }

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.eatery.Cafe.Models.Bill;
import com.eatery.Cafe.Services.BillService;
import com.eatery.Cafe.Services.InventoryService;

import org.springframework.web.bind.annotation.GetMapping;



@Controller
@RequestMapping("/bills")
public class BillController {

    @Autowired
    private BillService billService;

    @Autowired
    private InventoryService inventoryService;

    // POST request to generate the bill for an order
    @PreAuthorize("hasAnyRole('WAITER', 'OWNER')")
    @GetMapping("/gen/{orderId}")
    public String generateBill(@PathVariable Long orderId) {
        billService.generateBill(orderId);
        return "redirect:/bills/show/" + orderId; // Redirect to GET mapping to display the bill
    }

    // GET request to display the generated bill
    @PreAuthorize("hasAnyRole('WAITER', 'OWNER')")
    @GetMapping("/show/{orderId}")
    public String showBill(@PathVariable Long orderId, Model model) {
        Optional<Bill> optionalBill = billService.getBill(orderId);
        
        if (optionalBill.isPresent()) {
            model.addAttribute("bills", optionalBill.get());
        } else {
            model.addAttribute("error", "Bill not found."); 
        }
        
        return "bill_list"; // Thymeleaf page to display the bill
    }

    @PreAuthorize("hasAnyRole('OWNER')")
    @PostMapping("/confirmPayment/{orderId}")
    public String confirmPayment(@PathVariable Long orderId, @RequestParam String paymentMethod, RedirectAttributes redirectAttributes) {

        String message = billService.confirmPayment(orderId, paymentMethod);
        ///orderservice
        // Use RedirectAttributes to pass message to the next request
        inventoryService.updateInventoryQuantity(orderId); 
        redirectAttributes.addFlashAttribute("confirmationMessage", message);
        

        return "redirect:/dishes";
    }



    // Inner class to hold payment request data
    public static class PaymentRequest {
        private String paymentMethod;

        public String getPaymentMethod() {
            return paymentMethod;
        }

        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }
    }

    // Inner class to hold response message
    public static class ResponseMessage {
        @SuppressWarnings("unused")
        private String message;

        public ResponseMessage(String message) {
            this.message = message;
        }
    }

    @PreAuthorize("hasRole('ROLE_OWNER')")
    @GetMapping("/paid")
    public String showPaidBills(Model model) {
        List<Bill> paidBills = billService.getAllPaidBills();
        model.addAttribute("bills", paidBills); 
        return "bill_list"; 
    }

    @PreAuthorize("hasAnyRole('OWNER')")
    @GetMapping("/pending")
    public String showPendingBills(Model model) {
        List<Bill> pendingBills = billService.getAllPendingBills();
        model.addAttribute("bills", pendingBills);
        return "bill_list"; 
    }

}
