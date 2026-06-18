//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    CustomerManager  customerManager = new CustomerManager();
    customerManager.databaseManager= new OracleDatabaseManager();
    customerManager.getCustomers();

    CustomerManager  customerManager2 = new CustomerManager();
    customerManager2.databaseManager= new SqlServerDatabaseManager();
    customerManager2.getCustomers();
//Bir sisteme yeni bir özellik getirdiğinde mevcuttaki hiç bir kodu değiştiremezsin!!
    CustomerManager  customerManager3 = new CustomerManager();
    customerManager3.databaseManager= new MySqlDatabaseManager();
    customerManager3.getCustomers();




}
