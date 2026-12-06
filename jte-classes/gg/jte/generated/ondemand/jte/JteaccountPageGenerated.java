package gg.jte.generated.ondemand.jte;
import java.util.List;
import edu.cwi.Account;
import edu.cwi.Transaction;
import edu.cwi.User;
import edu.cwi.UserAccount;
@SuppressWarnings("unchecked")
public final class JteaccountPageGenerated {
	public static final String JTE_NAME = "jte/accountPage.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,3,4,6,6,6,6,16,16,20,20,20,20,20,20,20,20,20,20,20,6,7,8,9,10,11,12,13,14,14,14,14};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, String title, String userName, List<Account> accounts, List<User> customers, List<UserAccount> demoCustomers, Account account, List<Transaction> transactions, UserAccount demoAccount, boolean isAdmin) {
		jteOutput.writeContent("\r\n");
		gg.jte.generated.ondemand.jte.JteaccountLayoutGenerated.render(jteOutput, jteHtmlInterceptor, title, new gg.jte.html.HtmlContent() {
			public void writeTo(gg.jte.html.HtmlTemplateOutput jteOutput) {
				gg.jte.generated.ondemand.jte.JteuserAccountGenerated.render(jteOutput, jteHtmlInterceptor, userName, accounts, customers, demoCustomers, account, demoAccount, isAdmin);
			}
		}, new gg.jte.html.HtmlContent() {
			public void writeTo(gg.jte.html.HtmlTemplateOutput jteOutput) {
				gg.jte.generated.ondemand.jte.JtetransactionsListGenerated.render(jteOutput, jteHtmlInterceptor, transactions, account, demoAccount);
			}
		});
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		String title = (String)params.get("title");
		String userName = (String)params.get("userName");
		List<Account> accounts = (List<Account>)params.get("accounts");
		List<User> customers = (List<User>)params.get("customers");
		List<UserAccount> demoCustomers = (List<UserAccount>)params.get("demoCustomers");
		Account account = (Account)params.get("account");
		List<Transaction> transactions = (List<Transaction>)params.get("transactions");
		UserAccount demoAccount = (UserAccount)params.get("demoAccount");
		boolean isAdmin = (boolean)params.get("isAdmin");
		render(jteOutput, jteHtmlInterceptor, title, userName, accounts, customers, demoCustomers, account, transactions, demoAccount, isAdmin);
	}
}
