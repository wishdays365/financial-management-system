var currentUser = null;
function saveUser(user) { currentUser = user; localStorage.setItem('financial_user', JSON.stringify(user)); }
function loadUser() { var s = localStorage.getItem('financial_user'); if (s) { currentUser = JSON.parse(s); return true; } return false; }
function logout() { showConfirm('确认退出登录？',function(){currentUser=null;localStorage.removeItem('financial_user');window.location.href='login.html'}); }
function getUserId() { return currentUser ? currentUser.customerId : null; }

function showConfirm(msg,cb){
  var overlay=document.createElement('div');
  overlay.style.cssText='position:fixed;inset:0;background:rgba(0,0,0,0.3);z-index:9998;display:flex;align-items:center;justify-content:center';
  var box=document.createElement('div');
  box.style.cssText='background:#fff;border-radius:12px;padding:28px 32px;min-width:320px;box-shadow:0 8px 40px rgba(0,0,0,0.12);text-align:center';
  box.innerHTML='<div style="font-size:15px;color:#1e293b;margin-bottom:24px">'+msg+'</div><button id="confirmOk" style="padding:8px 24px;background:#2563eb;color:#fff;border:none;border-radius:6px;font-size:13px;cursor:pointer;margin-right:12px">确认</button><button id="confirmCancel" style="padding:8px 24px;background:transparent;border:1px solid #e2e8f0;border-radius:6px;font-size:13px;cursor:pointer">取消</button>';
  overlay.appendChild(box);
  document.body.appendChild(overlay);
  document.getElementById('confirmOk').onclick=function(){overlay.remove();if(cb)cb()};
  document.getElementById('confirmCancel').onclick=function(){overlay.remove()};
}

function showToast(msg){
  var d=document.createElement('div');
  d.style.cssText='position:fixed;bottom:30px;left:50%;transform:translateX(-50%);background:#1e293b;color:#fff;padding:10px 24px;border-radius:8px;font-size:14px;z-index:9999;box-shadow:0 4px 20px rgba(0,0,0,0.15);transition:all 0.3s;opacity:0';
  d.textContent=msg;
  document.body.appendChild(d);
  requestAnimationFrame(function(){d.style.opacity='1'});
  setTimeout(function(){d.style.opacity='0';setTimeout(function(){d.remove()},300)},2000);
}

function isAdminAuth() {
  var t = sessionStorage.getItem('admin_token');
  if (!t) return false;
  var expire = sessionStorage.getItem('admin_expire');
  if (!expire || Date.now() > parseInt(expire)) { sessionStorage.clear(); return false; }
  return true;
}

function getAdminToken() {
  return sessionStorage.getItem('admin_token');
}

function saveAdminAuth(token) {
  sessionStorage.setItem('admin_token', token);
  sessionStorage.setItem('admin_expire', Date.now() + 3500000);
}

function adminLogout() {
  sessionStorage.removeItem('admin_token');
  sessionStorage.removeItem('admin_expire');
  window.location.reload();
}
