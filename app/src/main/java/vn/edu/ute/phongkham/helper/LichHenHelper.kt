package vn.edu.ute.phongkham.helper

import vn.edu.ute.phongkham.model.BacSi
import vn.edu.ute.phongkham.model.LichHen

object LichHenHelper {

    fun phiKham_2415053122129(bs: BacSi, tuoi: Int, coBaoHiem: Boolean): Long {
        if (tuoi !in 0..120) return 0L
        var tien = bs.phiKham.coerceAtLeast(0L)
        if (tuoi >= 60 || tuoi < 6) {
            tien = Math.floorDiv(tien * 50L, 100L)
        }
        if (coBaoHiem) {
            tien = Math.floorDiv(tien * 70L, 100L)
        }
        return tien
    }

    fun khungGioTrong(bs: BacSi, dsLich: List<LichHen>, ngay: String): List<String> {
        val daDat = dsLich.filter {
            it.maBacSi == bs.ma && it.ngayKham == ngay && it.trangThai != "Đã hủy"
        }.map { it.gioKham }.toSet()
        return bs.dsKhungGio.filter { it !in daDat }
    }
}