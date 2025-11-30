import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class GymGUI {
    // ArrayList to store both RegularMember and PremiumMember objects
    private ArrayList<GymMember> membersList;
    
    // Frame and panels
    private JFrame frame;
    private JPanel mainPanel, formPanel, buttonPanel, displayPanel;
    private JTextArea displayArea;
    
    // Text fields for input
    private JTextField idField, nameField, locationField, phoneField, emailField;
    private JTextField referralSourceField, personalTrainerField, paidAmountField;
    private JTextField removalReasonField;
    
    // Non-editable text fields
    private JTextField regularPlanPriceField, premiumPlanChargeField, discountAmountField;
    
    // Radio buttons for gender
    private JRadioButton male, female;
    private ButtonGroup choice;
    
    // ComboBoxes for dates and plan
    private JComboBox<String> selectDay, selectMonth, selectYear;
    private JComboBox<String> selectPlan;
    private JComboBox<String> msDay, msMonth, msYear;
    
    // Buttons
    private JButton addRegularMemberBtn, addPremiumMemberBtn, markAttendanceBtn, resetMemberBtn;
    private JButton deactivateMembershipBtn, activateMembershipBtn, planPriceBtn, upgradePlanBtn;
    private JButton revertRegularMemberBtn, revertPremiumMemberBtn, payDueAmountBtn, calculateDiscountAmountBtn;
    private JButton displayBtn, clearBtn, saveToFileBtn, readFromFileBtn;
    
    public GymGUI() {
        // Initialize the ArrayList
        membersList = new ArrayList<>();
        
        // Set up the JFrame
        frame = new JFrame("Gym Management System");
        frame.setSize(1000, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Create main panel with BorderLayout
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create components
        createComponents();
        
        // Add main panel to frame
        frame.add(mainPanel);
        
        // Set the frame to be visible
        frame.setVisible(true);
    }
    
    private void createComponents() {
        // Create form panel with GridBagLayout for better control
        formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Member Information"));
        
        // Create button panels
        buttonPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Actions"));
        
        // Create display panel
        displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBorder(BorderFactory.createTitledBorder("Member Information Display"));
        
        // Add components to panels
        addFormComponents();
        addButtonComponents();
        addDisplayComponents();
        
        // Add panels to main panel
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(displayPanel, BorderLayout.SOUTH);
    }
    
    private void addFormComponents() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Left column labels
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("ID:"), gbc);
        
        gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        
        gbc.gridy = 2;
        formPanel.add(new JLabel("Location:"), gbc);
        
        gbc.gridy = 3;
        formPanel.add(new JLabel("Phone:"), gbc);
        
        gbc.gridy = 4;
        formPanel.add(new JLabel("Email:"), gbc);
        
        gbc.gridy = 5;
        formPanel.add(new JLabel("Plan:"), gbc);
        
        gbc.gridy = 6;
        formPanel.add(new JLabel("Regular Plan Price:"), gbc);
        
        // Left column fields
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        idField = new JTextField(15);
        formPanel.add(idField, gbc);
        
        gbc.gridy = 1;
        nameField = new JTextField(15);
        formPanel.add(nameField, gbc);
        
        gbc.gridy = 2;
        locationField = new JTextField(15);
        formPanel.add(locationField, gbc);
        
        gbc.gridy = 3;
        phoneField = new JTextField(15);
        formPanel.add(phoneField, gbc);
        
        gbc.gridy = 4;
        emailField = new JTextField(15);
        formPanel.add(emailField, gbc);
        
        gbc.gridy = 5;
        String[] gymPlan = {"basic", "standard", "deluxe"};
        selectPlan = new JComboBox<>(gymPlan);
        // Add item listener to update plan price when plan changes
        selectPlan.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    showPlanPrice();
                }
            }
        });
        formPanel.add(selectPlan, gbc);
        
        gbc.gridy = 6;
        regularPlanPriceField = new JTextField(15);
        regularPlanPriceField.setEditable(false);
        formPanel.add(regularPlanPriceField, gbc);
        
        // Right column labels
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        formPanel.add(new JLabel("Gender:"), gbc);
        
        gbc.gridy = 1;
        formPanel.add(new JLabel("Date of Birth:"), gbc);
        
        gbc.gridy = 2;
        formPanel.add(new JLabel("Membership Start Date:"), gbc);
        
        gbc.gridy = 3;
        formPanel.add(new JLabel("Referral Source:"), gbc);
        
        gbc.gridy = 4;
        formPanel.add(new JLabel("Personal Trainer:"), gbc);
        
        gbc.gridy = 5;
        formPanel.add(new JLabel("Paid Amount:"), gbc);
        
        gbc.gridy = 6;
        formPanel.add(new JLabel("Removal Reason:"), gbc);
        
        // Right column fields
        gbc.gridx = 3;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        
        // Gender radio buttons in a panel
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        choice = new ButtonGroup();
        choice.add(male);
        choice.add(female);
        genderPanel.add(male);
        genderPanel.add(female);
        formPanel.add(genderPanel, gbc);
        
        // Date of birth panel
        gbc.gridy = 1;
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String days[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30"};
        String months[] = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        String years[] = {"1990", "1991", "1992", "1993", "1994", "1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010", "2011", "2012", "2013", "2014", "2015", "2016", "2017", "2018", "2019", "2020", "2021", "2022", "2023", "2024", "2025"};
        
        selectDay = new JComboBox<>(days);
        selectMonth = new JComboBox<>(months);
        selectYear = new JComboBox<>(years);
        
        dobPanel.add(new JLabel("Day:"));
        dobPanel.add(selectDay);
        dobPanel.add(new JLabel("Month:"));
        dobPanel.add(selectMonth);
        dobPanel.add(new JLabel("Year:"));
        dobPanel.add(selectYear);
        formPanel.add(dobPanel, gbc);
        
        gbc.gridy = 2;
        JPanel msDatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String[] msDays = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30"};
        String[] msMonths = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        String[] msYears = {"2020", "2021", "2022", "2023", "2024", "2025"};
        
        msDay = new JComboBox<>(msDays);
        msMonth = new JComboBox<>(msMonths);
        msYear = new JComboBox<>(msYears);
        
        msDatePanel.add(new JLabel("Day:"));
        msDatePanel.add(msDay);
        msDatePanel.add(new JLabel("Month:"));
        msDatePanel.add(msMonth);
        msDatePanel.add(new JLabel("Year:"));
        msDatePanel.add(msYear);
        formPanel.add(msDatePanel, gbc);
        
        gbc.gridy = 3;
        referralSourceField = new JTextField(15);
        formPanel.add(referralSourceField, gbc);
        
        gbc.gridy = 4;
        personalTrainerField = new JTextField(15);
        formPanel.add(personalTrainerField, gbc);
        
        gbc.gridy = 5;
        paidAmountField = new JTextField(15);
        formPanel.add(paidAmountField, gbc);
        
        gbc.gridy = 6;
        removalReasonField = new JTextField(15);
        formPanel.add(removalReasonField, gbc);
    }
    
    private void addButtonComponents() {
        // Create buttons
        addRegularMemberBtn = new JButton("Add Regular Member");
        addPremiumMemberBtn = new JButton("Add Premium Member");
        markAttendanceBtn = new JButton("Mark Attendance");
        resetMemberBtn = new JButton("Reset Member");
        deactivateMembershipBtn = new JButton("Deactivate Membership");
        activateMembershipBtn = new JButton("Activate Membership");
        planPriceBtn = new JButton("Plan Price");
        upgradePlanBtn = new JButton("Upgrade Plan");
        revertRegularMemberBtn = new JButton("Revert Regular Member");
        revertPremiumMemberBtn = new JButton("Revert Premium Member");
        payDueAmountBtn = new JButton("Pay Due Amount");
        calculateDiscountAmountBtn = new JButton("Calculate Discount Amount");
        displayBtn = new JButton("Display");
        clearBtn = new JButton("Clear");
        saveToFileBtn = new JButton("Save To File");
        readFromFileBtn = new JButton("Read From File");
        
        // Add buttons to panel
        buttonPanel.add(addRegularMemberBtn);
        buttonPanel.add(addPremiumMemberBtn);
        buttonPanel.add(markAttendanceBtn);
        buttonPanel.add(resetMemberBtn);
        buttonPanel.add(deactivateMembershipBtn);
        buttonPanel.add(activateMembershipBtn);
        buttonPanel.add(planPriceBtn);
        buttonPanel.add(upgradePlanBtn);
        buttonPanel.add(revertRegularMemberBtn);
        buttonPanel.add(revertPremiumMemberBtn);
        buttonPanel.add(payDueAmountBtn);
        buttonPanel.add(calculateDiscountAmountBtn);
        buttonPanel.add(displayBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(saveToFileBtn);
        buttonPanel.add(readFromFileBtn);
        
        // Add action listeners
        addActionListeners();
    }
    
    private void addDisplayComponents() {
        displayArea = new JTextArea(10, 50);
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        displayPanel.add(scrollPane, BorderLayout.CENTER);
    }
    
    private void addActionListeners() {
        // Add Regular Member button
        addRegularMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                addRegularMember();
            }
        });
        
        // Add Premium Member button
        addPremiumMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                addPremiumMember();
            }
        });
        
        // Mark Attendance button
        markAttendanceBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                markAttendance();
            }
        });
        
        // Reset Member button
        resetMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                resetMember();
            }
        });
        
        // Deactivate Membership button
        deactivateMembershipBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                deactivateMembership();
            }
        });
        
        // Activate Membership button
        activateMembershipBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                activateMembership();
            }
        });
        
        // Plan Price button
        planPriceBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                showPlanPrice();
            }
        });
        
        // Upgrade Plan button
        upgradePlanBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                upgradePlan();
            }
        });
        
        // Revert Regular Member button
        revertRegularMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                revertRegularMember();
            }
        });
        
        // Revert Premium Member button
        revertPremiumMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                revertPremiumMember();
            }
        });
        
        // Pay Due Amount button
        payDueAmountBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                payDueAmount();
            }
        });
        
        // Calculate Discount Amount button
        calculateDiscountAmountBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                calculateDiscountAmount();
            }
        });
        
        // Display button
        displayBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                displayMembers();
            }
        });
        
        // Clear button
        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                clearFields();
            }
        });
        
        // Save To File button
        saveToFileBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                saveToFile();
            }
        });
        
        // Read From File button
        readFromFileBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent) {
                readFromFile();
            }
        });
    }
    
    private void addRegularMember() {
        try {
            // Get input values
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("ID cannot be empty");
            }
            
            String name = nameField.getText();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }
            
            String location = locationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            
            // Get gender
            String gender = "";
            if (male.isSelected()) {
                gender = "Male";
            } else if (female.isSelected()) {
                gender = "Female";
            } else {
                throw new IllegalArgumentException("Please select a gender");
            }
            
            // Get DOB
            String dobDay = (String) selectDay.getSelectedItem();
            String dobMonth = (String) selectMonth.getSelectedItem();
            String dobYear = (String) selectYear.getSelectedItem();
            String dob = dobDay + "-" + dobMonth + "-" + dobYear;
            
            // Get Membership Start Date
            String msDay = (String) this.msDay.getSelectedItem();
            String msMonth = (String) this.msMonth.getSelectedItem();
            String msYear = (String) this.msYear.getSelectedItem();
            String membershipStartDate = msDay + "-" + msMonth + "-" + msYear;
            
            // Get referral source
            String referralSource = referralSourceField.getText();
            
            // Get plan
            String plan = (String) selectPlan.getSelectedItem();
            
            // Check for duplicate ID
            if (isDuplicateID(id)) {
                JOptionPane.showMessageDialog(frame, "Member ID already exists. Please use a different ID.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Create RegularMember object and add to the ArrayList
            RegularMember regularMember = new RegularMember(id, name, location, phone, email, gender, dob, membershipStartDate, referralSource, plan);
            membersList.add(regularMember);
            
            // Update display area
            updateDisplayArea("Regular Member added successfully: " + name + " (ID: " + id + ")");
            
            // Show success message
            JOptionPane.showMessageDialog(frame, "Regular Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error adding Regular Member: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addPremiumMember() {
        try {
            // Get input values
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("ID cannot be empty");
            }
            
            String name = nameField.getText();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }
            
            String location = locationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            
            // Get gender
            String gender = "";
            if (male.isSelected()) {
                gender = "Male";
            } else if (female.isSelected()) {
                gender = "Female";
            } else {
                throw new IllegalArgumentException("Please select a gender");
            }
            
            // Get DOB
            String dobDay = (String) selectDay.getSelectedItem();
            String dobMonth = (String) selectMonth.getSelectedItem();
            String dobYear = (String) selectYear.getSelectedItem();
            String dob = dobDay + "-" + dobMonth + "-" + dobYear;
            
            // Get Membership Start Date
            String msDay = (String) this.msDay.getSelectedItem();
            String msMonth = (String) this.msMonth.getSelectedItem();
            String msYear = (String) this.msYear.getSelectedItem();
            String membershipStartDate = msDay + "-" + msMonth + "-" + msYear;
            
            // Get trainer's name
            String trainerName = personalTrainerField.getText();
            if (trainerName.isEmpty()) {
                throw new IllegalArgumentException("Personal Trainer name cannot be empty for Premium Member");
            }
            
            // Check for duplicate ID
            if (isDuplicateID(id)) {
                JOptionPane.showMessageDialog(frame, "Member ID already exists. Please use a different ID.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Create PremiumMember object and add to the ArrayList
            PremiumMember premiumMember = new PremiumMember(id, name, location, phone, email, gender, dob, membershipStartDate, trainerName);
            membersList.add(premiumMember);
            
            // Update display area
            updateDisplayArea("Premium Member added successfully: " + name + " (ID: " + id + ")");
            
            // Show success message
            JOptionPane.showMessageDialog(frame, "Premium Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error adding Premium Member: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void markAttendance() {
        try {
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("Please enter a Member ID");
            }
            
            GymMember member = findMemberById(id);
            
            if (member == null) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!member.isActive()) {
                JOptionPane.showMessageDialog(frame, "Cannot mark attendance for inactive member.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            member.markAttendance();
            
            // Update display area
            updateDisplayArea("Attendance marked for: " + member.getName() + " (ID: " + id + ")");
            
            JOptionPane.showMessageDialog(frame, "Attendance marked successfully for ID " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error marking attendance: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void resetMember() {
        try {
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("Please enter a Member ID");
            }
            
            GymMember member = findMemberById(id);
            
            if (member == null) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Reset member (for example, clear attendance records)
            member.resetAttendance();
            
            // Update display area
            updateDisplayArea("Member reset: " + member.getName() + " (ID: " + id + ")");
            
            JOptionPane.showMessageDialog(frame, "Member reset successfully for ID " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error resetting member: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deactivateMembership() {
        try {
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("Please enter a Member ID");
            }
            
            GymMember member = findMemberById(id);
            
            if (member == null) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            member.deactivateMembership();
            
            // Update display area
            updateDisplayArea("Membership deactivated: " + member.getName() + " (ID: " + id + ")");
            
            JOptionPane.showMessageDialog(frame, "Membership deactivated successfully for ID " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error deactivating membership: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void activateMembership() {
        try {
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("Please enter a Member ID");
            }
            
            GymMember member = findMemberById(id);
            
            if (member == null) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            member.activateMembership();
            
            // Update display area
            updateDisplayArea("Membership activated: " + member.getName() + " (ID: " + id + ")");
            
            JOptionPane.showMessageDialog(frame, "Membership activated successfully for ID " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error activating membership: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showPlanPrice() {
        try {
            String plan = (String) selectPlan.getSelectedItem();
            double price = 0.0;
            
            switch (plan.toLowerCase()) {
                case "basic":
                    price = 1000.0;
                    break;
                case "standard":
                    price = 1500.0;
                    break;
                case "deluxe":
                    price = 2000.0;
                    break;
                default:
                    price = 0.0;
            }
            
            regularPlanPriceField.setText(String.format("$%.2f", price));
            
            // Update display area
            updateDisplayArea("Plan price for " + plan + ": $" + String.format("%.2f", price));
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error showing plan price: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void upgradePlan() {
        try {
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("Please enter a Member ID");
            }
            
            GymMember member = findMemberById(id);
            
            if (member == null) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!(member instanceof RegularMember)) {
                JOptionPane.showMessageDialog(frame, "Only Regular Members can upgrade their plan.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            RegularMember regularMember = (RegularMember) member;
            String newPlan = (String) selectPlan.getSelectedItem();
            regularMember.upgradePlan(newPlan);
            
            // Update display area
            updateDisplayArea("Plan upgraded for " + member.getName() + " (ID: " + id + ") to " + newPlan);
            
            JOptionPane.showMessageDialog(frame, "Plan upgraded successfully to " + newPlan, "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error upgrading plan: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void revertRegularMember() {
        try {
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("Please enter a Member ID");
            }
            
            String reason = removalReasonField.getText();
            if (reason.isEmpty()) {
                throw new IllegalArgumentException("Please provide a removal reason");
            }
            
            GymMember member = findMemberById(id);
            
            if (member == null) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!(member instanceof RegularMember)) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " is not a Regular Member.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Store name for display message
            String memberName = member.getName();
            
            ((RegularMember) member).revertMember(reason);
            membersList.remove(member);
            
            // Update display area
            updateDisplayArea("Regular Member reverted: " + memberName + " (ID: " + id + "). Reason: " + reason);
            
            JOptionPane.showMessageDialog(frame, "Regular Member reverted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error reverting Regular Member: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void revertPremiumMember() {
        try {
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("Please enter a Member ID");
            }
            
            String reason = removalReasonField.getText();
            if (reason.isEmpty()) {
                throw new IllegalArgumentException("Please provide a removal reason");
            }
            
            GymMember member = findMemberById(id);
            
            if (member == null) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!(member instanceof PremiumMember)) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " is not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Store name for display message
            String memberName = member.getName();
            
            ((PremiumMember) member).revertMember(reason);
            membersList.remove(member);
            
            // Update display area
            updateDisplayArea("Premium Member reverted: " + memberName + " (ID: " + id + "). Reason: " + reason);
            
            JOptionPane.showMessageDialog(frame, "Premium Member reverted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error reverting Premium Member: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void payDueAmount() {
        try {
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("Please enter a Member ID");
            }
            
            String paidAmountStr = paidAmountField.getText();
            if (paidAmountStr.isEmpty()) {
                throw new IllegalArgumentException("Please enter a paid amount");
            }
            
            double paidAmount = 0.0;
            try {
                paidAmount = Double.parseDouble(paidAmountStr);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid paid amount. Please enter a valid number.");
            }
            
            if (paidAmount <= 0) {
                throw new IllegalArgumentException("Paid amount must be greater than zero");
            }
            
            GymMember member = findMemberById(id);
            
            if (member == null) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Update display area
            updateDisplayArea("Payment of $" + String.format("%.2f", paidAmount) + " received from " + member.getName() + " (ID: " + id + ")");
            
            JOptionPane.showMessageDialog(frame, "Payment processed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error processing payment: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void calculateDiscountAmount() {
        try {
            String id = idField.getText();
            if (id.isEmpty()) {
                throw new IllegalArgumentException("Please enter a Member ID");
            }
            
            GymMember member = findMemberById(id);
            
            if (member == null) {
                JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!(member instanceof RegularMember)) {
                JOptionPane.showMessageDialog(frame, "Discount calculation is only available for Regular Members.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            RegularMember regularMember = (RegularMember) member;
            double discountAmount = regularMember.getDiscountAmount();
            
            // Update display area
            updateDisplayArea("Discount amount for " + member.getName() + " (ID: " + id + "): $" + String.format("%.2f", discountAmount));
            
            JOptionPane.showMessageDialog(frame, "Discount amount: $" + String.format("%.2f", discountAmount), "Discount Information", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error calculating discount: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void displayMembers() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("MEMBERS INFORMATION\n");
            sb.append("===================\n\n");
            
            if (membersList.isEmpty()) {
                sb.append("No members found.");
            } else {
                for (GymMember member : membersList) {
                    sb.append(member.toString());
                    sb.append("\n-----------------------------------\n\n");
                }
            }
            
            displayArea.setText(sb.toString());
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error displaying members: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        msDay.setSelectedIndex(0);
        msMonth.setSelectedIndex(0);
        msYear.setSelectedIndex(0);
        referralSourceField.setText("");
        personalTrainerField.setText("");
        paidAmountField.setText("");
        removalReasonField.setText("");
        regularPlanPriceField.setText("");
        choice.clearSelection();
        selectDay.setSelectedIndex(0);
        selectMonth.setSelectedIndex(0);
        selectYear.setSelectedIndex(0);
        selectPlan.setSelectedIndex(0);
    }
    
    private void saveToFile() {
        try {
            if (membersList.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No members to save.", "Information", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            FileOutputStream fileOut = new FileOutputStream("gym_members.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(membersList);
            out.close();
            fileOut.close();
            
            // Update display area
            updateDisplayArea("Member data saved to file: gym_members.ser");
            
            JOptionPane.showMessageDialog(frame, "Member data saved successfully to file.", "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving to file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    private void readFromFile() {
        try {
            FileInputStream fileIn = new FileInputStream("gym_members.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            membersList = (ArrayList<GymMember>) in.readObject();
            in.close();
            fileIn.close();
            
            // Update display area
            updateDisplayArea("Member data loaded from file: gym_members.ser");
            
            JOptionPane.showMessageDialog(frame, "Member data loaded successfully from file.", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            // Display the loaded members
            displayMembers();
            
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(frame, "File not found: gym_members.ser", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException | ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(frame, "Error reading from file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean isDuplicateID(String id) {
        for (GymMember member : membersList) {
            if (member.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
    
    private GymMember findMemberById(String id) {
        for (GymMember member : membersList) {
            if (member.getId().equals(id)) {
                return member;
            }
        }
        return null;
    }
    
    private void updateDisplayArea(String message) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String timestamp = sdf.format(new Date());
        
        String currentText = displayArea.getText();
        displayArea.setText(timestamp + ": " + message + "\n" + currentText);
    }
    
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and show the GUI
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new GymGUI();
            }
});
}
}