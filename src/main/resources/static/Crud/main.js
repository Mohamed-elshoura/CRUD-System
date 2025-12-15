// ---------------------------
// API BASE URLS (match ProductController)
// ---------------------------

const BASE_BASE = "http://localhost:8080/app/product";

const URL_FIND_ALL = `${BASE_BASE}/findAll`;
const URL_ADD = `${BASE_BASE}/addProduct`;
const URL_FIND_BY_ID = `${BASE_BASE}/findById`;
const URL_UPDATE = `${BASE_BASE}/upDate`;
const URL_DELETE = `${BASE_BASE}/deleteByID`;

let app = document.getElementById("app");

// ---------------------------
// MAIN TABLE PAGE
// ---------------------------

function loadHome() {
  app.innerHTML = `
    <div class="container mt-5">
      <h2 class="mb-4">Products List</h2>

      <div class="card p-3">
        <button class="btn btn-success mb-3" onclick="addProductPage()">Add New Product</button>

        <div class="table-responsive">
          <table class="table align-middle">
            <thead class="table-dark">
              <tr>
                <th>#</th>
                <th>Name</th>
                <th>Image</th>
                <th>Show Details</th>
                <th>Add / Update</th>
                <th>Delete</th>
              </tr>
            </thead>
            <tbody id="tableBody"></tbody>
          </table>
        </div>
      </div>
    </div>
  `;

  renderTable();
}

async function renderTable() {
  let tbody = document.getElementById("tableBody");
  tbody.innerHTML = "";

  const res = await fetch(URL_FIND_ALL);
  const products = await res.json(); // List<Product> من الكنترولر

  products.forEach((p, i) => {
    tbody.innerHTML += `
      <tr>
        <td>${i + 1}</td>
        <td>${p.productName}</td>
        <td><img src="${p.productImage}" class="product-img" /></td>

        <td><button class="btn btn-primary" onclick="viewDetails(${p.id})">View Details</button></td>

        <td><button class="btn btn-warning text-dark" onclick="editProductPage(${p.id})">Update Details</button></td>

        <td>
          <button class="btn btn-danger" onclick="deleteProduct(${p.id})">Delete</button>
        </td>
      </tr>
    `;
  });
}

// ---------------------------
// ADD PRODUCT PAGE
// ---------------------------

function addProductPage() {
  app.innerHTML = `
    <div class="container mt-5">
      <div class="card shadow p-4 mx-auto" style="max-width: 600px">
        <button type="button" class="btn btn-secondary mt-2" onclick="loadHome()">Back</button>

        <h2 class="text-center mb-4">Add Product</h2>

        <form onsubmit="saveNewProduct(event)">
          <div class="mb-3">
            <label class="form-label">Product Name</label>
            <input type="text" class="form-control" id="name" required />
          </div>

          <div class="mb-3">
            <label class="form-label">Description</label>
            <input type="text" class="form-control" id="description" required />
          </div>

          <div class="mb-3">
            <label class="form-label">Expiration Date</label>
            <input type="date" class="form-control" id="date" required />
          </div>

          <div class="mb-3">
            <label class="form-label">Product Image</label>
            <img src="./Iconosquare.png" class="img-fluid mb-2" id="previewAdd" />
            <input type="file" class="form-control" id="imageInput" />
          </div>

          <div class="mb-3">
            <label class="form-label">Manufacturer</label>
            <input type="text" class="form-control" id="manufacturer" required />
          </div>

          <div class="mb-3">
            <label class="form-label">Price</label>
            <input type="number" class="form-control" id="price" required />
          </div>

          <div class="mb-3">
            <label class="form-label">Availability</label>
            <select class="form-select" id="availability" required>
              <option selected disabled>Choose...</option>
              <option value="Available">Available</option>
              <option value="Unavailable">Unavailable</option>
            </select>
          </div>

          <button class="btn btn-primary w-100">Submit</button>
        </form>
      </div>
    </div>
  `;

  document
    .getElementById("imageInput")
    .addEventListener("change", previewImageAdd);
}

function previewImageAdd(event) {
  let reader = new FileReader();
  reader.onload = () =>
    (document.getElementById("previewAdd").src = reader.result);
  reader.readAsDataURL(event.target.files[0]);
}

async function saveNewProduct(event) {
  event.preventDefault();

  const newProduct = {
    productName: document.getElementById("name").value,
    description: document.getElementById("description").value,
    expirationDate: document.getElementById("date").value,
    productImage: document.getElementById("previewAdd").src,
    manufacturer: document.getElementById("manufacturer").value,
    price: parseFloat(document.getElementById("price").value),
    availability: document.getElementById("availability").value,
  };

  await fetch(URL_ADD, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(newProduct),
  });

  loadHome();
}

// ---------------------------
// VIEW DETAILS PAGE
// ---------------------------

