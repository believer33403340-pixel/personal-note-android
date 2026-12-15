package com.example.personalnote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dao = NoteDatabase.get(this).noteDao()
        setContent { MaterialTheme { NotesApp(dao) } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesApp(dao: NoteDao) {
    val scope = rememberCoroutineScope()
    val notes by dao.observeAll().collectAsState(initial = emptyList())
    var query by remember { mutableStateOf("") }
    var editing by remember { mutableStateOf<Note?>(null) }
    var creating by remember { mutableStateOf(false) }
    val filtered = notes.filter {
        it.title.contains(query, true) || it.body.contains(query, true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("আমার ব্যক্তিগত নোট") },
                actions = {
                    IconButton(onClick = { creating = true; editing = null }) {
                        Icon(Icons.Default.Add, contentDescription = "নতুন নোট")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { creating = true; editing = null }) {
                Icon(Icons.Default.Add, contentDescription = "নতুন নোট")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = query, onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("নোট খুঁজুন") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                singleLine = true
            )
            Spacer(Modifier.height(12.dp))
            Text("${filtered.size}টি নোট", style = MaterialTheme.typography.labelLarge)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filtered, key = { it.id }) { note ->
                    Card(Modifier.fillMaxWidth().clickable { editing = note; creating = true }) {
                        Column(Modifier.padding(14.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(note.title.ifBlank { "শিরোনামহীন নোট" }, style = MaterialTheme.typography.titleMedium)
                                if (note.favorite) Icon(Icons.Default.Star, null, tint = MaterialTheme.colorScheme.primary)
                            }
                            Text(note.body.take(120), maxLines = 3, style = MaterialTheme.typography.bodyMedium)
                            Text(
                                SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale("bn")).format(Date(note.updatedAt)),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
            if (notes.isEmpty()) {
                Spacer(Modifier.height(24.dp))
                Text("এখনো কোনো নোট নেই। + চাপ দিয়ে প্রথম নোট লিখুন।")
            }
        }
    }

    if (creating) {
        NoteEditor(
            original = editing,
            onDismiss = { creating = false },
            onSave = { title, body, folder, favorite ->
                scope.launch {
                    dao.save(Note(
                        id = editing?.id ?: 0, title = title, body = body,
                        folder = folder, favorite = favorite
                    ))
                    creating = false
                }
            },
            onDelete = {
                editing?.let { note -> scope.launch { dao.delete(note) } }
                creating = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteEditor(
    original: Note?,
    onDismiss: () -> Unit,
    onSave: (String, String, String, Boolean) -> Unit,
    onDelete: () -> Unit
) {
    var title by remember { mutableStateOf(original?.title ?: "") }
    var body by remember { mutableStateOf(original?.body ?: "") }
    var folder by remember { mutableStateOf(original?.folder ?: "সাধারণ") }
    var favorite by remember { mutableStateOf(original?.favorite ?: false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (original == null) "নতুন নোট" else "নোট সম্পাদনা") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(title, { title = it }, label = { Text("শিরোনাম") }, singleLine = true)
                OutlinedTextField(body, { body = it }, label = { Text("আপনার নোট") }, minLines = 6)
                OutlinedTextField(folder, { folder = it }, label = { Text("ফোল্ডার / বিভাগ") }, singleLine = true)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Checkbox(favorite, { favorite = it })
                    Text("গুরুত্বপূর্ণ নোট")
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onSave(title.trim(), body, folder.trim().ifBlank { "সাধারণ" }, favorite) }) {
                Text("সংরক্ষণ")
            }
        },
        dismissButton = {
            Row {
                if (original != null) TextButton(onClick = onDelete) { Text("মুছুন") }
                TextButton(onClick = onDismiss) { Text("বন্ধ") }
            }
        }
    )
}
