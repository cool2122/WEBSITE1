// Mobile Menu Toggle
const btn = document.getElementById('mobile-menu-btn');
const menu = document.getElementById('mobile-menu');

btn.addEventListener('click', () => {
    menu.classList.toggle('hidden');
});

// Modal Logic
const modal = document.getElementById('purchaseModal');
const productNameSpan = document.getElementById('modalProductName');
const productPriceSpan = document.getElementById('modalProductPrice');

function openPurchaseModal(name, price) {
    productNameSpan.textContent = name;
    productPriceSpan.textContent = price;
    modal.classList.add('active');
}

function closePurchaseModal() {
    modal.classList.remove('active');
}

function processPayment() {
    const btn = document.querySelector('#purchaseModal button.bg-brand-purple');
    const originalText = btn.innerHTML;
    
    // Loading state
    btn.innerHTML = '<i class="fa-solid fa-circle-notch fa-spin"></i> Processing...';
    
    setTimeout(() => {
        closePurchaseModal();
        btn.innerHTML = originalText;
        showNotification();
    }, 1500);
}

// Notification Logic
function showNotification() {
    const notif = document.getElementById('notification');
    notif.classList.remove('translate-x-full');
    setTimeout(() => {
        notif.classList.add('translate-x-full');
    }, 3000);
}

// Smooth Scroll for Anchor Links
document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function (e) {
        e.preventDefault();
        document.querySelector(this.getAttribute('href')).scrollIntoView({
            behavior: 'smooth'
        });
        // Close mobile menu if open
        if (!menu.classList.contains('hidden')) {
            menu.classList.add('hidden');
        }
    });
});