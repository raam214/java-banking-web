package com.banking.controller;

import com.banking.model.Account;
import com.banking.model.User;
import com.banking.service.AccountService;
import com.banking.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;

@Controller
public class BankingController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private UserService userService;

    private User getUser(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return null;
        return userService.findById(userId).orElse(null);
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = getUser(session);
        if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        model.addAttribute("accounts", accountService.getUserAccounts(user));
        return "dashboard";
    }

    @PostMapping("/account/create")
    public String createAccount(@RequestParam String accountType,
                                HttpSession session,
                                RedirectAttributes ra) {
        User user = getUser(session);
        if (user == null) return "redirect:/login";
        try {
            Account.AccountType type = Account.AccountType.valueOf(accountType);
            Account acc = accountService.createAccount(user, type);
            ra.addFlashAttribute("success",
                    "Account created! Number: " + acc.getAccountNumber());
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/deposit")
    public String depositPage(HttpSession session, Model model) {
        User user = getUser(session);
        if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        model.addAttribute("accounts", accountService.getUserAccounts(user));
        return "deposit";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam String accountNumber,
                          @RequestParam BigDecimal amount,
                          HttpSession session, RedirectAttributes ra) {
        User user = getUser(session);
        if (user == null) return "redirect:/login";
        try {
            accountService.deposit(accountNumber, amount);
            ra.addFlashAttribute("success",
                    "Rs. " + amount + " deposited successfully!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/deposit";
    }

    @GetMapping("/withdraw")
    public String withdrawPage(HttpSession session, Model model) {
        User user = getUser(session);
        if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        model.addAttribute("accounts", accountService.getUserAccounts(user));
        return "withdraw";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String accountNumber,
                           @RequestParam BigDecimal amount,
                           HttpSession session, RedirectAttributes ra) {
        User user = getUser(session);
        if (user == null) return "redirect:/login";
        try {
            accountService.withdraw(accountNumber, amount);
            ra.addFlashAttribute("success",
                    "Rs. " + amount + " withdrawn successfully!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/withdraw";
    }

    @GetMapping("/transfer")
    public String transferPage(HttpSession session, Model model) {
        User user = getUser(session);
        if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        model.addAttribute("accounts", accountService.getUserAccounts(user));
        return "transfer";
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String fromAccount,
                           @RequestParam String toAccount,
                           @RequestParam BigDecimal amount,
                           HttpSession session, RedirectAttributes ra) {
        User user = getUser(session);
        if (user == null) return "redirect:/login";
        try {
            accountService.transfer(fromAccount, toAccount, amount);
            ra.addFlashAttribute("success",
                    "Rs. " + amount + " transferred successfully!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/transfer";
    }

    @GetMapping("/statement")
    public String statement(@RequestParam String accountNumber,
                            HttpSession session, Model model) {
        User user = getUser(session);
        if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        model.addAttribute("transactions",
                accountService.getStatement(accountNumber));
        model.addAttribute("accountNumber", accountNumber);
        return "statement";
    }
}