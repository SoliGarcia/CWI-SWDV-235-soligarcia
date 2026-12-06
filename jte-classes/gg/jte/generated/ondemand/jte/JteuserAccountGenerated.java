package gg.jte.generated.ondemand.jte;
import java.util.List;
import edu.cwi.Account;
import edu.cwi.User;
import edu.cwi.UserAccount;
@SuppressWarnings("unchecked")
public final class JteuserAccountGenerated {
	public static final String JTE_NAME = "jte/userAccount.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,3,5,5,5,5,14,14,14,15,15,15,19,19,19,22,22,22,22,23,23,24,24,24,25,25,26,26,28,28,30,30,42,42,44,44,44,45,45,45,45,45,45,46,46,46,47,47,47,49,49,53,53,54,54,66,66,68,68,68,69,69,69,70,70,70,72,72,76,76,77,77,78,78,78,79,79,80,80,80,81,81,86,86,88,88,96,96,98,98,99,99,99,100,100,101,101,101,102,102,102,103,103,103,104,104,104,104,106,106,110,110,111,111,114,114,116,116,116,117,117,119,119,119,121,121,121,123,123,123,125,125,127,127,127,127,128,128,129,129,130,130,131,131,131,5,6,7,8,9,10,11,11,11,11};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, String userName, List<Account> accounts, List<User> customers, List<UserAccount> demoCustomers, Account account, UserAccount demoAccount, boolean isAdmin) {
		jteOutput.writeContent("\r\n<div>\r\n    ");
		if (demoAccount != null) {
			jteOutput.writeContent("\r\n        <h1>Welcome, ");
			jteOutput.setContext("h1", null);
			jteOutput.writeUserContent(demoAccount.username());
			jteOutput.writeContent("</h1>\r\n        <h2>Account details</h2>\r\n        <dl class=\"row\">\r\n            <dt class=\"col-sm-4\">Balance</dt>\r\n            <dd class=\"col-sm-8\">");
			jteOutput.setContext("dd", null);
			jteOutput.writeUserContent(demoAccount.formatBalance());
			jteOutput.writeContent("</dd>\r\n        </dl>\r\n        <a class=\"btn btn-primary\"\r\n           href=\"/account/");
			jteOutput.setContext("a", "href");
			jteOutput.writeUserContent(demoAccount.loginUsername());
			jteOutput.setContext("a", null);
			jteOutput.writeContent("/deposit\">Make a deposit</a>\r\n    ");
		} else {
			jteOutput.writeContent("\r\n        <h1>Welcome, ");
			jteOutput.setContext("h1", null);
			jteOutput.writeUserContent(userName);
			jteOutput.writeContent("</h1>\r\n        ");
			if (account == null) {
				jteOutput.writeContent("\r\n            ");
				if (isAdmin) {
					jteOutput.writeContent("\r\n                <h2>Customers</h2>\r\n                ");
					if (customers.isEmpty()) {
						jteOutput.writeContent("\r\n                    <p>There are no customers yet.</p>\r\n                ");
					} else {
						jteOutput.writeContent("\r\n                    <div class=\"table-responsive\">\r\n                        <table class=\"table table-striped\">\r\n                            <thead>\r\n                                <tr>\r\n                                    <th scope=\"col\">Customer ID</th>\r\n                                    <th scope=\"col\">Name</th>\r\n                                    <th scope=\"col\">Username</th>\r\n                                    <th scope=\"col\">Email</th>\r\n                                </tr>\r\n                            </thead>\r\n                            <tbody>\r\n                                ");
						for (User customer : customers) {
							jteOutput.writeContent("\r\n                                    <tr>\r\n                                        <td>");
							jteOutput.setContext("td", null);
							jteOutput.writeUserContent(customer.getId());
							jteOutput.writeContent("</td>\r\n                                        <td>");
							jteOutput.setContext("td", null);
							jteOutput.writeUserContent(customer.getFirstName());
							jteOutput.writeContent(" ");
							jteOutput.setContext("td", null);
							jteOutput.writeUserContent(customer.getLastName());
							jteOutput.writeContent("</td>\r\n                                        <td>");
							jteOutput.setContext("td", null);
							jteOutput.writeUserContent(customer.getUsername());
							jteOutput.writeContent("</td>\r\n                                        <td>");
							jteOutput.setContext("td", null);
							jteOutput.writeUserContent(customer.getEmail());
							jteOutput.writeContent("</td>\r\n                                    </tr>\r\n                                ");
						}
						jteOutput.writeContent("\r\n                            </tbody>\r\n                        </table>\r\n                    </div>\r\n                ");
					}
					jteOutput.writeContent("\r\n                ");
					if (!demoCustomers.isEmpty()) {
						jteOutput.writeContent("\r\n                    <h3>Sample customers</h3>\r\n                    <div class=\"table-responsive\">\r\n                        <table class=\"table table-striped\">\r\n                            <thead>\r\n                                <tr>\r\n                                    <th scope=\"col\">Name</th>\r\n                                    <th scope=\"col\">Username</th>\r\n                                    <th scope=\"col\">Balance</th>\r\n                                </tr>\r\n                            </thead>\r\n                            <tbody>\r\n                                ");
						for (UserAccount customer : demoCustomers) {
							jteOutput.writeContent("\r\n                                    <tr>\r\n                                        <td>");
							jteOutput.setContext("td", null);
							jteOutput.writeUserContent(customer.username());
							jteOutput.writeContent("</td>\r\n                                        <td>");
							jteOutput.setContext("td", null);
							jteOutput.writeUserContent(customer.loginUsername());
							jteOutput.writeContent("</td>\r\n                                        <td>");
							jteOutput.setContext("td", null);
							jteOutput.writeUserContent(customer.formatBalance());
							jteOutput.writeContent("</td>\r\n                                    </tr>\r\n                                ");
						}
						jteOutput.writeContent("\r\n                            </tbody>\r\n                        </table>\r\n                    </div>\r\n                ");
					}
					jteOutput.writeContent("\r\n            ");
				}
				jteOutput.writeContent("\r\n            <h2>");
				jteOutput.setContext("h2", null);
				jteOutput.writeUserContent(isAdmin ? "Customer accounts" : "Your accounts");
				jteOutput.writeContent("</h2>\r\n            ");
				if (accounts.isEmpty()) {
					jteOutput.writeContent("\r\n                <p>");
					jteOutput.setContext("p", null);
					jteOutput.writeUserContent(isAdmin ? "There are no customer accounts yet." : "You do not have any accounts yet.");
					jteOutput.writeContent("</p>\r\n            ");
				} else {
					jteOutput.writeContent("\r\n                <div class=\"table-responsive\">\r\n                    <table class=\"table table-striped\">\r\n                        <thead>\r\n                            <tr>\r\n                                ");
					if (isAdmin) {
						jteOutput.writeContent("\r\n                                    <th scope=\"col\">Customer ID</th>\r\n                                ");
					}
					jteOutput.writeContent("\r\n                                <th scope=\"col\">Account</th>\r\n                                <th scope=\"col\">Type</th>\r\n                                <th scope=\"col\">Balance</th>\r\n                                <th scope=\"col\">Details</th>\r\n                            </tr>\r\n                        </thead>\r\n                        <tbody>\r\n                            ");
					for (Account listedAccount : accounts) {
						jteOutput.writeContent("\r\n                                <tr>\r\n                                    ");
						if (isAdmin) {
							jteOutput.writeContent("\r\n                                        <td>");
							jteOutput.setContext("td", null);
							jteOutput.writeUserContent(listedAccount.getUserId());
							jteOutput.writeContent("</td>\r\n                                    ");
						}
						jteOutput.writeContent("\r\n                                    <td>");
						jteOutput.setContext("td", null);
						jteOutput.writeUserContent(listedAccount.getAccountId());
						jteOutput.writeContent("</td>\r\n                                    <td>");
						jteOutput.setContext("td", null);
						jteOutput.writeUserContent(listedAccount.getAccountType());
						jteOutput.writeContent("</td>\r\n                                    <td>$");
						jteOutput.setContext("td", null);
						jteOutput.writeUserContent(listedAccount.getBalance());
						jteOutput.writeContent("</td>\r\n                                    <td><a href=\"/account/");
						jteOutput.setContext("a", "href");
						jteOutput.writeUserContent(listedAccount.getAccountId());
						jteOutput.setContext("a", null);
						jteOutput.writeContent("\">View account</a></td>\r\n                                </tr>\r\n                            ");
					}
					jteOutput.writeContent("\r\n                        </tbody>\r\n                    </table>\r\n                </div>\r\n            ");
				}
				jteOutput.writeContent("\r\n        ");
			} else {
				jteOutput.writeContent("\r\n            <h2>Account details</h2>\r\n            <dl class=\"row\">\r\n                ");
				if (isAdmin) {
					jteOutput.writeContent("\r\n                    <dt class=\"col-sm-4\">Customer ID</dt>\r\n                    <dd class=\"col-sm-8\">");
					jteOutput.setContext("dd", null);
					jteOutput.writeUserContent(account.getUserId());
					jteOutput.writeContent("</dd>\r\n                ");
				}
				jteOutput.writeContent("\r\n                <dt class=\"col-sm-4\">Account number</dt>\r\n                <dd class=\"col-sm-8\">");
				jteOutput.setContext("dd", null);
				jteOutput.writeUserContent(account.getAccountId());
				jteOutput.writeContent("</dd>\r\n                <dt class=\"col-sm-4\">Account type</dt>\r\n                <dd class=\"col-sm-8\">");
				jteOutput.setContext("dd", null);
				jteOutput.writeUserContent(account.getAccountType());
				jteOutput.writeContent("</dd>\r\n                <dt class=\"col-sm-4\">Balance</dt>\r\n                <dd class=\"col-sm-8\">$");
				jteOutput.setContext("dd", null);
				jteOutput.writeUserContent(account.getBalance());
				jteOutput.writeContent("</dd>\r\n            </dl>\r\n            ");
				if (!isAdmin) {
					jteOutput.writeContent("\r\n                <a class=\"btn btn-primary\"\r\n                   href=\"/account/");
					jteOutput.setContext("a", "href");
					jteOutput.writeUserContent(account.getAccountId());
					jteOutput.setContext("a", null);
					jteOutput.writeContent("/deposit\">Make a deposit</a>\r\n            ");
				}
				jteOutput.writeContent("\r\n        ");
			}
			jteOutput.writeContent("\r\n    ");
		}
		jteOutput.writeContent("\r\n</div>");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		String userName = (String)params.get("userName");
		List<Account> accounts = (List<Account>)params.get("accounts");
		List<User> customers = (List<User>)params.get("customers");
		List<UserAccount> demoCustomers = (List<UserAccount>)params.get("demoCustomers");
		Account account = (Account)params.get("account");
		UserAccount demoAccount = (UserAccount)params.get("demoAccount");
		boolean isAdmin = (boolean)params.get("isAdmin");
		render(jteOutput, jteHtmlInterceptor, userName, accounts, customers, demoCustomers, account, demoAccount, isAdmin);
	}
}
