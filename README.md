# Antrean Android (Room SQLite)

Aplikasi Android sederhana (Kotlin) untuk tabel `antrean`:

- `id_antrean` (PK, auto)
- `nomor_antrean`
- `id_perusahaan`
- `id_booking`
- `sisa_antrean`
- `id_loket`
- `qr_code`
- `estimasi_waktu`
- `tanggal_waktu`
- `batalkan` (0 aktif, 1 dibatalkan)

Tabel `perusahaan`:

- `id_perusahaan` (PK, String)
- `nama_perusahaan`
- `tipe_perusahaan`
- `telp_perusahaan`
- `email_perusahaan`
- `service_perusahaan`

Tabel `loket`:

- `id_loket` (PK, String)
- `nomor_loket`
- `id_pegawai`
- `open_status` (0 tutup, 1 buka)

Tabel `customer`:

- `id_customer` (PK, String)
- `nama_customer`
- `alamat_customer`
- `phone_customer`
- `email_customer`
- `password_customer`

Tabel `pegawai`:

- `id_pegawai` (PK, String)
- `nama_pegawai`
- `alamat_pegawai`
- `phone_pegawai`
- `email_pegawai`
- `password_pegawai`
- `jabatan_pegawai`

Tabel `login_pegawai`:

- `id_login` (PK, auto)
- `id_pegawai`
- `id_perusahaan`

Tabel `login_customer`:

- `id_login_customer` (PK, auto)
- `id_customer`
- `id_perusahaan`

## Build
- Buka folder `C:\Users\richa\antrean-android` di Android Studio, lalu Sync Gradle dan Run.
- Atau gunakan Gradle wrapper jika `gradle-wrapper.jar` tersedia (file ini repo tidak menyertakan binary jar; buat via Android Studio/`gradle wrapper`).

## Login
- `LoginActivity` adalah launcher; tab Company memakai `login_pegawai` yang di-join dengan `pegawai` (`id_pegawai` + `password_pegawai`), tab User memakai `login_customer` yang di-join dengan `customer` (`id_customer` + `password_customer`).
- Tampilan: header motif topografi, divider gelombang, palet biru lembut (aksen coral pada tombol), field password dengan toggle, **Ingat saya**, dan **Lupa sandi?**
- **Ingat saya** menyimpan sesi di `SharedPreferences`; **Lupa sandi?** menampilkan pesan hubungi administrator.

## Catatan
- Database: Room (`ticketing.db`).
- Fitur: tambah antrean, list, tombol **Batalkan** (set `batalkan=1`).
