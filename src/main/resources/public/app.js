const API = '/api';

const summaryDiv = document.getElementById('summary');
const tbody = document.getElementById('expenseTableBody');
const form = document.getElementById('expenseForm');
const statusMsg = document.getElementById('statusMsg');

function showStatus(text, type) {
  statusMsg.textContent = text;
  statusMsg.className = `status-msg ${type}`;
}

async function loadDashboard() {
  try {
    const [expRes, sumRes] = await Promise.all([
      fetch(`${API}/expenses`),
      fetch(`${API}/summary`)
    ]);

    if (!expRes.ok || !sumRes.ok) {
      throw new Error(`Load failed (HTTP ${expRes.status} / ${sumRes.status})`);
    }

    const expenses = await expRes.json();
    const summary = await sumRes.json();

    const entries = Object.entries(summary);
    summaryDiv.innerHTML = entries.length
      ? entries
          .map(
            ([cat, total]) => `
            <div class="summary-item">
              <div class="cat">${cat}</div>
              <div class="amt">₹${Number(total).toFixed(2)}</div>
            </div>`
          )
          .join('')
      : '<p>No expenses yet.</p>';

    tbody.innerHTML = expenses
      .map(
        (e) => `
        <tr>
          <td>${e.expenseId}</td>
          <td>${e.expenseDate}</td>
          <td>${e.categoryName}</td>
          <td>₹${Number(e.amount).toFixed(2)}</td>
          <td>${e.note || ''}</td>
          <td><button class="del-btn" data-id="${e.expenseId}">Delete</button></td>
        </tr>`
      )
      .join('');
  } catch (err) {
    console.error(err);
    showStatus(`Error loading data: ${err.message}`, 'error');
  }
}

form.addEventListener('submit', async (ev) => {
  ev.preventDefault();
  const payload = {
    categoryId: Number(document.getElementById('categoryId').value),
    amount: Number(document.getElementById('amount').value),
    expenseDate: document.getElementById('expenseDate').value,
    note: document.getElementById('note').value.trim()
  };

  try {
    const res = await fetch(`${API}/expenses`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });

    if (!res.ok) {
      const errText = await res.text();
      throw new Error(`HTTP ${res.status}: ${errText}`);
    }

    form.reset();
    document.getElementById('expenseDate').valueAsDate = new Date();
    showStatus('Expense added!', 'success');
    await loadDashboard();
  } catch (err) {
    console.error('Add expense failed:', err);
    showStatus(`Failed to add expense: ${err.message}`, 'error');
  }
});

tbody.addEventListener('click', async (ev) => {
  if (!ev.target.classList.contains('del-btn')) return;
  const id = ev.target.dataset.id;
  try {
    const res = await fetch(`${API}/expenses/${id}`, { method: 'DELETE' });
    if (!res.ok) throw new Error(`HTTP ${res.status}`);
    await loadDashboard();
  } catch (err) {
    console.error('Delete failed:', err);
    showStatus(`Failed to delete: ${err.message}`, 'error');
  }
});

document.getElementById('expenseDate').valueAsDate = new Date();
loadDashboard();
