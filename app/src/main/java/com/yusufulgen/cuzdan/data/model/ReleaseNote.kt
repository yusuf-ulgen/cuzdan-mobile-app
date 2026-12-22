package com.yusufulgen.cuzdan.data.model

data class ReleaseNote(
    val version: String,
    val features: List<String>
)

object ReleaseNotesProvider {
    val notes = listOf(
        ReleaseNote(
            version = "1.9",
            features = listOf(
                "Android 16 uyumluluğu sağlandı.",
                "Arka plan fiyat takibinde uygulamanın kapanmasına yol açabilen sorunlar giderildi."
            )
        ),
        ReleaseNote(
            version = "1.8",
            features = listOf(
                "BIST hisse listesi güncellenerek yeni semboller ve halka arzlar eklendi.",
                "BIST sembollerinin veritabanından hatalı silinmesine neden olan kritik bir hata giderildi."
            )
        ),
        ReleaseNote(
            version = "1.7",
            features = listOf(
                "Uygulama açılır açılmaz fiyatların en güncel halinin ekrana yansıması sağlandı (Anlık Eşitleme).",
                "Arka planda kesintisiz fiyat takibi ve alarmlar için servis altyapısı (Foreground Service) entegre edildi.",
                "Telefon yeniden başlatıldığında takibin ve bildirimlerin otomatik olarak devam etmesi sağlandı (Boot Alıcısı).",
                "Batarya optimizasyonu kısıtlamaları esnetilerek arka plan bildirim kararlılığı artırıldı."
            )
        ),
        ReleaseNote(
            version = "1.6",
            features = listOf(
                "Fiyat alarmları daha kararlı çalışacak şekilde iyileştirildi.",
                "Kurduğunuz fiyat alarmlarını artık kolayca düzenleyebilir veya silebilirsiniz.",
                "Fiyat bildirimlerini kaçırmamanız için bildirim izinleri ve görünümü güncellendi.",
                "Alarmların sadece piyasaların açık olduğu saatlerde çalışması sağlanarak gereksiz bildirimlerin önüne geçildi."
            )
        ),
        ReleaseNote(
            version = "1.5",
            features = listOf(
                "Kategori bazlı bağımsız para birimi yönetimi (Para Birimi İzolasyonu) getirildi.",
                "Raporlar sayfasındaki fiyat ve portföy senkronizasyonu hataları giderildi.",
                "İşlemler (Ayarlar) sayfası ikonları dinamik vektör formatına geçirildi; hem açık hem koyu temaya tam uyumlu hale getirildi.",
                "Gereksiz kaynaklar temizlenerek uygulama boyutu hafifletildi."
            )
        ),
        ReleaseNote(
            version = "1.4",
            features = listOf(
                "Dolar/TL dönüşümündeki hatalı maliyet hesaplama ortadan kalktı."
            )
        ),
        ReleaseNote(
            version = "1.3",
            features = listOf(
                "Eldeki maliyet gösterimi eklendi.\n",
                "Döviz ve altın verilerindeki sapmalar giderildi.\n",
                "Yerel saat dilimine göre gece yarısı veri sıfırlama mantığı iyileştirildi.\n",
                "Kullanıcı arayüzünde ufak iyileştirmeler yapıldı."
            )
        )
    )
}
