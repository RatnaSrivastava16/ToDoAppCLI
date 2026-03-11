package com.example.todoappcli

class TaskManager {
    private val tasks=mutableListOf<Task>()
    private var nextId=1
    fun addTasks(title:String?)
    {
        val t= Task(nextId++,title);
        tasks.add(t)
        println("Added the task")
    }
    fun viewTasks()
    {
        if(tasks.isEmpty())
        {
            println("No tasks found")
            return
        }
        tasks.forEach {
            val status=if(it.isCompleted)"COMPLETED" else "NOT COMPLETED"
            println("${it.id}. ${it.title} [$status]")
        }
    }
    fun completeTask(id:Int?)
    {
        var t=tasks.find{it.id==id}
        if(t!=null)
        {
            t.isCompleted=true
            print("Marked completed")
        }
        else{
            println("Not Found")
        }
    }
    fun deleteTask(id:Int?)
    {
        val removed=tasks.removeIf { it.id==id }
        if(removed)
        {
            println("Removed Successfully");
        }
        else{
            println("Not Removed")
        }
    }



}