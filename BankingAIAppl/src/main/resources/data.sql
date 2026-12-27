insert into accounts (account_number, customer_name, account_type, balance) values
    ('100001', 'Alex Morgan', 'checking', 2450.75),
    ('100002', 'Jamie Lee', 'savings', 10890.00);

insert into transactions (account_number, transaction_date, transaction_type, description, amount) values
    ('100001', '2026-12-26', 'debit', 'Grocery store', -64.20),
    ('100001', '2026-12-24', 'credit', 'Salary deposit', 1800.00),
    ('100001', '2026-12-22', 'debit', 'Electric bill', -92.15),
    ('100002', '2026-12-25', 'credit', 'Interest payment', 12.50);
