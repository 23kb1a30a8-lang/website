let cart = [];

function addToCart(product) {
    cart.push(product);
    alert(product + " added to cart");
    localStorage.setItem("cart", JSON.stringify(cart));
}

function loadCart() {
    let storedCart = JSON.parse(localStorage.getItem("cart")) || [];
    let list = document.getElementById("cartItems");

    storedCart.forEach(item => {
        let li = document.createElement("li");
        li.textContent = item;
        list.appendChild(li);
    });
}

if (window.location.pathname.includes("cart.html")) {
    loadCart();
}