const API_URL = "http://localhost:8080/api/contacts";

const contactForm = document.querySelector("#contactForm");
const contactList = document.querySelector("#contactList");
const contactTemplate = document.querySelector("#contactTemplate");
const searchInput = document.querySelector("#searchInput");
const contactCount = document.querySelector("#contactCount");

let contacts = [];

async function loadContacts() {
    const response = await fetch(API_URL);
    contacts = await response.json();
    renderContacts();
}

function renderContacts() {
    const searchTerm = searchInput.value.toLowerCase().trim();
    const visibleContacts = contacts.filter(contact => {
        const name = contact.name.toLowerCase();
        const company = contact.company.toLowerCase();
        return name.includes(searchTerm) || company.includes(searchTerm);
    });

    contactList.innerHTML = "";
    contactCount.textContent = `${visibleContacts.length} Kontakte`;

    if (visibleContacts.length === 0) {
        contactList.innerHTML = '<p class="empty-message">Keine Kontakte gefunden.</p>';
        return;
    }

    visibleContacts.forEach(contact => {
        const card = contactTemplate.content.cloneNode(true);

        card.querySelector(".contact-name").textContent = contact.name;
        card.querySelector(".contact-company").textContent = contact.company;
        card.querySelector(".contact-email").textContent = contact.email;
        card.querySelector(".contact-note").textContent = contact.note || "Keine Notiz";

        card.querySelector(".delete-button").addEventListener("click", () => deleteContact(contact.id));

        const taskList = card.querySelector(".task-list");
        renderTasks(taskList, contact);

        const taskForm = card.querySelector(".task-form");
        taskForm.addEventListener("submit", event => {
            event.preventDefault();
            addTask(contact.id, taskForm);
        });

        contactList.appendChild(card);
    });
}

function renderTasks(taskList, contact) {
    taskList.innerHTML = "";

    if (contact.tasks.length === 0) {
        taskList.innerHTML = '<p class="task-meta">Noch keine Aufgaben.</p>';
        return;
    }

    contact.tasks.forEach(task => {
        const taskItem = document.createElement("div");
        taskItem.className = "task-item";

        const statusClass = task.status === "DONE" ? "status-done" : "status-open";
        const isDone = task.status === "DONE";

        taskItem.innerHTML = `
            <div>
                <p class="task-title">${escapeHtml(task.title)}</p>
                <p class="task-meta">
                    Fällig am ${escapeHtml(task.dueDate)}
                    <span class="status ${statusClass}">${escapeHtml(task.status)}</span>
                </p>
            </div>
            <button class="done-button" type="button" ${isDone ? "disabled" : ""}>Erledigt</button>
        `;

        taskItem.querySelector(".done-button").addEventListener("click", () => {
            markTaskAsDone(contact.id, task.id);
        });

        taskList.appendChild(taskItem);
    });
}

contactForm.addEventListener("submit", async event => {
    event.preventDefault();

    const newContact = {
        name: document.querySelector("#nameInput").value.trim(),
        company: document.querySelector("#companyInput").value.trim(),
        email: document.querySelector("#emailInput").value.trim(),
        note: document.querySelector("#noteInput").value.trim()
    };

    await fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(newContact)
    });

    contactForm.reset();
    loadContacts();
});

async function deleteContact(contactId) {
    await fetch(`${API_URL}/${contactId}`, {
        method: "DELETE"
    });

    loadContacts();
}

async function addTask(contactId, taskForm) {
    const newTask = {
        title: taskForm.querySelector(".task-title-input").value.trim(),
        dueDate: taskForm.querySelector(".task-date-input").value,
        status: taskForm.querySelector(".task-status-input").value
    };

    await fetch(`${API_URL}/${contactId}/tasks`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(newTask)
    });

    taskForm.reset();
    loadContacts();
}

async function markTaskAsDone(contactId, taskId) {
    await fetch(`${API_URL}/${contactId}/tasks/${taskId}/done`, {
        method: "PATCH"
    });

    loadContacts();
}

function escapeHtml(value) {
    return String(value)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#039;");
}

searchInput.addEventListener("input", renderContacts);

loadContacts();
