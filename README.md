Entity Mapping:
---------------
Split Application – Microservices Flow & Database
Design
This document explains the end-to-end flow of a Splitwise-like application built using Spring Boot
Microservices. It focuses on how data moves across services and how each database table is
involved. Database connection and business logic implementation can be handled later.
Microservices Overview
1 Account Service – Manages user profile and account details.
2 Group Service – Manages groups, members, expenses, and splits.
3 Activity Service – Maintains activity feed and financial transactions.
4 Friend Service – Stores net balances between users.
Database Ownership Rule
Each microservice owns its own database. No foreign key joins across services are used. Only IDs
are shared between services for communication.
Add Expense – Complete Flow
1 User clicks 'Add Expense' from UI.
2 Request goes through API Gateway to Group Service.
3 Group Service saves expense details in EXPENSE table.
4 Group Service saves individual user shares in EXPENSE_SPLIT table.
5 Group Service notifies Activity Service about the new expense.
6 Activity Service creates ACTIVITY record for recent activity feed.
7 Activity Service creates TRANSACTION records (who owes whom).
8 Activity Service notifies Friend Service.
9 Friend Service updates FRIEND_BALANCE table with net balance.
Database Tables Involved
1 Group Service DB: groups, group_members, expenses, expense_splits,
group_monthly_summary
2 Activity Service DB: activities, transactions, settlements
3 Friend Service DB: friends, friend_balances
4 Account Service DB: users, user_settings, subscriptions
Friends & Balance Calculation Flow
Friend balances are always calculated from transactions. A positive balance means the friend owes
the user, while a negative balance means the user owes the friend. This allows quick rendering of
the Friends tab and overall balance.
Activity Screen Flow
The Activity screen is fully powered by the Activity Service. Every expense addition, settlement, or
update creates a new activity record. The UI simply reads from the ACTIVITIES table sorted by
time.
Settle Up Flow
1 User clicks 'Settle Up'.
2 Activity Service creates a settlement record.
3 Related transactions are marked as PAID.
4 Friend Service updates net balance to zero.
5 Activity Service records settlement activity.
Conclusion
This architecture ensures loose coupling, scalability, and clear responsibility separation. Each
screen in the application maps cleanly to one or more microservices, making the system easy to
maintain and extend.
