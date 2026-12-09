package gr.ihu.restaurant.gui;

import com.formdev.flatlaf.FlatLightLaf;
import gr.ihu.restaurant.Threads.ConcurrencyDemo;
import gr.ihu.restaurant.dao.*;
import gr.ihu.restaurant.entity.*;
import gr.ihu.restaurant.log.AuditLog;
import gr.ihu.restaurant.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MainForm {
    private JTabbedPane navigation;
    private JTable customersTable;
    private JTable ordersTable;
    private JTable reservationsTable;
    private JTable logTable;
    private JButton customersInsert;
    private JButton customersDelete;
    private JButton reservatinosInsert;
    private JButton resPerCustomer;
    private JButton resCancel;
    private JButton ordersInsert;
    private JButton ordersDelete;
    private JButton ordersDetails;
    private JButton orderItem;
    private JButton customersSearch;
    private JTextField orderNumber;
    private JTextField itemNumber;
    private JTextField amountNumber;
    private JButton concurrencyButton;
    private JPanel mainPanel;
    private JPanel customersPage;
    private JPanel reservationsPage;
    private JPanel ordersPage;
    private JPanel concurrencyPage;
    private JPanel logPage;
    private JTable menuTable;
    private JTextField perCategoryField;
    private JButton perCategoryButton;
    private JTable restaurantTablesTable;
    private JScrollPane restaurantTablesScroll;
    private JPanel startPage;
    private JLabel restaurantTablesLabel;
    private JPanel menuPage;
    private JScrollPane menuScroll;
    private JScrollPane customersScroll;
    private JScrollPane reservationsScroll;
    private JScrollPane ordersScroll;
    private JLabel orderNumberL;
    private JLabel itemNumberL;
    private JLabel amountNumberL;
    private JScrollPane logScroll;
    private JLabel resultL;
    private RestaurantTableDAO rtDAO = new RestaurantTableDAO(HibernateUtil.getSessionFactory());
    private MenuItemDAO menuItemDAO = new MenuItemDAO(HibernateUtil.getSessionFactory());
    private CustomerDAO customerDAO = new CustomerDAO(HibernateUtil.getSessionFactory());
    private ReservationDAO reservationDAO = new ReservationDAO(HibernateUtil.getSessionFactory());
    private OrderDAO orderDAO = new OrderDAO(HibernateUtil.getSessionFactory());
    private OrderItemsDAO orderItemsDAO = new OrderItemsDAO(HibernateUtil.getSessionFactory());
    private AuditLogDAO auditLogDAO = new AuditLogDAO(HibernateUtil.getSessionFactory());;


    public MainForm() {

        //Start-Tables Tab
        DefaultTableModel tablesModel = new DefaultTableModel(
                new String[]{"Table ID", "Capacity", "Category"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        restaurantTablesTable.setModel(tablesModel);

        loadTables();

        //Menu Tab

        DefaultTableModel menuModel = new DefaultTableModel(
                new String[]{"Menu ID", "Item Name", "Category", "Price", "Stock"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        menuTable.setModel(menuModel);

        loadMenuTable(menuItemDAO.printMenu());

        perCategoryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String category = perCategoryField.getText().trim();
                if (category.isEmpty()) {
                    loadMenuTable(menuItemDAO.printMenu());
                } else {
                    loadMenuTable(menuItemDAO.filteredMenuByCategory(category));
                }
            }
        });

        DefaultTableModel customersModel = new DefaultTableModel(
                new String[]{"Customer ID", "Full Name", "Phone", "Email"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        customersTable.setModel(customersModel);
        loadCustomersTable(customerDAO.getAllCustomers());


        customersInsert.addActionListener(e -> {
            JTextField nameField = new JTextField();
            JTextField phoneField = new JTextField();
            JTextField emailField = new JTextField();
            Object[] fields = {"Ονοματεπώνυμο:", nameField, "Κινητό:", phoneField, "Email:", emailField};

            int option = JOptionPane.showConfirmDialog(mainPanel, fields, "Εγγραφή νέου πελάτη", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    Customer c = new Customer();
                    c.setFullName(nameField.getText().trim());
                    c.setCellphone(phoneField.getText().trim());
                    c.seteMail(emailField.getText().trim());
                    customerDAO.insertCustomer(c);
                    JOptionPane.showMessageDialog(mainPanel, "Η εγγραφή ολοκληρώθηκε με επιτυχία!");
                    loadCustomersTable(customerDAO.getAllCustomers());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Error: " + "Υπάρχει ήδη πελάτης με αυτό το τηλέφωνο!", "Error", JOptionPane.ERROR_MESSAGE);

                }
            }
        });


        customersDelete.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(mainPanel, "Βάλε το id πελάτη για διαγραφή:");
            if (input != null && !input.trim().isEmpty()) {
                try {
                    int id = Integer.parseInt(input.trim());
                    boolean deleted = customerDAO.deleteCustomer(id);
                    if (deleted) {
                        JOptionPane.showMessageDialog(mainPanel, "Ο πελάτης διαγράφηκε!");
                        loadCustomersTable(customerDAO.getAllCustomers());
                    } else {
                        JOptionPane.showMessageDialog(mainPanel, "Δεν υπάρχει αυτός ο κωδικός πελάτη!", "Warning", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        customersSearch.addActionListener(e -> {
            String phone = JOptionPane.showInputDialog(mainPanel, "Βάλε το κινητό τηλέφωνο προς αναζήτηση (άφησε κενό για εμφάνιση όλων):");
            if (phone != null) {
                if (phone.trim().isEmpty()) {
                    loadCustomersTable(customerDAO.getAllCustomers());
                } else {
                    Customer found = customerDAO.searchCustomer(phone.trim());
                    if (found != null) {
                        loadCustomersTable(List.of(found));
                    } else {
                        JOptionPane.showMessageDialog(mainPanel, "Δεν βρέθηκε πελάτης με αυτό το κινητό!");
                    }
                }
            }
        });

        //Reservations Tab

        DefaultTableModel reservationsModel = new DefaultTableModel(
                new String[]{"Reservation ID", "Customer ID", "Customer Name", "Table ID", "Date & Time"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        reservationsTable.setModel(reservationsModel);
        loadReservationsTable(reservationDAO.getAllReservations());


        reservatinosInsert.addActionListener(e -> {
            JTextField custIdField = new JTextField();
            JTextField tableIdField = new JTextField();
            JTextField dateTimeField = new JTextField(LocalDate.now() + " 20:30:00");
            Object[] fields = {
                    "Customer ID:", custIdField,
                    "Table ID:", tableIdField,
                    "Date & Time (yyyy-MM-dd HH:mm:ss):", dateTimeField
            };

            int option = JOptionPane.showConfirmDialog(mainPanel, fields, "Νέα κράτηση", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    Customer c = new Customer();
                    c.setCustomerId(Integer.parseInt(custIdField.getText().trim()));

                    RestaurantTable t = new RestaurantTable();
                    t.setTableId(Integer.parseInt(tableIdField.getText().trim()));

                    Reservation r = new Reservation();
                    r.setCustomer(c);
                    r.setTable(t);
                    r.setResDatetime(Timestamp.valueOf(dateTimeField.getText().trim()));

                    reservationDAO.insertReservation(r);
                    JOptionPane.showMessageDialog(mainPanel, "Η κράτηση καταχωρήθηκε με επιτυχία.");
                    loadReservationsTable(reservationDAO.getAllReservations());
                    loadTables();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Error: " + "Σφάλμα κατά την καταχώρηση κράτησης", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        resPerCustomer.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(mainPanel, "Βάλε τον κωδικό πελάτη ή άφησε κενό για την εμφάνιση όλων");
            if (input != null) {
                if (input.trim().isEmpty()) {
                    loadReservationsTable(reservationDAO.getAllReservations());
                } else {
                    try {
                        int custId = Integer.parseInt(input.trim());
                        loadReservationsTable(reservationDAO.customerReservations(custId));
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(mainPanel, "Βάλε έναν έγκυρο κωδικό πελάτη");
                    }
                }
            }
        });

        resCancel.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(mainPanel, "Δώσε τον κωδικό κράτησης για διαγραφή:");
            if (input != null && !input.trim().isEmpty()) {
                try {
                    int resId = Integer.parseInt(input.trim());
                    String msg = reservationDAO.cancelReservation(resId);
                    JOptionPane.showMessageDialog(mainPanel, msg != null ? msg : "Διαγράφηκε!");
                    loadReservationsTable(reservationDAO.getAllReservations());
                    loadTables();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Error: " + "Σφάλμα κατά την διαγραφή κράτησης", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        //Orders Tab

        DefaultTableModel ordersModel = new DefaultTableModel(
                new String[]{"ID Παραγγελίας", "ID Κράτησης", "Συνολικό Ποσό (€)", "Ημερομηνία & Ώρα"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        ordersTable.setModel(ordersModel);
        loadOrdersTable(orderDAO.getAllOrders());


        ordersInsert.addActionListener(e -> {
            JTextField resIdField = new JTextField();
            Object[] fields = {"ID Κράτησης (Reservation ID):", resIdField};

            int option = JOptionPane.showConfirmDialog(mainPanel, fields, "Νέα Παραγγελία", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    Reservation res = new Reservation();
                    res.setReservationId(Integer.parseInt(resIdField.getText().trim()));

                    Order o = new Order();
                    o.setReservation(res);
                    o.setTotal(BigDecimal.ZERO);
                    o.setResDatetime(new Timestamp(System.currentTimeMillis()));

                    orderDAO.insertOrder(o);
                    JOptionPane.showMessageDialog(mainPanel, "Η παραγγελία καταχωρήθηκε επιτυχώς!");
                    loadOrdersTable(orderDAO.getAllOrders());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Σφάλμα: " + "Δεν υπάρχει κράτηση με αυτόν τον κωδικό!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        ordersDelete.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(mainPanel, "Εισάγετε το ID της παραγγελίας προς διαγραφή:");
            if (input != null && !input.trim().isEmpty()) {
                try {
                    int orderId = Integer.parseInt(input.trim());
                    boolean deleted = orderDAO.deleteOrder(orderId);
                    if (deleted) {
                        JOptionPane.showMessageDialog(mainPanel, "Η παραγγελία διαγράφηκε επιτυχώς!");
                        loadOrdersTable(orderDAO.getAllOrders());
                    } else {
                        JOptionPane.showMessageDialog(mainPanel, "Δεν βρέθηκε παραγγελία με αυτό το ID!", "Προσοχή", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Σφάλμα: " + ex.getMessage(), "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        ordersDetails.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(mainPanel, "Εισάγετε το ID της παραγγελίας για προβολή λεπτομερειών:");
            if (input != null && !input.trim().isEmpty()) {
                try {
                    int orderId = Integer.parseInt(input.trim());
                    List<OrderItems> items = orderDAO.orderDetails(orderId);

                    if (items.isEmpty()) {
                        JOptionPane.showMessageDialog(mainPanel, "Δεν βρέθηκαν προϊόντα για την παραγγελία #" + orderId + " (ή δεν υπάρχει η παραγγελία).", "Πληροφορία", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }

                    Order order = items.get(0).getOrder();
                    StringBuilder sb = new StringBuilder();
                    sb.append("=== ΛΕΠΤΟΜΕΡΕΙΕΣ ΠΑΡΑΓΓΕΛΙΑΣ #").append(order.getOrderId()).append(" ===\n");
                    sb.append("Ημερομηνία & Ώρα: ").append(order.getOrderDatetime()).append("\n");
                    sb.append("--------------------------------------------------\n");
                    sb.append("Προϊόντα Παραγγελίας:\n");

                    for (OrderItems oi : items) {
                        sb.append(" • ")
                                .append(oi.getItem().getItem())
                                .append(" (ID: ").append(oi.getItem().getMenuId()).append(")")
                                .append("  x").append(oi.getItemQuantity())
                                .append("  ➔  ").append(oi.getItemSubtotal()).append(" €\n");
                    }

                    sb.append("--------------------------------------------------\n");
                    sb.append("ΣΥΝΟΛΙΚΟ ΠΟΣΟ ΠΑΡΑΓΓΕΛΙΑΣ: ").append(order.getTotal()).append(" €");

                    JTextArea textArea = new JTextArea(sb.toString());
                    textArea.setEditable(false);
                    JOptionPane.showMessageDialog(mainPanel, new JScrollPane(textArea), "Απόδειξη / Λεπτομέρειες Παραγγελίας", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Σφάλμα: " + ex.getMessage(), "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        orderItem.addActionListener(e -> {
            JTextField orderIdField = new JTextField();
            JTextField menuIdField = new JTextField();
            JTextField amountField = new JTextField();
            Object[] fields = {
                    "ID Παραγγελίας (Order ID):", orderIdField,
                    "ID Προϊόντος Μενού (Menu ID):", menuIdField,
                    "Ποσότητα:", amountField
            };

            int option = JOptionPane.showConfirmDialog(mainPanel, fields, "Προσθήκη Προϊόντος σε Παραγγελία", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    int orderId = Integer.parseInt(orderIdField.getText().trim());
                    int menuId = Integer.parseInt(menuIdField.getText().trim());
                    int amount = Integer.parseInt(amountField.getText().trim());

                    String msg = orderItemsDAO.orderItem(orderId, menuId, amount);
                    JOptionPane.showMessageDialog(mainPanel, msg != null ? msg : "Το προϊόν προστέθηκε στην παραγγελία!");

                    loadOrdersTable(orderDAO.getAllOrders());
                    loadMenuTable(menuItemDAO.printMenu());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Σφάλμα: " + ex.getMessage(), "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        //ConcurrencyDemo
        concurrencyButton.addActionListener(e -> {
            try {
                int myOrderId = Integer.parseInt(orderNumber.getText().trim());
                int itemId = Integer.parseInt(itemNumber.getText().trim());
                int amount = Integer.parseInt(amountNumber.getText().trim());

                int rivalOrderId = (myOrderId == 1) ? 2 : 1;

                resultL.setText("Εκτέλεση ταυτόχρονων παραγγελιών... Παρακαλώ περιμένετε...");


                Thread myThread = new Thread(new ConcurrencyDemo(
                        myOrderId, itemId, amount, 2000,
                        msg -> {
                            resultL.setText(msg);
                            loadMenuTable(menuItemDAO.printMenu());
                            loadOrdersTable(orderDAO.getAllOrders());
                        }
                ));


                Thread rivalThread = new Thread(new ConcurrencyDemo(
                        rivalOrderId, itemId, amount, 500
                ));

                myThread.start();
                rivalThread.start();

            } catch (NumberFormatException ex) {
                resultL.setText("Σφάλμα: Συμπληρώστε έγκυρους αριθμούς στα πεδία.");
            }
        });

        //AuditLog
        DefaultTableModel logModel = new DefaultTableModel(
                new String[]{"Log ID", "Πίνακας", "Ενέργεια", "Record ID", "Χρήστης", "Ημερομηνία & Ώρα"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        logTable.setModel(logModel);
        loadLogsTable();

        navigation.addChangeListener(e -> {
            if (navigation.getSelectedComponent() == logPage) {
                loadLogsTable();
            }
        });


    }




    private void loadTables() {
        DefaultTableModel model = (DefaultTableModel) restaurantTablesTable.getModel();
        model.setRowCount(0);

        List<RestaurantTable> tables = rtDAO.printTables();
        for (RestaurantTable t : tables) {
            model.addRow(new Object[]{
                    t.getTableId(),
                    t.getTableCapacity(),
                    t.getTableCategory()
            });
        }
    }


    private void loadMenuTable(List<MenuItem> items) {
        DefaultTableModel model = (DefaultTableModel) menuTable.getModel();
        model.setRowCount(0);

        for (MenuItem item : items) {
            model.addRow(new Object[]{
                    item.getMenuId(),
                    item.getItem(),
                    item.getItemCategory(),
                    item.getPrice(),
                    item.getStock()
            });
        }
    }

    private void loadCustomersTable(List<Customer> customers) {
        DefaultTableModel model = (DefaultTableModel) customersTable.getModel();
        model.setRowCount(0);

        for (Customer c : customers) {
            model.addRow(new Object[]{
                    c.getCustomerId(),
                    c.getFullName(),
                    c.getCellphone(),
                    c.geteMail()
            });
        }
    }

    private void loadReservationsTable(List<Reservation> reservations) {
        DefaultTableModel model = (DefaultTableModel) reservationsTable.getModel();
        model.setRowCount(0);

        for (Reservation r : reservations) {
            model.addRow(new Object[]{
                    r.getReservationId(),
                    r.getCustomer() != null ? r.getCustomer().getCustomerId() : "",
                    r.getCustomer() != null ? r.getCustomer().getFullName() : "",
                    r.getTable() != null ? r.getTable().getTableId() : "",
                    r.getResDatetime()
            });
        }
    }

    private void loadOrdersTable(List<Order> orders) {
        DefaultTableModel model = (DefaultTableModel) ordersTable.getModel();
        model.setRowCount(0);

        for (Order o : orders) {
            model.addRow(new Object[]{
                    o.getOrderId(),
                    o.getReservation() != null ? o.getReservation().getReservationId() : "",
                    o.getTotal(),
                    o.getOrderDatetime()
            });
        }
    }

    private void loadLogsTable() {
        DefaultTableModel model = (DefaultTableModel) logTable.getModel();
        model.setRowCount(0);

        List<AuditLog> allLogs = new ArrayList<>();
        allLogs.addAll(auditLogDAO.viewTableLog("reservations"));
        allLogs.addAll(auditLogDAO.viewTableLog("orders"));

        for (AuditLog log : allLogs) {
            model.addRow(new Object[]{
                    log.getLogId(),
                    log.getTableName(),
                    log.getAction(),
                    log.getRecordId(),
                    log.getUser(),
                    log.getChangeTime(),
            });
        }
    }







    public static void main(String[] args) {
        FlatLightLaf.setup();

        HibernateUtil.getSessionFactory();

        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            System.out.println("Connection established!");
        } catch (Exception e) {
            System.out.println("Connection failed.");
        }

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Πληροφοριακό Σύστημα Εστιατορίου");
            frame.setContentPane(new MainForm().getMainPanel());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1050, 700);
            frame.setLocationRelativeTo(null); // Ανοίγει στο κέντρο της οθόνης
            frame.setVisible(true);
        });
    }



    /*SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            System.out.println("Connection established!");
        } catch (Exception e) {
            System.out.println("Connection failed.");
        }
        ReservationDAO demo1 = new ReservationDAO(sessionFactory);
        demo1.cancelReservation(100);
        OrderItemsDAO demo2 = new OrderItemsDAO(sessionFactory);
        demo2.orderItem(1,2, 100);*/
    //AuditLogDAO logDAO = new AuditLogDAO(sessionFactory);
    //logDAO.viewTableLog("reservations");
    //demo.orderItem(1, 4, 1);
    //demo.orderItem(1, 2, 100);
    //AuditLogDAO logDAO = new AuditLogDAO(sessionFactory);
    //logDAO.viewTableLog("orders");
    //CustomerDAO demo = new CustomerDAO(sessionFactory);
    //demo.searchCustomer("6987797494");
        /*ReservationDAO demo = new ReservationDAO(sessionFactory);
        OrderDAO demo = new OrderDAO(sessionFactory);
        //RestaurantTableDAO demo = new RestaurantTableDAO(sessionFactory);
        try (Session session = sessionFactory.openSession()) {
            //demo.customerReservations(session.find(Customer.class, 5));
            //demo.reservationOrders(session.find(Reservation.class, 2));
            demo.cancelReservation(1);
        } catch (Exception e) {
            System.out.println("Connection failed.");
        }*/
        /*Thread t1 = new Thread(new ConcurrencyDemo(5, 1, 1, 500));
        Thread t2 = new Thread(new ConcurrencyDemo(6, 1, 1, 2000));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }*/

    public JPanel getMainPanel() {
        return mainPanel;
    }
}
