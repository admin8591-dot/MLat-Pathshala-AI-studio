package com.example.data

object Repository {
    val sampleLectures = listOf(
        Lecture(
            id = "l1",
            title = "Complete Complete Blood Count (CBC) Interpretation",
            subject = "Hematology",
            instructor = "Dr. Rajesh Sharma (Pathologist)",
            duration = "45 mins",
            videoUrl = "https://www.youtube.com/watch?v=sample1",
            description = "Learn how to analyze hemoglobin, WBC differentials, platelet indices, and identify anemia and leukemia markers."
        ),
        Lecture(
            id = "l2",
            title = "Liver Function Tests (LFT) & Clinical Correlation",
            subject = "Clinical Biochemistry",
            instructor = "Prof. Anjali Verma",
            duration = "52 mins",
            videoUrl = "https://www.youtube.com/watch?v=sample2",
            description = "Detailed breakdown of serum bilirubin, SGOT, SGPT, ALP, and protein fractions in liver pathologies."
        ),
        Lecture(
            id = "l3",
            title = "Gram Staining & Bacterial Identification Techniques",
            subject = "Microbiology",
            instructor = "Dr. S. K. Gupta",
            duration = "38 mins",
            videoUrl = "https://www.youtube.com/watch?v=sample3",
            description = "Master Gram positive vs Gram negative bacteria morphology, culture media preparation, and isolation."
        ),
        Lecture(
            id = "l4",
            title = "Blood Grouping Systems (ABO & Rh typing) & Crossmatching",
            subject = "Blood Bank",
            instructor = "Dr. Priya Nair",
            duration = "50 mins",
            videoUrl = "https://www.youtube.com/watch?v=sample4",
            description = "Understand forward and reverse grouping, Coombs test (direct & indirect), and transfusion safety protocols."
        ),
        Lecture(
            id = "l5",
            title = "Histopathology Tissue Processing & Microtomy",
            subject = "Histopathology",
            instructor = "Dr. R. K. Varma",
            duration = "60 mins",
            videoUrl = "https://www.youtube.com/watch?v=sample5",
            description = "Step-by-step guide to fixation, dehydration, clearing, embedding, sectioning, and H&E staining."
        )
    )

    val samplePyqs = listOf(
        PyqPaper(
            id = "pyq1",
            year = "2025",
            title = "B.Sc. / DMLT Final Exam - Hematology & Blood Bank",
            subject = "Hematology",
            totalQuestions = 5,
            questions = listOf(
                PyqQuestion(
                    question = "Which anticoagulant is preferred for routine hematological tests (CBC)?",
                    options = listOf("Sodium Citrate", "EDTA", "Heparin", "Sodium Fluoride"),
                    correctAnswerIndex = 1,
                    explanation = "EDTA (Ethylenediaminetetraacetic acid) chelates calcium without altering cellular morphology, making it ideal for CBC."
                ),
                PyqQuestion(
                    question = "Normal bleeding time (BT) by Duke's method is:",
                    options = listOf("1-3 minutes", "5-10 minutes", "10-15 minutes", "15-20 minutes"),
                    correctAnswerIndex = 0,
                    explanation = "Duke's bleeding time normal range is typically 1 to 3 minutes."
                ),
                PyqQuestion(
                    question = "Universal donor blood group for packed RBCs is:",
                    options = listOf("A positive", "AB positive", "O negative", "B positive"),
                    correctAnswerIndex = 2,
                    explanation = "O negative red blood cells lack A, B, and Rh antigens, minimizing transfusion reactions."
                ),
                PyqQuestion(
                    question = "Which stain is used for Reticulocyte count?",
                    options = listOf("Leishman stain", "New Methylene Blue", "Gram stain", "Acid Fast stain"),
                    correctAnswerIndex = 1,
                    explanation = "New Methylene Blue or Brilliant Cresyl Blue precipitates residual RNA in reticulocytes."
                ),
                PyqQuestion(
                    question = "Crenation of RBCs occurs in which solution?",
                    options = listOf("Hypotonic saline", "Isotonic saline", "Hypertonic saline", "Distilled water"),
                    correctAnswerIndex = 2,
                    explanation = "In hypertonic solutions, water leaves the RBCs, causing shrinkage and crenation."
                )
            )
        ),
        PyqPaper(
            id = "pyq2",
            year = "2024",
            title = "DMLT First Year - Clinical Biochemistry & Microbiology",
            subject = "Biochemistry",
            totalQuestions = 3,
            questions = listOf(
                PyqQuestion(
                    question = "Normal fasting blood glucose level (FBS) in venous plasma is:",
                    options = listOf("70-99 mg/dL", "120-150 mg/dL", "160-200 mg/dL", "50-60 mg/dL"),
                    correctAnswerIndex = 0,
                    explanation = "Normal fasting blood sugar is between 70 and 99 mg/dL."
                ),
                PyqQuestion(
                    question = "Biuret test is used for estimation of:",
                    options = listOf("Glucose", "Total Proteins", "Cholesterol", "Uric Acid"),
                    correctAnswerIndex = 1,
                    explanation = "Biuret test detects peptide bonds in proteins, producing a violet color complex."
                ),
                PyqQuestion(
                    question = "Enzyme elevated in acute myocardial infarction (AMI) and cardiac damage is:",
                    options = listOf("Amylase", "Acid phosphatase", "Troponin & CK-MB", "Lipase"),
                    correctAnswerIndex = 2,
                    explanation = "Troponin T/I and CK-MB are primary biomarkers for myocardial infarction."
                )
            )
        )
    )

