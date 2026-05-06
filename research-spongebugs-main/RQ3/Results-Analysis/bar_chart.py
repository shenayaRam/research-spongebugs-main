import matplotlib.pyplot as plt

labels = ['IllegalAccessError', 'NoClassDefFoundError', 'AssertionError']
sizes = [1694, 189, 78]
colors = ['skyblue', 'lightgreen', 'gold']
explode = (0.1, 0, 0)

total = sum(sizes)
legend_labels = [
    f"{label}: {size} ({size / total:.1%})"
    for label, size in zip(labels, sizes)
]

plt.figure(figsize=(6, 6))
wedges, texts, autotexts = plt.pie(
    sizes,
    labels=None,
    colors=colors,
    explode=explode,
    autopct='%1.1f%%',           
    startangle=140,
    shadow=False,
    textprops={'fontsize': 8}    
)

# Add legend with full details
plt.legend(wedges, legend_labels, title="Failure Types", loc="center left", bbox_to_anchor=(1, 0.5))

plt.axis('equal')  # Keep the pie circular
plt.tight_layout()
plt.show()
