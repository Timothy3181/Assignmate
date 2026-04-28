const { app, BrowserWindow, Menu } = require('electron')
const path = require('node:path')

const createWindow = () => {
    const win = new BrowserWindow({
        width: 1280,
        height: 720,
        minWidth: 1280,
        minHeight: 720,
        webPreferences: {
            preload: path.join(__dirname, 'preload.js')
        },
        title: "AssignMate",
        icon: path.join(__dirname, '../public/icon.ico')
    })

    win.loadURL("http://localhost:3000")
    win.setAspectRatio(16 / 9)
    // win.webContents.openDevTools({ mode: 'right' });

    Menu.setApplicationMenu(null)
}

app.whenReady().then(() => {
    createWindow()

    app.on('activate', () => {
        if (BrowserWindow.getAllWindows().length === 0) {
            createWindow()
        }
    })
})

app.on('window-all-closed', () => {
    if (process.platform !== 'darwin') {
        app.quit()
    }
})