# UniGradeEngine

A Java command-line application for recording, validating, and managing academic assessments using object-oriented design principles.

## Overview

`UniGradeEngine` allows users to capture and manage module assessments—such as exams and practicals—from the terminal. It enforces strict input validation on module codes, assessment titles, and scores, handles polymorphic assessment types cleanly, and maintains an audit trail of grading activity.

## Project Structure

```text
src/
├── Assessment.java           # Base superclass defining shared fields, validation, and behavior
├── ExamAssessment.java       # Subclass representing exam-specific assessment details
├── PracticalAssessment.java  # Subclass representing practical-specific assessment details
├── GradeManager.java         # Manages collections of assessments and grade operations
├── GradeAuditLog.java        # Records and formats audit history for grade entries/changes
├── InvalidGradeException.java# Custom checked/runtime exception for invalid assessment inputs
└── UniGradeMain.java         # CLI entry point handling interactive user prompts and validation loops