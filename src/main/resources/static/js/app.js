const API_URL = "http://localhost:8080/api";

async function loadAllData() {
    console.log("Načítám data...");
    try {
        const players = await getData("/players");
        renderList('list-players', players, p => `<b>${p.playerUsername}</b> (Her: ${p.gamesCount})`, 'player');

        const consoles = await getData('/consoles');
        renderList('list-consoles', consoles, c => `<b>${c.consoleTitle}</b> (${c.consoleManufacturer})`, 'console');

        const games = await getData('/games');
        renderList('list-games', games, g => `${g.title} <small>[${g.releaseYear}]</small>`, 'game');

    } catch (e) {
        handleError(e);
    }
}

function renderList(entityID, data, formatFn, cssClass) {
    const el = document.getElementById(entityID);
    if (!el) return;

    el.innerHTML = "";
    if (!data || data.length === 0) {
        el.innerHTML = "<li><i>No data</i></li>";
        return;
    }

    data.forEach(item => {
        const li = document.createElement("li");
        li.className = cssClass;
        li.innerHTML = formatFn(item);
        el.appendChild(li);
    });
}

async function addGame(event) {

    event.preventDefault();

    const username = document.getElementById("in_username").value;
    const game = document.getElementById("in_game").value;
    const year = document.getElementById("in_year").value;
    const consoleVal = document.getElementById("in_console").value;
    const manufacturer = document.getElementById("in_manufacturer").value;

    if(!username || !game || !consoleVal || !manufacturer || !year) return alert("Fill all required fields!");

    try {

        const allPlayers = await getData("/players");

        // --- DEBUGGING: TOTO TI UKÁŽE PRAVDU V KONZOLI (F12) ---
        if (allPlayers.length > 0) {
            console.log("První hráč z DB vypadá takto:", allPlayers[0]);
            // Podívej se do konzole, jestli se to jmenuje 'username' nebo 'playerUsername'
        }

        let player = allPlayers.find(p => p.playerUsername.toLowerCase() === username.toLowerCase());

        if(!player){
            player = await postData('/players', { username: username, ownedConsoleIds: [] });
        }

        const allConsoles = await getData('/consoles');

        let targetConsole = allConsoles.find(c => c.consoleTitle.toLowerCase() === consoleVal.toLowerCase());

        if (!targetConsole) {
            targetConsole = await postData('/consoles', { consoleTitle: consoleVal, consoleManufacturer: manufacturer });
        }

        try {
            await postData(`/players/${player.playerId}/consoles/${targetConsole.consoleId}`, {}, false);
        } catch (ignored) {
        }

        await postData('/games',
            {
                playerId: player.playerId,
                title: game,
                releaseYear: parseInt(year),
                gameStatus: "PLAYING",
                consoleId: targetConsole.consoleId
            }
        );

        await loadAllData();
        document.getElementById("in_username").value = "";
        document.getElementById("in_game").value = "";
        document.getElementById("in_year").value = "";
        document.getElementById("in_console").value = "";
        document.getElementById("in_manufacturer").value = "";

    } catch (e) {
        handleError(e);
    }
}

async function runSearch() {
    const man = document.getElementById("search_manufacturer").value;
    try {
        const res = await getData(`/players/search?manufacturer=${man}`);

        console.log("Výsledky hledání:", res);

        renderList('search-results', res, p => `Found: ${p.playerUsername}`, 'player');
    } catch (e) { handleError(e); }
}

async function postData(ep, d, json=true) {
    const r = await fetch(API_URL + ep, {
        method: 'POST',
        headers: {'Content-Type':'application/json'},
        body: JSON.stringify(d)
    });
    if(!r.ok) {
        throw await r.json().catch(() => ({message: r.statusText}));
    }
    if(json) return r.json();
}

async function getData(ep){
    const r = await fetch(API_URL + ep);
    if(!r.ok) {
        throw await r.json().catch(() => ({message: r.statusText}));
    }
    return r.json();
}

function handleError(e) {
    console.error(e);
    alert("Error: " + (e.message || JSON.stringify(e)));
}