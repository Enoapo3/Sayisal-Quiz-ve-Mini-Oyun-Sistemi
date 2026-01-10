🛠 Git ve Terminal Temel Notları
Bu notlar, terminal (komut satırı) kullanımı ve Git versiyon kontrol sistemi temel komutlarını içerir.

1. Terminal (Komut Satırı) Temelleri
   Dosya sisteminde gezinmek ve dosya yönetimi yapmak için kullanılır.

pwd: (Print Working Directory) Şu an hangi klasörün içinde olduğunu gösterir.

ls: (List) Bulunduğun klasörün içindeki tüm dosya ve klasörleri listeler.

cd [klasör_adı]: (Change Directory) Belirtilen klasöre girer. (Örn: cd GitKursu)

cd ..: Bir üst klasöre (geri) çıkar.

mkdir [klasör_adı]: (Make Directory) Yeni bir klasör oluşturur.

touch [dosya_adı.uzantı]: Yeni ve boş bir dosya oluşturur. (Örn: touch not.txt)

clear: Terminal ekranındaki karmaşayı temizler, ekranı yukarı kaydırır.

TAB Tuşu: Yazmaya başladığın dosya veya klasör isimlerini otomatik tamamlar (Hız kazandırır).

Dosya ve Klasör Silme
rm [dosya_adı]: Belirtilen dosyayı siler.

rm -rf [klasör_adı]: Belirtilen klasörü ve içindeki her şeyi kalıcı olarak siler. (Dikkatli kullanın!)

2. Git Yapılandırma (Configuration)
   Git'i ilk kurduğunda bir kez yapılması gereken kimlik ayarlarıdır.

git --version: Bilgisayarda yüklü olan Git versiyonunu kontrol eder.

git config --global user.name "İsim Soyisim": Kullanıcı adını tanımlar.

git config --global user.email "mail@örnek.com": E-posta adresini tanımlar.

Kontrol komutları: git config user.name veya git config user.email yazarak kayıtlı bilgileri görebilirsin.

3. Temel Git Döngüsü (Commit Yapısı)
   Projeyi takip etmeye başlamak ve değişiklikleri kaydetmek için kullanılır.

git init: Bulunduğun klasörde Git'i başlatır (Initialization). Artık o klasör bir Git deposudur.

git status: O anki çalışma durumunu gösterir (Hangi dosyalar eklendi, hangileri değiştirildi?).

git add .: Klasördeki tüm değişiklikleri "sahneye" (staging area) ekler, yani commite hazırlar.

git commit -m "Mesajın": Sahneye alınan değişiklikleri kalıcı olarak kaydeder. Mesaj kısmı yapılan değişikliği açıklar.

git log: Projede daha önce yapılmış olan tüm commit'lerin (kayıtların) geçmişini listeler.

.gitignore: Git tarafından takip edilmesini istemediğin (özel şifreler, büyük boyutlu dosyalar vb.) dosya isimlerini yazdığın özel bir dosyadır.

4. Dallanma (Branching) ve Birleştirme
   Aynı proje üzerinde farklı özellikler denemek için kullanılır.

git branch [dal_adı]: Yeni bir dal (branch) oluşturur. (Örn: git branch arkakapak)

git switch [dal_adı]: Belirtilen dala geçiş yapar.

git merge [dal_adı]: Başka bir daldaki değişiklikleri bulunduğun dalla birleştirir.

Fast Forward: Eğer ana dalda hiç değişiklik yapılmadıysa, Git sadece "ileri sararak" birleştirme yapar.

Merge Conflict (Birleştirme Çatışması): İki farklı dalda aynı satırda değişiklik yapıldıysa Git hangisini alacağını bilemez. Bu durumda senin dosyayı açıp elle düzeltmen gerekir.

5. İleri Seviye: Git Stash (Geçici Saklama)
   Not: Bu kısım mülakatlarda sıkça sorulur. İşini yarım bırakıp başka bir dala geçmen gerektiğinde kullanılır.

git stash: Henüz commit etmediğin değişiklikleri geçici bir hafızaya alır ve çalışma alanını temizler (Yaptıklarını kaybetmezsin, sadece kenara koyarsın).

git stash pop: Kenara koyduğun o son değişiklikleri geri getirir ve listenden siler.

git stash list: Kenara (stasha) aldığın tüm değişikliklerin listesini gösterir.

git stash clear: Stash listesindeki tüm geçici kayıtları siler.

🕒 GEÇMİŞE DÖNME VE GERİ ALMA
Hata yaptığında veya eski bir koda bakman gerektiğinde bu komutları kullanırsın:

git restore giris.txt: Dosyadaki henüz kaydedilmemiş değişiklikleri geri alır; dosya bir önceki halini neyse oraya geri döner.

git checkout [seri_no]: Belirli bir commit (kayıt) noktasına gitmeni sağlar, o anki dosyaları inceleyebilirsin.

git reset [komut/id]: Belirlediğin o kayda geri dönerken, o kayıttan sonra yapılmış olan her şeyi siliyor.

git reset --hard [komut/id]: Belirlediğin kayda geri döner ve o andan sonraki tüm çalışmaları tamamen temizler. Çok dikkatli ol, geri dönüşü yoktur.

git revert [komut/id]: Değişikliği geriye alır ama geçmişi silmez, log kaydı olarak tutar. Özellikle ekip arkadaşlarınla çalışırken geçmişi bozmadığı için çok lazımdır.

🔍 FARKLILIKLARI GÖRME VE KARŞILAŞTIRMA
git diff: Yapılan değişiklikleri ve farklılıkları gösterir.

git diff master feat: Master dalı ile feat dalı arasındaki farkları karşılaştırır.

🔀 İLERİ SEVİYE (MÜLAKAT SORULARI)
rebase: Biraz karışık ve zordur ama mülakatlarda çok sorulur.

git rebase master: Mevcut dalını master dalının üzerine yeniden temellendirir (geçmişi düz bir çizgi haline getirir).

git stash: Çalışmanı bitirmeden başka yere geçmen gerekirse yaptıklarını geçici olarak saklar.

☁️ GITHUB (UZAK DEPO) İŞLEMLERİ
Projeyi internete yüklemek, oradaki değişiklikleri bilgisayara indirmek ve senkronize etmek için kullanılır:

git push origin master: Bilgisayarındaki (lokal) master dalını internetteki (GitHub) depoya gönderir/yükler.

git push origin feat: feat adındaki çalışma dalını GitHub'a gönderir.

git fetch: GitHub üzerindeki değişiklikleri kontrol eder ve bilgisayarına (lokale) getirir ancak henüz kodlarınla birleştirmez.

git fetch origin master: Sadece GitHub'daki master dalına ait değişiklikleri getirir.

git pull: git fetch + git merge işlemini aynı anda yapar; yani değişiklikleri GitHub'dan alır ve doğrudan çalıştığın branch'in içine gömer/birleştirir.

git pull origin master: Master dalındaki değişiklikleri GitHub'dan alıp yerel dosyalarınla birleştirir.

Not: md = mark down: GitHub üzerinde güzel görünen proje açıklamaları ve notlar yazmak için kullanılan dosya formatıdır.****