    val sampleNotes = listOf(
        StudyNote("n1", "Complete Hematology Handbooks & Atlases", "Hematology", "Semester 1", "12.4 MB", 145),
        StudyNote("n2", "Clinical Biochemistry Reagents & Calculations", "Biochemistry", "Semester 2", "8.1 MB", 98),
        StudyNote("n3", "Medical Microbiology Atlas of Pathogenic Bacteria", "Microbiology", "Semester 3", "24.5 MB", 210),
        StudyNote("n4", "Blood Banking & Immunohematology Manual", "Blood Bank", "Semester 2", "10.2 MB", 112),
        StudyNote("n5", "Histopathology & Cytology Technicians Guide", "Histopathology", "Semester 4", "15.8 MB", 165)
    )

    val sampleQuizzes = listOf(
        Quiz(
            id = "q1",
            title = "General Laboratory Safety & Equipment Quiz",
            subject = "General Lab",
            questionCount = 3,
            questions = listOf(
                QuizQuestion(
                    id = 1,
                    question = "What is the primary function of an Autoclave?",
                    options = listOf("Freezing samples", "Sterilization using pressurized steam", "Centrifugation of blood", "Incubation of cultures"),
                    correctIndex = 1,
                    explanation = "Autoclave uses steam under pressure (121°C at 15 psi) to destroy all microorganisms."
                ),
                QuizQuestion(
                    id = 2,
                    question = "RPM stands for in centrifugation:",
                    options = listOf("Revolutions Per Minute", "Relative Plasma Mass", "Rate Per Molecule", "Respiration Per Minute"),
                    correctIndex = 0,
                    explanation = "RPM measures the rotational speed of a centrifuge rotor."
                ),
                QuizQuestion(
                    id = 3,
                    question = "Which class of fire extinguisher is used for electrical fires?",
                    options = listOf("Class A", "Class B", "Class C / CO2", "Class D"),
                    correctIndex = 2,
                    explanation = "Class C / CO2 extinguishers are safe for energized electrical equipment."
                )
            )
        ),
        Quiz(
            id = "q2",
            title = "Advanced Hematology & Anemia Diagnostics",
            subject = "Hematology",
            questionCount = 3,
            questions = listOf(
                QuizQuestion(
                    id = 1,
                    question = "Microcytic hypochromic anemia is typically caused by:",
                    options = listOf("Vitamin B12 deficiency", "Iron deficiency anemia", "Folate deficiency", "Hemolytic anemia"),
                    correctIndex = 1,
                    explanation = "Iron deficiency leads to smaller (microcytic) and paler (hypochromic) red blood cells."
                ),
                QuizQuestion(
                    id = 2,
                    question = "Reed-Sternberg cells are diagnostic hallmark of:",
                    options = listOf("Multiple Myeloma", "Hodgkin Lymphoma", "Acute Myeloid Leukemia", "CML"),
                    correctIndex = 1,
                    explanation = "Binucleated Reed-Sternberg cells with prominent nucleoli characterize Hodgkin Lymphoma."
                ),
                QuizQuestion(
                    id = 3,
                    question = "Normal platelet count range is:",
                    options = listOf("50,000 - 100,000 / µL", "150,000 - 450,000 / µL", "500,000 - 800,000 / µL", "10,000 - 50,000 / µL"),
                    correctIndex = 1,
                    explanation = "Normal adult platelet count is between 1.5 to 4.5 lakh / microliter."
                )
            )
        )
    )
}
