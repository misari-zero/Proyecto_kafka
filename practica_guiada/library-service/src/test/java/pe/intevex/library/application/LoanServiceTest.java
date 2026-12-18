package pe.intevex.library.application;

import org.junit.jupiter.api.Test;
import pe.intevex.library.application.port.BookRepository;
import pe.intevex.library.application.port.LoanRepository;
import pe.intevex.library.application.port.MemberRepository;
import pe.intevex.library.domain.Loan;
import pe.intevex.library.domain.LoanStatus;
import pe.intevex.library.infraestructure.persistence.InMemoryBookRepository;
import pe.intevex.library.infraestructure.persistence.InMemoryLoanRepository;
import pe.intevex.library.infraestructure.persistence.InMemoryMemberRepository;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;

class LoanServiceTest {

    @Test
    void calculaMultaAlDevolverConRetraso() {
        LoanRepository loanRepository = new InMemoryLoanRepository();
        MemberRepository memberRepository = new InMemoryMemberRepository();
        BookRepository bookRepository = new InMemoryBookRepository();
        BigDecimal finePerDay = new BigDecimal("1.50");

        Clock dec1 = Clock.fixed(LocalDate.of(2026, 12, 1).atStartOfDay(ZoneOffset.UTC).toInstant(), ZoneOffset.UTC);
        Clock dec18 = Clock.fixed(LocalDate.of(2026, 12, 18).atStartOfDay(ZoneOffset.UTC).toInstant(), ZoneOffset.UTC);

        LoanService serviceDia1 = new LoanService(loanRepository, memberRepository, bookRepository, dec1, finePerDay);
        Loan loan = serviceDia1.create("M-1", "978-0134685991");

        LoanService serviceDia18 = new LoanService(loanRepository, memberRepository, bookRepository, dec18, finePerDay);
        Loan returned = serviceDia18.returnLoan(loan.getId());

        assertThat(returned.getDueDate()).isEqualTo(LocalDate.of(2026, 12, 15));
        assertThat(returned.getReturnDate()).isEqualTo(LocalDate.of(2026, 12, 18));
        assertThat(returned.getStatus()).isEqualTo(LoanStatus.RETURNED);
        assertThat(returned.getFine()).isEqualByComparingTo("4.50");
        assertThat(bookRepository.findByIsbn("978-0134685991").orElseThrow().availableCopies()).isEqualTo(3);
    }
}