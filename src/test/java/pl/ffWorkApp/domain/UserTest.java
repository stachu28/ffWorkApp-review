package pl.ffWorkApp.domain;

public class UserTest {
    static void main(String[] args) {
        testIndividualUser();
        testCompanyUser();
        testEmailValidator();
    }

    private static void testEmailValidator() {
        System.out.println("\n=== Email Validator Test ===");
        CompanyUser companyUser = new CompanyUser("companyuser1@test.com", "Company User 1",
                "Company Name", "123456");
        String wrongEmail = "wrong_email";
        System.out.println("Incorrect email: " + wrongEmail);
        try {
            companyUser.setEmail(wrongEmail);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testCompanyUser() {
        System.out.println("\n* Company User Test *");
        CompanyUser companyUser = new CompanyUser("companyuser1@test.com", "Company User 1",
                "Company Name", "123456");
        System.out.println(companyUser);
    }

    private static void testIndividualUser() {
        System.out.println("\n* Individual User Test *");
        IndividualUser notStudent = new IndividualUser("user1@test.com", "Individual User 1");
        IndividualUser student = new IndividualUser("user2@test.com", "Individual User 2", 123456);
        System.out.println("Non-student user: " + notStudent);
        System.out.println("Student user: " + student);
    }
}