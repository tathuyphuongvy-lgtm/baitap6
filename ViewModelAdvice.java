package vn.edu.utex.admin.config;

import java.security.Principal;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/** Shared student information and navigation for all Thymeleaf views. */
@ControllerAdvice
public class ViewModelAdvice {
  private final String studentName;
  private final String studentId;
  private final String studentPhoto;

  public ViewModelAdvice(
      @Value("${app.student.name}") String studentName,
      @Value("${app.student.id}") String studentId,
      @Value("${app.student.photo}") String studentPhoto) {
    this.studentName = studentName;
    this.studentId = studentId;
    this.studentPhoto = studentPhoto;
  }

  @ModelAttribute
  public void sharedModel(Model model, Principal principal, HttpServletRequest request) {
    String path = request.getRequestURI().substring(request.getContextPath().length());
    model.addAttribute("currentPath", path);
    model.addAttribute("studentName", studentName);
    model.addAttribute("studentId", studentId);
    model.addAttribute("studentPhoto", studentPhoto);
    model.addAttribute("signedIn", principal != null);
    model.addAttribute("loginName", principal == null ? "" : principal.getName());
    model.addAttribute("admin", principal instanceof Authentication authentication
        && authentication.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
  }
}
