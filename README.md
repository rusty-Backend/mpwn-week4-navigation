## Viikko 4 - Navigation
Video: youtube.com/shorts/0V7TeZ-aSnw?si=51Ured4pIZTyzhiR

## Mitä muuttui viikko 3 -> viikko 4?
-TaskViewModel ja StateFlow edelleen toimivat niin kuin ennenkin, eli TaskViewModel hoitaa funktiot ja UI kuuntelee StateFlowin + collectAsState kautta muutoksia
-Uutuutena Navigointi: NavController, NavHost ja composable route.
-HomeScreenin lisäksi nyt löytyy Calendar ja Settings ikkuna.
-Navigointi lisätty alas NavBariin.
-Calendar sivulla taskit ryhmitelty dueDate perusteella
-Settings sivulla käyttäjä voi togglettaa Dark ja Light Moden välillä

## Bottom Bar Navigation
-Tätä ei mielestäni erikseen pyydetty tehtävänannossa. Laitoin navigointipainikkeet aluksi HomeScreenin yläosaan ja takaisin pääsi back-painikkeella.
-Tämä ei kuitenkaan tuntunut luonnolliselta ratkaisulta, joten tein oman komponentin tälle navigoinille ruudun alaosaan, jossa käyttäjä voi valita haluamansa ruudun.
-Jatkoa ajatellen tämä komponentti tulisi piilottaa ja tuoda näkyviin "Hamburger"-painikkeella (kolme viivaa päälekkäin), mutta nykyinen ratkaisu joutaa ajamaan asiansa.

## Teeman vaihto
-Tämä tuotti yllättävän paljon päänvaivaa, sillä defaulttina tämä ei vaihtanut teemasta muuta kuin fontin värin.
-Tausta piti lisätä Theme.kt erikseen.
-Teeman tilaa pidetään MainActivityssä yllä ja välitetään sitten Theme komponentille.
