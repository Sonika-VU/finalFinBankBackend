//package com.example.demo.service;
//
//import com.example.demo.dto.LoanResponseDTO;
//import com.example.demo.entity.LoanApplication;
//import com.example.demo.repository.LoanRepository;
//import com.example.demo.exception.UnauthorizedAccessException;
//import com.example.demo.feign.CustomerClient;
//
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.SecurityContext;
//import org.springframework.security.core.context.SecurityContextHolder;
//
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class LoanServiceAdminBypassTest {
//
//    @Mock
//    private LoanRepository loanRepository;
//
//    @Mock
//    private CustomerClient customerClient;
//
//    @Mock
//    private Authentication authentication;
//
//    @Mock
//    private SecurityContext securityContext;
//
//    @InjectMocks
//    private LoanServiceImpl loanService;
//
//    @Test
//    void testGetLoanById_AsAdmin_BypassesOwnership() {
//        // Arrange
//        Long loanId = 1L;
//        String adminUser = "admin";
//        String ownerUser = "customer1";
//
//        LoanApplication loan = new LoanApplication();
//        loan.setApplicationNo(loanId);
//        loan.setUsername(ownerUser);
//
//        when(loanRepository.findById(loanId)).thenReturn(Optional.of(loan));
//
//        // Mock Security Context for Admin
//        when(securityContext.getAuthentication()).thenReturn(authentication);
//        doReturn(List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))).when(authentication).getAuthorities();
//        SecurityContextHolder.setContext(securityContext);
//
//        // Act
//        LoanResponseDTO result = loanService.getLoanById(loanId, adminUser);
//
//        // Assert
//        assertNotNull(result);
//        assertEquals(loanId, result.getApplicationNo());
//        verify(loanRepository).findById(loanId);
//    }
//
//    @Test
//    void testGetLoanById_AsNonOwnerNonAdmin_ThrowsException() {
//        // Arrange
//        Long loanId = 1L;
//        String otherUser = "otherCustomer";
//        String ownerUser = "customer1";
//
//        LoanApplication loan = new LoanApplication();
//        loan.setApplicationNo(loanId);
//        loan.setUsername(ownerUser);
//
//        when(loanRepository.findById(loanId)).thenReturn(Optional.of(loan));
//
//        // Mock Security Context for regular user
//        when(securityContext.getAuthentication()).thenReturn(authentication);
//        doReturn(List.of(new SimpleGrantedAuthority("ROLE_CUSTOMER"))).when(authentication).getAuthorities();
//        SecurityContextHolder.setContext(securityContext);
//
//        // Act & Assert
//        assertThrows(UnauthorizedAccessException.class, () -> {
//            loanService.getLoanById(loanId, otherUser);
//        });
//    }
//}
