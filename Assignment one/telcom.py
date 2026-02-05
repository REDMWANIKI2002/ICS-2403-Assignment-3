nodes = [
    {"name": "EdgeA", "cpu": 40, "mem": 4},
    {"name": "EdgeB", "cpu": 48, "mem": 5},
    {"name": "CoreX", "cpu": 65, "mem": 8},
    {"name": "CloudZ", "cpu": 72, "mem": 16}
]

def allocate_process(process_cpu, process_mem):
    # Sort nodes by current CPU usage to find the least loaded
    nodes.sort(key=lambda x: x['cpu'])
    target = nodes[0]
    target['cpu'] += process_cpu
    target['mem'] -= process_mem
    print(f"Allocated to {target['name']}. New CPU Load: {target['cpu']}%")

allocate_process(10, 1)