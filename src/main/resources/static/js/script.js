// JS chạy sau khi trang load xong
document.addEventListener("DOMContentLoaded", function () {
    console.log("Website đã sẵn sàng 🚀");

    // Ví dụ: click vào menu thì hiện thông báo (không chuyển trang)
    const menuItems = document.querySelectorAll("nav span");

    menuItems.forEach(item => {
        item.addEventListener("click", () => {
            alert("Chức năng đang được phát triển 🙂");
        });
    });
});
