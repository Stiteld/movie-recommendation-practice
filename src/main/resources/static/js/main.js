// ===== 首页轮播大图 =====
(function () {
  var carousel = document.querySelector('.carousel');
  if (!carousel) return;
  var slides = carousel.querySelectorAll('.carousel-slide');
  var dots = carousel.querySelectorAll('.carousel-dots button');
  if (slides.length === 0) return;
  var current = 0;
  var timer = null;

  function show(index) {
    current = (index + slides.length) % slides.length;
    slides.forEach(function (s, i) { s.classList.toggle('active', i === current); });
    dots.forEach(function (d, i) { d.classList.toggle('active', i === current); });
  }

  function play() {
    stop();
    timer = setInterval(function () { show(current + 1); }, 5000);
  }

  function stop() {
    if (timer) { clearInterval(timer); timer = null; }
  }

  dots.forEach(function (dot, i) {
    dot.addEventListener('click', function () { show(i); play(); });
  });
  var prev = carousel.querySelector('.carousel-btn.prev');
  var next = carousel.querySelector('.carousel-btn.next');
  if (prev) prev.addEventListener('click', function () { show(current - 1); play(); });
  if (next) next.addEventListener('click', function () { show(current + 1); play(); });
  carousel.addEventListener('mouseenter', stop);
  carousel.addEventListener('mouseleave', play);
  show(0);
  play();
})();

// ===== 评论区表情输入 =====
(function () {
  var textarea = document.getElementById('comment-content');
  if (!textarea) return;
  document.querySelectorAll('.emoji-btn').forEach(function (btn) {
    btn.addEventListener('click', function () {
      var emoji = btn.getAttribute('data-emoji');
      var start = textarea.selectionStart || textarea.value.length;
      var end = textarea.selectionEnd || textarea.value.length;
      textarea.value = textarea.value.slice(0, start) + emoji + textarea.value.slice(end);
      var pos = start + emoji.length;
      textarea.focus();
      textarea.setSelectionRange(pos, pos);
    });
  });
})();

// ===== 后台使用者意见小窗口 =====
(function () {
  var win = document.getElementById('suggest-window');
  if (!win) return;
  var header = win.querySelector('header');
  var toggle = win.querySelector('.toggle');
  header.addEventListener('click', function () {
    win.classList.toggle('closed');
    toggle.textContent = win.classList.contains('closed') ? '展开 ▲' : '收起 ▼';
  });
})();

// ===== 删除类操作二次确认 =====
(function () {
  document.querySelectorAll('form[data-confirm]').forEach(function (form) {
    form.addEventListener('submit', function (e) {
      if (!window.confirm(form.getAttribute('data-confirm'))) {
        e.preventDefault();
      }
    });
  });
})();

// ===== 排序下拉改变即提交 =====
(function () {
  var select = document.querySelector('.sort-select');
  if (select && select.form) {
    select.addEventListener('change', function () { select.form.submit(); });
  }
})();