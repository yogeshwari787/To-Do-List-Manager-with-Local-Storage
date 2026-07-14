# To-Do List Manager - Web Demo

This is a **bonus interactive web demo** that mirrors the feature set of the primary Java Console Application. It is built as a single, self-contained file (`index.html`) using vanilla HTML, CSS, and JavaScript.

It has **zero external dependencies** and can be run instantly in any browser.

## Features Met
1. **Full CRUD**: Add, edit, complete, and delete tasks.
2. **Task Categorization & Prioritization**: Map tasks to categories (`WORK`, `STUDY`, `PERSONAL`, etc.) and priority levels (`CRITICAL`, `HIGH`, `MEDIUM`, `LOW`).
3. **Reactive Dashboard Metrics**: View live total counts, pending counts, completed counts, and overdue tasks.
4. **Search, Filter & Sort**:
   - Filter by status (`Pending`, `Completed`, `Overdue`).
   - Sort by due date (nearest first) or priority level (critical first).
   - Search by title keyword.
5. **Bulk Actions**: Select multiple tasks using checkboxes and perform bulk completion or bulk deletion.
6. **Data Portability**: Export your tasks as a JSON file, or import external JSON task files to load them dynamically.
7. **Keyboard Shortcuts**:
   - `/`: Focuses the search field.
   - `Click Card`: Highlights/Selects a task card.
   - `C` (when a card is highlighted): Toggles completion.
   - `E` (when a card is highlighted): Opens the task in editing mode.
   - `Delete` (when a card is highlighted): Deletes the task.

## Storage
All tasks are saved dynamically in the browser's `localStorage` under the key `tdms_v1`. Refreshing the browser or restarting the system preserves the task list.

## Run Locally
Simply open the `index.html` file in any browser of your choice. Double-click the file or drag-and-drop it into Chrome, Firefox, Safari, or Edge.

## Deployment to GitHub Pages
You can quickly deploy this live web demo to showcase on LinkedIn or GitHub:
1. Create a repository on GitHub (e.g. `todo-list-manager-local-storage`).
2. Push your code, including this `web-demo` directory.
3. In the repository settings, navigate to **Pages**.
4. Set the build source to **Deploy from a branch** (e.g., `main` branch) and select the folder containing this demo (or move `index.html` to the root for instant activation).
5. Capture your deployment URL and link it to your profile posts!
