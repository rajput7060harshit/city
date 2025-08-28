package com.Recurring.Proposal.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "training1")
public class ProposalEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String data_id;
    private String title;
    private String attachment;

    private String total_population_of_state_ut;
    private String total_rural_population_of_state_ut;
    private String percent_of_rural_population_state_ut;

    private String name_of_etc;
    private String financial_year;

    private String name_of_director_principal;
    private String address;
    private String mobile_number;
    private String e_mail;

    private String functional;
    private String building;

    private Integer number_of_faculty_permanent;
    private Integer number_of_faculty_contract;
    private Integer number_of_other_staff;

    private String hostel_faculty;
    private Integer number_of_seat_in_hostel;

    private Integer training_halls_number;
    private String training_halls_capacity;

    private Integer computer_lab_number;
    private String computer_lab_capacity;

    private Integer dining_halls_number;
    private String dining_halls_capacity;

    private String number_of_kitchens;
    private Integer auditorium_committee_room_number;
    private String auditorium_committee_room_capacity;

    private String remarks;

    private String type_of_grant_requested;
    private String from_funds_released_by_mord_including_state_share;
    private String from_all_other_resources;
    private String run_from_mord_state_share_funds;
    private String run_from_funds_from_various_source;

    private String installment_number;
    private String name;

    private String installment_financial_year;
    private String installment_type;

    private String type_of_faculty;
    private String pay_scale;
    private String post;
    private String faculty;
    private String proposal;

    private String end_date;
    private String total_duration;
    private String target_group;
    private String training_group;
    private String training_subject;

    private Integer number_of_trainees;
    private Double expenditure_on_training;

    private String provision_of_meal;
    private String travel_expenses;
    private String purchase_of_books;
    private String water_supply_electricity;
    private String office_contingency;
    private String salary_to_non_teaching;
    private String salary_of_core_faculty;

    private String Utilization_Certificate;
    private String Details_of_participants_trained;
    private String Attendance_sheet;
    private String Audit_Report;
    private String Certificate_from_auditor;
    private String Undertaking_from_head;
    private String No_embezzlement;
    private String Continuation_order;
    private String Proof_of_remittance;
    private String Statement_of_expenditure;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getData_id() {
        return data_id;
    }

    public void setData_id(String data_id) {
        this.data_id = data_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public String getTotal_population_of_state_ut() {
        return total_population_of_state_ut;
    }

    public void setTotal_population_of_state_ut(String total_population_of_state_ut) {
        this.total_population_of_state_ut = total_population_of_state_ut;
    }

    public String getTotal_rural_population_of_state_ut() {
        return total_rural_population_of_state_ut;
    }

    public void setTotal_rural_population_of_state_ut(String total_rural_population_of_state_ut) {
        this.total_rural_population_of_state_ut = total_rural_population_of_state_ut;
    }

    public String getPercent_of_rural_population_state_ut() {
        return percent_of_rural_population_state_ut;
    }

    public void setPercent_of_rural_population_state_ut(String percent_of_rural_population_state_ut) {
        this.percent_of_rural_population_state_ut = percent_of_rural_population_state_ut;
    }

    public String getName_of_etc() {
        return name_of_etc;
    }

    public void setName_of_etc(String name_of_etc) {
        this.name_of_etc = name_of_etc;
    }

    public String getFinancial_year() {
        return financial_year;
    }

    public void setFinancial_year(String financial_year) {
        this.financial_year = financial_year;
    }

    public String getName_of_director_principal() {
        return name_of_director_principal;
    }

    public void setName_of_director_principal(String name_of_director_principal) {
        this.name_of_director_principal = name_of_director_principal;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMobile_number() {
        return mobile_number;
    }

    public void setMobile_number(String mobile_number) {
        this.mobile_number = mobile_number;
    }

    public String getE_mail() {
        return e_mail;
    }

    public void setE_mail(String e_mail) {
        this.e_mail = e_mail;
    }

    public String getFunctional() {
        return functional;
    }

    public void setFunctional(String functional) {
        this.functional = functional;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public Integer getNumber_of_faculty_permanent() {
        return number_of_faculty_permanent;
    }

    public void setNumber_of_faculty_permanent(Integer number_of_faculty_permanent) {
        this.number_of_faculty_permanent = number_of_faculty_permanent;
    }

    public Integer getNumber_of_faculty_contract() {
        return number_of_faculty_contract;
    }

    public void setNumber_of_faculty_contract(Integer number_of_faculty_contract) {
        this.number_of_faculty_contract = number_of_faculty_contract;
    }

    public Integer getNumber_of_other_staff() {
        return number_of_other_staff;
    }

    public void setNumber_of_other_staff(Integer number_of_other_staff) {
        this.number_of_other_staff = number_of_other_staff;
    }

    public String getHostel_faculty() {
        return hostel_faculty;
    }

    public void setHostel_faculty(String hostel_faculty) {
        this.hostel_faculty = hostel_faculty;
    }

    public Integer getNumber_of_seat_in_hostel() {
        return number_of_seat_in_hostel;
    }

    public void setNumber_of_seat_in_hostel(Integer number_of_seat_in_hostel) {
        this.number_of_seat_in_hostel = number_of_seat_in_hostel;
    }

    public Integer getTraining_halls_number() {
        return training_halls_number;
    }

    public void setTraining_halls_number(Integer training_halls_number) {
        this.training_halls_number = training_halls_number;
    }

    public String getTraining_halls_capacity() {
        return training_halls_capacity;
    }

    public void setTraining_halls_capacity(String training_halls_capacity) {
        this.training_halls_capacity = training_halls_capacity;
    }

    public Integer getComputer_lab_number() {
        return computer_lab_number;
    }

    public void setComputer_lab_number(Integer computer_lab_number) {
        this.computer_lab_number = computer_lab_number;
    }

    public String getComputer_lab_capacity() {
        return computer_lab_capacity;
    }

    public void setComputer_lab_capacity(String computer_lab_capacity) {
        this.computer_lab_capacity = computer_lab_capacity;
    }

    public Integer getDining_halls_number() {
        return dining_halls_number;
    }

    public void setDining_halls_number(Integer dining_halls_number) {
        this.dining_halls_number = dining_halls_number;
    }

    public String getDining_halls_capacity() {
        return dining_halls_capacity;
    }

    public void setDining_halls_capacity(String dining_halls_capacity) {
        this.dining_halls_capacity = dining_halls_capacity;
    }

    public String getNumber_of_kitchens() {
        return number_of_kitchens;
    }

    public void setNumber_of_kitchens(String number_of_kitchens) {
        this.number_of_kitchens = number_of_kitchens;
    }

    public Integer getAuditorium_committee_room_number() {
        return auditorium_committee_room_number;
    }

    public void setAuditorium_committee_room_number(Integer auditorium_committee_room_number) {
        this.auditorium_committee_room_number = auditorium_committee_room_number;
    }

    public String getAuditorium_committee_room_capacity() {
        return auditorium_committee_room_capacity;
    }

    public void setAuditorium_committee_room_capacity(String auditorium_committee_room_capacity) {
        this.auditorium_committee_room_capacity = auditorium_committee_room_capacity;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getType_of_grant_requested() {
        return type_of_grant_requested;
    }

    public void setType_of_grant_requested(String type_of_grant_requested) {
        this.type_of_grant_requested = type_of_grant_requested;
    }

    public String getFrom_funds_released_by_mord_including_state_share() {
        return from_funds_released_by_mord_including_state_share;
    }

    public void setFrom_funds_released_by_mord_including_state_share(String from_funds_released_by_mord_including_state_share) {
        this.from_funds_released_by_mord_including_state_share = from_funds_released_by_mord_including_state_share;
    }

    public String getFrom_all_other_resources() {
        return from_all_other_resources;
    }

    public void setFrom_all_other_resources(String from_all_other_resources) {
        this.from_all_other_resources = from_all_other_resources;
    }

    public String getRun_from_mord_state_share_funds() {
        return run_from_mord_state_share_funds;
    }

    public void setRun_from_mord_state_share_funds(String run_from_mord_state_share_funds) {
        this.run_from_mord_state_share_funds = run_from_mord_state_share_funds;
    }

    public String getRun_from_funds_from_various_source() {
        return run_from_funds_from_various_source;
    }

    public void setRun_from_funds_from_various_source(String run_from_funds_from_various_source) {
        this.run_from_funds_from_various_source = run_from_funds_from_various_source;
    }

    public String getInstallment_number() {
        return installment_number;
    }

    public void setInstallment_number(String installment_number) {
        this.installment_number = installment_number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInstallment_financial_year() {
        return installment_financial_year;
    }

    public void setInstallment_financial_year(String installment_financial_year) {
        this.installment_financial_year = installment_financial_year;
    }

    public String getInstallment_type() {
        return installment_type;
    }

    public void setInstallment_type(String installment_type) {
        this.installment_type = installment_type;
    }

    public String getType_of_faculty() {
        return type_of_faculty;
    }

    public void setType_of_faculty(String type_of_faculty) {
        this.type_of_faculty = type_of_faculty;
    }

    public String getPay_scale() {
        return pay_scale;
    }

    public void setPay_scale(String pay_scale) {
        this.pay_scale = pay_scale;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public String getProposal() {
        return proposal;
    }

    public void setProposal(String proposal) {
        this.proposal = proposal;
    }

    public String getEnd_date() {
        return end_date;
    }

    public void setEnd_date(String end_date) {
        this.end_date = end_date;
    }

    public String getTotal_duration() {
        return total_duration;
    }

    public void setTotal_duration(String total_duration) {
        this.total_duration = total_duration;
    }

    public String getTarget_group() {
        return target_group;
    }

    public void setTarget_group(String target_group) {
        this.target_group = target_group;
    }

    public String getTraining_group() {
        return training_group;
    }

    public void setTraining_group(String training_group) {
        this.training_group = training_group;
    }

    public String getTraining_subject() {
        return training_subject;
    }

    public void setTraining_subject(String training_subject) {
        this.training_subject = training_subject;
    }

    public Integer getNumber_of_trainees() {
        return number_of_trainees;
    }

    public void setNumber_of_trainees(Integer number_of_trainees) {
        this.number_of_trainees = number_of_trainees;
    }

    public Double getExpenditure_on_training() {
        return expenditure_on_training;
    }

    public void setExpenditure_on_training(Double expenditure_on_training) {
        this.expenditure_on_training = expenditure_on_training;
    }

    public String getProvision_of_meal() {
        return provision_of_meal;
    }

    public void setProvision_of_meal(String provision_of_meal) {
        this.provision_of_meal = provision_of_meal;
    }

    public String getTravel_expenses() {
        return travel_expenses;
    }

    public void setTravel_expenses(String travel_expenses) {
        this.travel_expenses = travel_expenses;
    }

    public String getPurchase_of_books() {
        return purchase_of_books;
    }

    public void setPurchase_of_books(String purchase_of_books) {
        this.purchase_of_books = purchase_of_books;
    }

    public String getWater_supply_electricity() {
        return water_supply_electricity;
    }

    public void setWater_supply_electricity(String water_supply_electricity) {
        this.water_supply_electricity = water_supply_electricity;
    }

    public String getOffice_contingency() {
        return office_contingency;
    }

    public void setOffice_contingency(String office_contingency) {
        this.office_contingency = office_contingency;
    }

    public String getSalary_to_non_teaching() {
        return salary_to_non_teaching;
    }

    public void setSalary_to_non_teaching(String salary_to_non_teaching) {
        this.salary_to_non_teaching = salary_to_non_teaching;
    }

    public String getSalary_of_core_faculty() {
        return salary_of_core_faculty;
    }

    public void setSalary_of_core_faculty(String salary_of_core_faculty) {
        this.salary_of_core_faculty = salary_of_core_faculty;
    }

    public String getUtilization_Certificate() {
        return Utilization_Certificate;
    }

    public void setUtilization_Certificate(String utilization_Certificate) {
        Utilization_Certificate = utilization_Certificate;
    }

    public String getDetails_of_participants_trained() {
        return Details_of_participants_trained;
    }

    public void setDetails_of_participants_trained(String details_of_participants_trained) {
        Details_of_participants_trained = details_of_participants_trained;
    }

    public String getAttendance_sheet() {
        return Attendance_sheet;
    }

    public void setAttendance_sheet(String attendance_sheet) {
        Attendance_sheet = attendance_sheet;
    }

    public String getAudit_Report() {
        return Audit_Report;
    }

    public void setAudit_Report(String audit_Report) {
        Audit_Report = audit_Report;
    }

    public String getCertificate_from_auditor() {
        return Certificate_from_auditor;
    }

    public void setCertificate_from_auditor(String certificate_from_auditor) {
        Certificate_from_auditor = certificate_from_auditor;
    }

    public String getUndertaking_from_head() {
        return Undertaking_from_head;
    }

    public void setUndertaking_from_head(String undertaking_from_head) {
        Undertaking_from_head = undertaking_from_head;
    }

    public String getNo_embezzlement() {
        return No_embezzlement;
    }

    public void setNo_embezzlement(String no_embezzlement) {
        No_embezzlement = no_embezzlement;
    }

    public String getContinuation_order() {
        return Continuation_order;
    }

    public void setContinuation_order(String continuation_order) {
        Continuation_order = continuation_order;
    }

    public String getProof_of_remittance() {
        return Proof_of_remittance;
    }

    public void setProof_of_remittance(String proof_of_remittance) {
        Proof_of_remittance = proof_of_remittance;
    }

    public String getStatement_of_expenditure() {
        return Statement_of_expenditure;
    }

    public void setStatement_of_expenditure(String statement_of_expenditure) {
        Statement_of_expenditure = statement_of_expenditure;
    }
}
