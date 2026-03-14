package com.example.studenthelper

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class TaskActivity : AppCompatActivity() {

    lateinit var listView: ListView
    lateinit var adapter: ArrayAdapter<String>
    val tasks = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task)

        val input = findViewById<EditText>(R.id.taskInput)
        val button = findViewById<Button>(R.id.addTaskBtn)
        listView = findViewById(R.id.taskList)

        adapter = ArrayAdapter(this,android.R.layout.simple_list_item_1,tasks)
        listView.adapter = adapter

        button.setOnClickListener {

            val task = input.text.toString()

            if(task.isEmpty()){
                Toast.makeText(this,"Task енгізіңіз",Toast.LENGTH_SHORT).show()
            }else{
                tasks.add(task)
                adapter.notifyDataSetChanged()
                input.text.clear()
            }

        }

    }
}