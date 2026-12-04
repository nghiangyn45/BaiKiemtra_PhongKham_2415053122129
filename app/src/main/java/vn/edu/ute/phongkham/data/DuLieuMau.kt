package vn.edu.ute.phongkham.data

import vn.edu.ute.phongkham.model.BacSi

object DuLieuMau {
    val dsBacSi: List<BacSi> = listOf(
        BacSi(
            ma = "BS129",
            hoTen = "Nguyễn Minh An",
            chuyenKhoa = "Nội tổng quát",
            phiKham = 200000L,
            dsKhungGio = listOf("08:00", "09:00", "10:00", "14:00"),
            hocVi = "ThS.BS"
        ),
        BacSi(
            ma = "BS102",
            hoTen = "Trần Thu Hà",
            chuyenKhoa = "Da liễu",
            phiKham = 250000L,
            dsKhungGio = listOf("08:30", "09:30", "15:00"),
            hocVi = "BS.CKII"
        ),
        BacSi(
            ma = "BS103",
            hoTen = "Lê Hoàng Nam",
            chuyenKhoa = "Tai Mũi Họng",
            phiKham = 300000L,
            dsKhungGio = listOf("07:30", "08:30", "10:30", "16:00"),
            hocVi = "TS.BS"
        ),
        BacSi(
            ma = "BS104",
            hoTen = "Phạm Mai Phương",
            chuyenKhoa = "Nội tổng quát",
            phiKham = 180000L,
            dsKhungGio = listOf("08:00", "10:00", "13:30", "15:30"),
            hocVi = "BS.CKI"
        )
    )
}