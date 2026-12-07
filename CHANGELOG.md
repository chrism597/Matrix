# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## 2026.12.7

### Updated
- Added comment to all test cases in MatrixTest

## 2026.12.6

### Updated
- Added comments to all tests cases in Matrix1LTest

## 2026.11.28

### Added
- Designed a test suite for Matrix component `Matrix1LTest` for the constructors, kernel, and Standard methods and `MatrixTest` for the secondary and common methods
- Designed two different use cases for Matrix component. 'MatrixCalculator' and a 'MatrixGradebook'class that uses Matrix for its representation
  - 'MatrixCalculator allows for the user to create two matrices, and lets them choose an operation to perform on set matrices.
  - 'MatrixGradebook' keeps tracks of students' scores and uses Matrix behind the scenes to caluclate scores and sroe them.


## 2026.11.27

### Updated

- Changed 'determinant' to handle 0 x 0 matrices, every other method handles such edge cases thus the update. Is now consistent with every other method.

## 2026.11.26

## Added

- Designed kernel implementation for MAtrix component using a 2D array of doubles 'double[][]' representation with stored row and column counts

### Added

- Designed abstract class for Matrix component
- Implemented all secondary and common methods using only kernel and Standard methods

## 2026.11.25

### Added

- Designed kernel and enhanced interfaces for Matrix component

### Updated

- Changed design so matrix multiplication updates `this` instead of returning
  a new matrix as it did in the proof of concept. Now is void instead of return type Matrix
- Changed design to rename `add` and `multiply` to `matrixAddition` and
  `matrixMultiplication` for clarity
- Changed the design to include `setDimensions` in the kernel
- Changed the design to include `matrixSubtraction`, `scalarMultiplication`, `transpose`, `determinant`, `isSquare`, and `isSymmetric` as secondary methods

## 2026.11.23

### Added

- Designed a SnowbaordRider component
- Designed a Matrix component
- Designed a WorkoutLog component