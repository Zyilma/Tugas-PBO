# MyShelf

A simple desktop app built with **Java Swing** for keeping track of your favorite things to read and watch, such as books, comics, and movies. Every item has a status, a rating, and a progress value, so it is easy to see what you are reading, what you have finished, and what is still on your wishlist.
<img width="1332" height="951" alt="image" src="https://github.com/user-attachments/assets/d32602ab-0c73-4404-bbb4-cb2a2f73ece0" />

## Features

- **Add an item** with the form on the left: title, category, status, rating, and progress.
- **Card list** on the right. Each card shows a category tag, the title, a progress bar, the status, and the rating.
- **Status filter** with the buttons *Semua* (All), *Sedang Dibaca* (Reading), *Selesai* (Finished), and *Wishlist*.
- **Title search** that updates while you type.
- **Edit status** of the selected card: click a card, change its status, rating, or progress in the form, then press *Edit Status*.
- **Category colors**: Buku/Book (pink), Komik/Comic (orange), Film/Movie (purple).

## Data Rules

| Field | Values |
|-------|--------|
| Category | Buku (Book), Komik (Comic), Film (Movie) |
| Status | Sedang Dibaca (Reading), Selesai (Finished), Wishlist |
| Rating | 0.0 to 5.0 (in steps of 0.1) |
| Progress | 0 to 100 (%) |

Progress follows the status automatically:

- **Selesai**: progress is always 100%.
- **Wishlist**: progress is always 0%.
- **Sedang Dibaca**: progress uses the value from the form, limited to 1 to 99%.

## How to Use

1. **Add**: fill in the title, choose a category, status, rating, and progress, then press **+ Tambah**. The title must not be empty.
2. **Filter**: press one of the filter buttons above the list, or type a keyword in the *Cari judul* (search title) box.
3. **Edit**: click a card (its border turns pink and the form is filled with its data), change the values, then press **Edit Status**.

> The title and category do not change when you press Edit Status. Data is kept only while the app is running, so it goes back to the 6 sample items each time the app is opened.

## Code Structure

The whole program is in one file, `KatalogBacaan.java`.

| Part | Role |
|------|------|
| `Bacaan` | Data class: title, category, status, rating, and progress with getters and setters |
| `KatalogBacaan` | Main window class (`JFrame`): builds the layout and handles events |
| `buatPanelKiri()` | The input form (Tambah Bacaan) |
| `buatPanelKanan()` | The search box, filter buttons, and card list |
| `buatKartu()` | Builds one card |
| `tampilkanKartu()` | Redraws the cards according to the filter and the search keyword |

## Components Used

| Component | Location |
|-----------|----------|
| `JFrame` | Main window |
| `JTextField` | Left: title input. Right: search box |
| `JComboBox` | Left: category and status |
| `JSpinner` | Left: rating and progress |
| `JButton` | Left: + Tambah and Edit Status |
| `JToggleButton` + `ButtonGroup` | Right: filter buttons |
| `JScrollPane` | Right: scrollable card list |
| `JProgressBar` | Right: inside each card |
| `JLabel` | Everywhere: titles, field names, tag, status, rating |
| `JPanel` | Containers for the form, the list, and each card |
| `JOptionPane` | Warning pop-ups (empty title, no card selected) |
Layouts: `GridBagLayout`, `BorderLayout`, `GridLayout`

## How to Run

Requirement: **JDK 11 or newer** installed.

```bash
# compile, then run
javac KatalogBacaan.java
java KatalogBacaan
```

Or run it with a single command (JDK 11+):

```bash
java KatalogBacaan.java
```

It can also be run from VS Code with the **Run Java** button.
