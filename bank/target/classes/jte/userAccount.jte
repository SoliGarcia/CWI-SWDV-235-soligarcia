@import java.util.List
@import edu.cwi.Account
@import edu.cwi.User
@import edu.cwi.UserAccount

@param String userName
@param List<Account> accounts
@param List<User> customers
@param List<UserAccount> demoCustomers
@param Account account
@param UserAccount demoAccount
@param boolean isAdmin

<div>
    @if(demoAccount != null)
        <h1>Welcome, ${demoAccount.username()}</h1>
        <h2>Account details</h2>
        <dl class="row">
            <dt class="col-sm-4">Balance</dt>
            <dd class="col-sm-8">${demoAccount.formatBalance()}</dd>
        </dl>
        <a class="btn btn-primary"
           href="/account/${demoAccount.loginUsername()}/deposit">Make a deposit</a>
    @else
        <h1>Welcome, ${userName}</h1>
        @if(account == null)
            @if(isAdmin)
                <h2>Customers</h2>
                @if(customers.isEmpty())
                    <p>There are no customers yet.</p>
                @else
                    <div class="table-responsive">
                        <table class="table table-striped">
                            <thead>
                                <tr>
                                    <th scope="col">Customer ID</th>
                                    <th scope="col">Name</th>
                                    <th scope="col">Username</th>
                                    <th scope="col">Email</th>
                                </tr>
                            </thead>
                            <tbody>
                                @for(User customer : customers)
                                    <tr>
                                        <td>${customer.getId()}</td>
                                        <td>${customer.getFirstName()} ${customer.getLastName()}</td>
                                        <td>${customer.getUsername()}</td>
                                        <td>${customer.getEmail()}</td>
                                    </tr>
                                @endfor
                            </tbody>
                        </table>
                    </div>
                @endif
                @if(!demoCustomers.isEmpty())
                    <h3>Sample customers</h3>
                    <div class="table-responsive">
                        <table class="table table-striped">
                            <thead>
                                <tr>
                                    <th scope="col">Name</th>
                                    <th scope="col">Username</th>
                                    <th scope="col">Balance</th>
                                </tr>
                            </thead>
                            <tbody>
                                @for(UserAccount customer : demoCustomers)
                                    <tr>
                                        <td>${customer.username()}</td>
                                        <td>${customer.loginUsername()}</td>
                                        <td>${customer.formatBalance()}</td>
                                    </tr>
                                @endfor
                            </tbody>
                        </table>
                    </div>
                @endif
            @endif
            <h2>${isAdmin ? "Customer accounts" : "Your accounts"}</h2>
            @if(accounts.isEmpty())
                <p>${isAdmin ? "There are no customer accounts yet." : "You do not have any accounts yet."}</p>
            @else
                <div class="table-responsive">
                    <table class="table table-striped">
                        <thead>
                            <tr>
                                @if(isAdmin)
                                    <th scope="col">Customer ID</th>
                                @endif
                                <th scope="col">Account</th>
                                <th scope="col">Type</th>
                                <th scope="col">Balance</th>
                                <th scope="col">Details</th>
                            </tr>
                        </thead>
                        <tbody>
                            @for(Account listedAccount : accounts)
                                <tr>
                                    @if(isAdmin)
                                        <td>${listedAccount.getUserId()}</td>
                                    @endif
                                    <td>${listedAccount.getAccountId()}</td>
                                    <td>${listedAccount.getAccountType()}</td>
                                    <td>$${listedAccount.getBalance()}</td>
                                    <td><a href="/account/${listedAccount.getAccountId()}">View account</a></td>
                                </tr>
                            @endfor
                        </tbody>
                    </table>
                </div>
            @endif
        @else
            <h2>Account details</h2>
            <dl class="row">
                @if(isAdmin)
                    <dt class="col-sm-4">Customer ID</dt>
                    <dd class="col-sm-8">${account.getUserId()}</dd>
                @endif
                <dt class="col-sm-4">Account number</dt>
                <dd class="col-sm-8">${account.getAccountId()}</dd>
                <dt class="col-sm-4">Account type</dt>
                <dd class="col-sm-8">${account.getAccountType()}</dd>
                <dt class="col-sm-4">Balance</dt>
                <dd class="col-sm-8">$${account.getBalance()}</dd>
            </dl>
            @if(!isAdmin)
                <a class="btn btn-primary"
                   href="/account/${account.getAccountId()}/deposit">Make a deposit</a>
            @endif
        @endif
    @endif
</div>