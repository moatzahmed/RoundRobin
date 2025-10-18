import os
import matplotlib.pyplot as plt

def generate_gantt_chart():
    num_processes = int(input())
    arrival_times = list(map(int,input().split()))
    burst_times = list(map(int, input().split()))
    quantum = int(input())
    mn = int(input())

    processes = [f"P{i+1}" for i in range(num_processes)]

    remaining_time = burst_times.copy()
    current_time = mn
    gantt_chart = []
    process_queue = []

    # Initialize the queue with processes that are available at the start
    for i in range(num_processes):
        if arrival_times[i] <= current_time:
            process_queue.append(i)

    # Process the queue
    while process_queue:
        process_index = process_queue.pop(0)
        if remaining_time[process_index] > 0:
            start_time = current_time
            time_slice = min(quantum, remaining_time[process_index])
            remaining_time[process_index] -= time_slice
            current_time += time_slice
            gantt_chart.append((start_time, current_time, process_index))

            # Check for any new arriving processes during this time slice
            for i in range(num_processes):
                if arrival_times[i] > start_time and arrival_times[i] <= current_time and i not in process_queue:
                    process_queue.append(i)

            # Requeue the current process if it still has remaining time
            if remaining_time[process_index] > 0:
                process_queue.append(process_index)

    # Plotting the Gantt chart
    fig, gnt = plt.subplots()
    for start_time, end_time, process_index in gantt_chart:
        colors = ['tab:blue', 'tab:orange', 'tab:green', 'tab:red', 'tab:purple', 'tab:brown', 'tab:pink', 'tab:gray',
                  'tab:olive', 'tab:cyan']

        gnt.broken_barh([(start_time, end_time - start_time)], (process_index * 10, 9),  facecolors=(colors[process_index % 10]))
    gnt.set_xlabel('Seconds since start')
    gnt.set_ylabel('Processes')
    gnt.set_yticks([10 * i + 5 for i in range(num_processes)])
    gnt.set_yticklabels(processes)
    plt.title('Gantt Chart for Round Robin Scheduling')
    plt.grid(True)

    script_dir = os.path.dirname(__file__) if '__file__' in locals() else os.getcwd()
    chart_path = os.path.join(script_dir, 'gantt_chart.png')
    plt.savefig(chart_path)
    plt.close()

    print(chart_path)

generate_gantt_chart()