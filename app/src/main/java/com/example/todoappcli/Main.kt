package com.example.todoappcli

fun main()
{
    val manager= TaskManager()
    while (true) {

        println("\n==== TO DO LIST ====")
        println("1. Add Task")
        println("2. View Tasks")
        println("3. Complete Task")
        println("4. Delete Task")
        println("5. Exit")

        print("Enter choice: ")
        val choice=readLine()?.toIntOrNull()
        when(choice){
            1->{
                print("Enter task title: ")
                val title=readLine()
                manager.addTasks(title)
            }
            2-> manager.viewTasks()
            3-> {
                print("Enter task ID: ")
                val id=readLine()?.toInt()
                manager.completeTask(id)
            }
            4-> {
                print("Enter task ID: ")
                val id= readLine()?.toInt()
                manager.deleteTask(id)
            }
            5-> {
                println("Exiting")
                return

            }
            else -> println("Invalid Choice")

        }


    }
}