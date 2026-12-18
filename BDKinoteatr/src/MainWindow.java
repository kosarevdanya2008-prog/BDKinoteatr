import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainWindow extends JFrame {
    private DefaultTableModel moviesModel, hallsModel, staffModel, sessionsModel, ticketsModel;

    public MainWindow() {
        Database.testConnection();
        setTitle("Система управления кинотеатром");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        moviesModel = new DefaultTableModel(new String[]{"ID", "Название", "Жанр", "Длительность (мин)", "Возраст"}, 0);
        tabbedPane.addTab("Фильмы", createTabPanel("Справочник фильмов", moviesModel));

        hallsModel = new DefaultTableModel(new String[]{"ID", "Название зала", "Тип зала", "Вместимость"}, 0);
        tabbedPane.addTab("Залы", createTabPanel("Кинозалы", hallsModel));

        staffModel = new DefaultTableModel(new String[]{"ID", "Фамилия", "Имя", "Отчество", "Должность", "Телефон"}, 0);
        tabbedPane.addTab("Сотрудники", createTabPanel("Персонал кинотеатра", staffModel));

        sessionsModel = new DefaultTableModel(new String[]{"ID", "Фильм", "Зал", "Дата", "Время", "Цена (руб.)"}, 0);
        tabbedPane.addTab("Сеансы", createTabPanel("Расписание сеансов", sessionsModel));

        ticketsModel = new DefaultTableModel(new String[]{"ID", "Фильм", "Кассир", "Ряд", "Место", "Дата продажи", "Стоимость (руб.)"}, 0);
        tabbedPane.addTab("Билеты", createTabPanel("Проданные билеты", ticketsModel));

        add(tabbedPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        JButton btnRefresh = new JButton("Обновить данные");
        JButton btnExit = new JButton("Выход");

        btnRefresh.addActionListener(e -> loadAllData());
        btnExit.addActionListener(e -> System.exit(0));

        bottomPanel.add(btnRefresh);
        bottomPanel.add(btnExit);
        add(bottomPanel, BorderLayout.SOUTH);

        loadAllData();
    }

    private JPanel createTabPanel(String headerText, DefaultTableModel model) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel header = new JLabel(headerText, SwingConstants.CENTER);
        header.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(header, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        return panel;
    }

    private void loadAllData() {
        moviesModel.setRowCount(0);
        for (Movie m : new MovieDAO().getAllMovies()) {
            moviesModel.addRow(new Object[]{m.getIdMovie(), m.getTitle(), m.getGenre(), m.getDurationMin(), m.getAgeRating()});
        }

        hallsModel.setRowCount(0);
        for (Hall h : new HallDAO().getAllHalls()) {
            hallsModel.addRow(new Object[]{h.getIdHall(), h.getHallName(), h.getHallType(), h.getCapacity()});
        }

        staffModel.setRowCount(0);
        for (Staff s : new StaffDAO().getAllStaff()) {
            staffModel.addRow(new Object[]{s.getIdStaff(), s.getFam(), s.getName(), s.getOtchestvo(), s.getPosition(), s.getPhone()});
        }

        sessionsModel.setRowCount(0);
        for (Session s : new SessionDAO().getAllSessions()) {
            sessionsModel.addRow(new Object[]{s.getIdSession(), s.getMovieTitle(), s.getHallName(), s.getSessionDate(), s.getSessionTime(), s.getBasePrice()});
        }

        ticketsModel.setRowCount(0);
        for (Ticket t : new TicketDAO().getAllTickets()) {
            ticketsModel.addRow(new Object[]{t.getIdTicket(), t.getMovieTitle(), t.getCashierFam(), t.getRowNum(), t.getSeatNum(), t.getSaleDate(), t.getFinalPrice()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
