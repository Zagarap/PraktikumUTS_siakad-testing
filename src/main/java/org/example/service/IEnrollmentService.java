package org.example.service;

import org.example.exception.*;
import org.example.model.Enrollment;

/**
 * Interface untuk kontrak layanan Enrollment
 * Digunakan sebagai basis untuk STUB dan MOCK
 */
public interface IEnrollmentService {

    /**
     * Mendaftarkan mahasiswa ke mata kuliah
     *
     * @param studentId ID mahasiswa
     * @param courseCode Kode mata kuliah
     * @return Enrollment object jika berhasil
     * @throws StudentNotFoundException jika mahasiswa tidak ditemukan
     * @throws EnrollmentException jika mahasiswa di-suspend
     * @throws CourseNotFoundException jika mata kuliah tidak ditemukan
     * @throws CourseFullException jika mata kuliah sudah penuh
     * @throws PrerequisiteNotMetException jika prasyarat tidak terpenuhi
     */
    Enrollment enrollCourse(String studentId, String courseCode)
            throws StudentNotFoundException, EnrollmentException,
            CourseNotFoundException, CourseFullException,
            PrerequisiteNotMetException;

    /**
     * Validasi batas SKS yang boleh diambil mahasiswa
     *
     * @param studentId ID mahasiswa
     * @param requestedCredits Jumlah SKS yang diminta
     * @return true jika SKS masih dalam batas, false jika melebihi
     * @throws StudentNotFoundException jika mahasiswa tidak ditemukan
     */
    boolean validateCreditLimit(String studentId, int requestedCredits)
            throws StudentNotFoundException;

    /**
     * Drop (membatalkan) mata kuliah yang sudah didaftarkan
     *
     * @param studentId ID mahasiswa
     * @param courseCode Kode mata kuliah
     * @throws StudentNotFoundException jika mahasiswa tidak ditemukan
     * @throws CourseNotFoundException jika mata kuliah tidak ditemukan
     */
    void dropCourse(String studentId, String courseCode)
            throws StudentNotFoundException, CourseNotFoundException;
}
