package com.luandersonlemos.verdex.seed;

import com.luandersonlemos.verdex.domain.entity.Account;
import com.luandersonlemos.verdex.domain.entity.InvestmentProduct;
import com.luandersonlemos.verdex.domain.entity.PixContact;
import com.luandersonlemos.verdex.domain.entity.Transaction;
import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.domain.entity.VirtualCard;
import com.luandersonlemos.verdex.domain.enums.TransactionCategory;
import com.luandersonlemos.verdex.domain.enums.TransactionType;
import com.luandersonlemos.verdex.repository.AccountRepository;
import com.luandersonlemos.verdex.repository.InvestmentProductRepository;
import com.luandersonlemos.verdex.repository.PixContactRepository;
import com.luandersonlemos.verdex.repository.TransactionRepository;
import com.luandersonlemos.verdex.repository.UserRepository;
import com.luandersonlemos.verdex.repository.VirtualCardRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final PixContactRepository pixContactRepository;
    private final VirtualCardRepository virtualCardRepository;
    private final InvestmentProductRepository investmentProductRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(
            UserRepository userRepository,
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            PixContactRepository pixContactRepository,
            VirtualCardRepository virtualCardRepository,
            InvestmentProductRepository investmentProductRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.pixContactRepository = pixContactRepository;
        this.virtualCardRepository = virtualCardRepository;
        this.investmentProductRepository = investmentProductRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        User user = new User();
        user.setName("Ana Silva");
        user.setFirstName("Ana");
        user.setEmail("ana.silva@email.com");
        user.setCpf("12345678901");
        user.setPixKey("ana.silva@email.com");
        user.setAvatarInitials("AS");
        user.setPasswordHash(passwordEncoder.encode("123456"));
        userRepository.save(user);

        Account account = new Account();
        account.setUser(user);
        account.setBalance(new BigDecimal("12847.63"));
        account.setSavingsGoal(new BigDecimal("15000.00"));
        account.setSavingsCurrent(new BigDecimal("8200.00"));
        accountRepository.save(account);

        seedTransaction(account, TransactionType.IN, "Salário", "Empresa Tech Ltda",
                new BigDecimal("5200.00"), TransactionCategory.RENDA, "2026-07-05T08:00:00");
        seedTransaction(account, TransactionType.OUT, "PIX enviado", "Mercado Central",
                new BigDecimal("87.40"), TransactionCategory.ALIMENTACAO, "2026-07-07T19:32:00");
        seedTransaction(account, TransactionType.OUT, "Uber", "Transporte",
                new BigDecimal("24.90"), TransactionCategory.TRANSPORTE, "2026-07-07T14:10:00");
        seedTransaction(account, TransactionType.IN, "PIX recebido", "João Mendes",
                new BigDecimal("150.00"), TransactionCategory.TRANSFERENCIA, "2026-07-06T11:45:00");
        seedTransaction(account, TransactionType.OUT, "Netflix", "Assinatura",
                new BigDecimal("55.90"), TransactionCategory.LAZER, "2026-07-04T03:00:00");
        seedTransaction(account, TransactionType.OUT, "Farmácia", "Drogaria São Lucas",
                new BigDecimal("42.30"), TransactionCategory.SAUDE, "2026-07-03T16:20:00");
        seedTransaction(account, TransactionType.IN, "Rendimento", "Verdex Reserva",
                new BigDecimal("12.87"), TransactionCategory.INVESTIMENTO, "2026-07-01T00:00:00");
        seedTransaction(account, TransactionType.OUT, "Restaurante", "Sabor & Arte",
                new BigDecimal("98.00"), TransactionCategory.ALIMENTACAO, "2026-07-02T20:15:00");

        seedContact(user, "João Mendes", "joao@email.com", "JM");
        seedContact(user, "Maria Costa", "11999887766", "MC");
        seedContact(user, "Pedro Lima", "123.456.789-00", "PL");
        seedContact(user, "Loja Tech", "loja@tech.com", "LT");

        VirtualCard card = new VirtualCard();
        card.setUser(user);
        card.setHolder("ANA SILVA");
        card.setNumber("4532123456789012");
        card.setExpiry("09/28");
        card.setBrand("Verdex");
        card.setBlocked(false);
        card.setCreditLimit(new BigDecimal("5000.00"));
        card.setUsed(new BigDecimal("1240.50"));
        virtualCardRepository.save(card);

        seedInvestment(user, "Verdex Reserva", "Renda fixa", new BigDecimal("5200.00"),
                new BigDecimal("8.42"), "100% CDI", "Baixo");
        seedInvestment(user, "CDB Banco Verdex", "CDB", new BigDecimal("2000.00"),
                new BigDecimal("3.15"), "102% CDI", "Baixo");
        seedInvestment(user, "Tesouro Selic", "Tesouro", new BigDecimal("1000.00"),
                new BigDecimal("1.30"), "Selic", "Baixo");
    }

    private void seedInvestment(
            User user,
            String name,
            String type,
            BigDecimal amount,
            BigDecimal monthlyYield,
            String rate,
            String risk
    ) {
        InvestmentProduct product = new InvestmentProduct();
        product.setUser(user);
        product.setName(name);
        product.setType(type);
        product.setAmount(amount);
        product.setMonthlyYield(monthlyYield);
        product.setRate(rate);
        product.setRisk(risk);
        investmentProductRepository.save(product);
    }

    private void seedContact(User user, String name, String pixKey, String initials) {
        PixContact contact = new PixContact();
        contact.setUser(user);
        contact.setName(name);
        contact.setPixKey(pixKey);
        contact.setInitials(initials);
        pixContactRepository.save(contact);
    }

    private void seedTransaction(
            Account account,
            TransactionType type,
            String title,
            String subtitle,
            BigDecimal amount,
            TransactionCategory category,
            String occurredAt
    ) {
        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setType(type);
        transaction.setTitle(title);
        transaction.setSubtitle(subtitle);
        transaction.setAmount(amount);
        transaction.setCategory(category);
        transaction.setOccurredAt(LocalDateTime.parse(occurredAt));
        transactionRepository.save(transaction);
    }
}
