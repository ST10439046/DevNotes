package com.example.devnotes

val categories = listOf(
    "Documentation",
    "Tutorials",
    "Tools",
    "GitHub Repositories",
    "Q&A"
)

@Composable
fun LinksScreen() {

    var title by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(categories[0]) }

    val links = remember { mutableStateListOf<DevLink>() }
    var idCounter by remember { mutableStateOf(0) }

    Column(Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") }
        )

        OutlinedTextField(
            value = url,
            onValueChange = { url = it },
            label = { Text("URL") }
        )

        DropdownMenuBox(
            selectedCategory = selectedCategory,
            categories = categories,
            onCategorySelected = { selectedCategory = it }
        )

        Button(
            onClick = {
                if (title.isNotBlank() && url.isNotBlank()) {
                    links.add(
                        DevLink(
                            idCounter++,
                            title,
                            url,
                            selectedCategory
                        )
                    )
                    title = ""
                    url = ""
                }
            }
        ) {
            Text("Save Link")
        }

        LazyColumn {
            items(links, key = { it.id }) { link ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(link.title)
                        Text(link.url)
                        Text("Category: ${link.category}")

                        Row {
                            Text(
                                "Delete",
                                modifier = Modifier.clickable {
                                    links.remove(link)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
