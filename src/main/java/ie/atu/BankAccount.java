package ie.atu;

public class BankAccount {

private String accNO;
private String Name;
private double balance;
    private double deposit;
    private double withdrawal;

    public BankAccount(String accNO , String Name , double balance){
if(balance<0){
    {throw new IllegalArgumentException("Balance must be greater than 0");}
}
this.accNO=accNO;
this.Name=Name;
this.balance=balance;
}

public BankAccount(){
}


public String getAccNO(){
    return accNO;
}
public String getName(){
    return Name;
}
public double getBalance(){
    return balance;
}
public void deposit(double balance, double deposit){
        if(deposit+balance>balance){
            {throw new IllegalArgumentException("Balance increased");}
        }
        if(deposit+balance<balance){
            {throw new IllegalArgumentException("Balance decreased");}
        }

    this.balance = deposit+balance;
}
public void withdraw(double balance, double withdrawal){
        if(balance-withdrawal>balance||withdrawal==0){
            {throw new IllegalArgumentException("Cannot withdraw negative values or zero");}
        }
        if(balance-withdrawal<0){
            throw  new IllegalArgumentException("Cannot withdraw more than is in the account");
        }
        if(balance-withdrawal<balance){
            {throw new IllegalArgumentException("Balance decreased");}
        }
    this.balance = balance- this.withdrawal;
}
}
