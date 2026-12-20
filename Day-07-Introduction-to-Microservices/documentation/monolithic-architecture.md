@'
# Monolithic Architecture – Student Management System

## Architecture Diagram

```text
                 CLIENT
                    |
                    v
          SPRING BOOT APPLICATION
                    |
       -----------------------------
       |           |        |      |
       v           v        v      v
    Student      Course   Marks  Department
    Module       Module   Module Module
       |           |        |      |
       -----------------------------
                    |
                    v
              SERVICE LAYER
                    |
                    v
             REPOSITORY LAYER
                    |
                    v
              MYSQL DATABASE