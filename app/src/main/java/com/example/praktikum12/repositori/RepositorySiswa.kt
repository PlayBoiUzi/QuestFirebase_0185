package com.example.praktikum12.repositori

import com.example.praktikum12.modeldata.Siswa
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSiswaById(id: Long): Siswa?
    suspend fun editSiswa(siswa: Siswa)
    suspend fun deleteSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            collection.get().await().documents.map { doc ->
                Siswa(
                    id = doc.getLong("id")?.toLong() ?: 0,
                    nama = doc.getString("nama") ?: "",
                    alamat = doc.getString("alamat") ?: "",
                    telpon = doc.getString("telpon") ?: ""
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        val docRef = if (siswa.id == 0L) collection.document() else collection.document(siswa.id.toString())
        val data = hashMapOf(
            "id" to (siswa.id.takeIf { it != 0L } ?: docRef.id.hashCode().toLong()),
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        docRef.set(data).await()
    }

    override suspend fun getSiswaById(id: Long): Siswa? {
        return try {
            val snapshot = collection.whereEqualTo("id", id).get().await()
            val doc = snapshot.documents.firstOrNull()
            doc?.let {
                Siswa(
                    id = it.getLong("id")?.toLong() ?: 0,
                    nama = it.getString("nama") ?: "",
                    alamat = it.getString("alamat") ?: "",
                    telpon = it.getString("telpon") ?: ""
                )
            }
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun editSiswa(siswa: Siswa) {
        try {
            val snapshot = collection.whereEqualTo("id", siswa.id).get().await()
            val doc = snapshot.documents.firstOrNull()
            if (doc != null) {
                doc.reference.update(
                    mapOf(
                        "nama" to siswa.nama,
                        "alamat" to siswa.alamat,
                        "telpon" to siswa.telpon
                    )
                ).await()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun deleteSiswa(id: Long) {
        try {
            val snapshot = collection.whereEqualTo("id", id).get().await()
            val doc = snapshot.documents.firstOrNull()
            doc?.reference?.delete()?.await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
