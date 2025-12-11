#include <iostream>
#include <string>
using namespace std;

class Account {
public:
    string name;
    int accountNumber;
    double balance;

    Account(string n, int accNo) {
        name = n;
        accountNumber = accNo;
        balance = 0;
    }

    void deposit(double amt) {
        balance += amt;
        cout << "Deposited: " << amt << "\n";
    }

    void withdraw(double amt) {
        if (amt <= balance) {
            balance -= amt;
            cout << "Withdrawn: " << amt << "\n";
        } else {
            cout << "Insufficient balance!\n";
        }
    }

    void show() {
        cout << "\n--- Account Details ---\n";
        cout << "Name: " << name << "\n";
        cout << "Account Number: " << accountNumber << "\n";
        cout << "Balance: " << balance << "\n";
    }
};

int main() {
    string name;
    int accNo, choice;
    double amt;

    cout << "Enter name: ";
    getline(cin, name);
    cout << "Enter account number: ";
    cin >> accNo;

    Account acc(name, accNo);

    while (true) {
        cout << "\n1. Deposit\n2. Withdraw\n3. View Details\n4. Exit\n";
        cout << "Enter choice: ";
        cin >> choice;

        switch (choice) {
            case 1:
                cout << "Enter amount: ";
                cin >> amt;
                acc.deposit(amt);
                break;

            case 2:
                cout << "Enter amount: ";
                cin >> amt;
                acc.withdraw(amt);
                break;

            case 3:
                acc.show();
                break;

            case 4:
                cout << "Exiting...\n";
                return 0;

            default:
                cout << "Invalid choice!\n";
        }
    }
}