async function viewDetails(id) {
  const res = await fetch(`${URL_FIND_BY_ID}?id=${id}`);
  const p = await res.json();

  app.innerHTML = `
    <div class="container py-4">
      <button class="btn btn-secondary mb-3" onclick="loadHome()">Back</button>

      <h2 class="fw-bold mb-4">Product Details</h2>

      <div class="card p-4 shadow-sm">

        <h4 class="mb-3">${p.productName}</h4>

        <div class="row mb-2">
          <div class="col-3 fw-semibold">Manufacturer:</div>
          <div class="col">${p.manufacturer}</div>
        </div>

        <div class="row mb-2">
          <div class="col-3 fw-semibold">Price:</div>
          <div class="col">${p.price}</div>
        </div>

        <div class="row mb-2">
          <div class="col-3 fw-semibold">Expires:</div>
          <div class="col">${p.expirationDate}</div>
        </div>

        <div class="row mb-2">
          <div class="col-3 fw-semibold">Availability:</div>
          <div class="col">${p.availability}</div>
        </div>

        <div class="mb-3">
          <strong>Description:</strong>
          <p>${p.description}</p>
        </div>

        <img src="${p.productImage}" class="img-fluid mb-3" style="max-width:250px" />
        <div class="d-grid gap-2 d-md-block">
            <button class="btn btn-warning m-2 w-25" onclick="editProductPage(${p.id})">Edit</button>
            <button class="btn btn-danger" onclick="deleteProduct(${p.id})">Delete</button>
        </div>
      </div>
    </div>
  `;
}

// ---------------------------
// EDIT PAGE
// ---------------------------

async function editProductPage(id) {
  const res = await fetch(`${URL_FIND_BY_ID}?id=${id}`);
  const p = await res.json();

  app.innerHTML = `
    <div class="container py-5">
      <div class="row justify-content-center">
        <div class="col-md-6 bg-white p-4 rounded shadow-sm">
            <button type="button" class="btn btn-secondary " onclick="loadHome()">Back</button>

          <h3 class="text-center mb-4">Update Product</h3>

          <form onsubmit="updateProduct(event, ${id})">
            <div class="mb-3">
              <label class="form-label">Product name</label>
              <input type="text" id="nameU" class="form-control" value="${p.productName}" />
            </div>

            <div class="mb-3">
              <label class="form-label">Description</label>
              <input type="text" id="descriptionU" class="form-control" value="${p.description}" />
            </div>

            <div class="mb-3">
              <label class="form-label">Expiration Date</label>
              <input type="date" id="dateU" class="form-control" value="${p.expirationDate}" />
            </div>

            <div class="text-center mb-3">
              <img src="${p.productImage}" id="previewUpdate" class="img-fluid rounded" style="max-height:250px"/>
            </div>

            <div class="mb-3">
              <label class="form-label">Change Image</label>
              <input type="file" class="form-control" id="imageU" />
            </div>

            <div class="mb-3">
              <label class="form-label">Manufacturer</label>
              <input type="text" id="manufacturerU" class="form-control" value="${p.manufacturer}" />
            </div>

            <div class="mb-3">
              <label class="form-label">Price</label>
              <input type="number" id="priceU" class="form-control" value="${p.price}" />
            </div>

            <div class="mb-4">
              <label class="form-label">Availability</label>
              <select class="form-select" id="availabilityU">
                <option ${p.availability === "Unavailable" ? "selected" : ""}>Unavailable</option>
                <option ${p.availability === "Available" ? "selected" : ""}>Available</option>
              </select>
            </div>

            <button class="btn btn-primary w-100 mb-3">Submit</button>

          </form>

        </div>
      </div>
    </div>
  `;

  document
    .getElementById("imageU")
    .addEventListener("change", previewImageUpdate);
}

function previewImageUpdate(event) {
  let reader = new FileReader();
  reader.onload = () =>
    (document.getElementById("previewUpdate").src = reader.result);
  reader.readAsDataURL(event.target.files[0]);
}

async function updateProduct(event, id) {
  event.preventDefault();

  const updatedProduct = {
    productName: document.getElementById("nameU").value,
    description: document.getElementById("descriptionU").value,
    expirationDate: document.getElementById("dateU").value,
    productImage: document.getElementById("previewUpdate").src,
    manufacturer: document.getElementById("manufacturerU").value,
    price: parseFloat(document.getElementById("priceU").value),
    availability: document.getElementById("availabilityU").value,
  };

  await fetch(`${URL_UPDATE}?id=${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(updatedProduct),
  });

  loadHome();
}

// ---------------------------
// DELETE PRODUCT
// ---------------------------

async function deleteProduct(id) {
  if (confirm("Are you sure?")) {
    await fetch(`${URL_DELETE}?id=${id}`, {
      method: "DELETE",
    });
    loadHome();
  }
}

// Load home on start
loadHome();
