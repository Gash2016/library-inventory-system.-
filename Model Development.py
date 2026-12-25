#Model Development for Fake Product Review Monitoring and Removal For Genuine Online Product Reviews Using Opinion Mining 


import re
import string
import numpy as np
import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

from sklearn.model_selection import train_test_split
from sklearn.preprocessing import LabelEncoder
from sklearn.feature_extraction.text import CountVectorizer
from sklearn.linear_model import LogisticRegression
from sklearn.svm import SVC
from sklearn.naive_bayes import MultinomialNB
from sklearn.ensemble import RandomForestClassifier, DecisionTreeClassifier
from sklearn.metrics import (
    accuracy_score,
    precision_score,
    recall_score,
    f1_score,
    classification_report,
    confusion_matrix,
)

# 1. Load & inspect
df = pd.read_csv("Deceptive-opinion .csv")
df.columns = df.columns.str.strip()
print(df.info())
print(df.isnull().sum())

if "Hotel" in df.columns:
    df = df.drop(columns=["Hotel"])

# 2. Clean text
def text_cleaning(text):
    text = str(text).lower()
    text = re.sub(r"\[.*?\]", " ", text)
    text = re.sub(r"https?://\S+|www\.\S+", " ", text)
    text = re.sub(r"<.*?>+", " ", text)
    text = re.sub(r"\w*\d\w*", " ", text)
    text = re.sub(f"[{re.escape(string.punctuation)}]", " ", text)
    text = re.sub(r"\s+", " ", text).strip()
    return text

df["clean_text"] = df["text"].apply(text_cleaning)

# Use df["clean_text"] alone for leakage-free text classification,
# or include Source explicitly only if intended for your experiment.
X = df["clean_text"]
label_col = "Review Type" if "Review Type" in df.columns else "deceptive"
le = LabelEncoder()
y = le.fit_transform(df[label_col])

# 3. Split & vectorize (fit ONLY on training data)
X_train_raw, X_test_raw, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=0, stratify=y
)

vectorizer = CountVectorizer(ngram_range=(1, 2))
X_train = vectorizer.fit_transform(X_train_raw)
X_test = vectorizer.transform(X_test_raw)

# 4. Train & evaluate
models = {
    "Logistic Regression": LogisticRegression(max_iter=1000),
    "SVM": SVC(),
    "Multinomial NB": MultinomialNB(),
    "Random Forest": RandomForestClassifier(random_state=0),
    "Decision Tree": DecisionTreeClassifier(random_state=0),
}

results = {}
for name, clf in models.items():
    clf.fit(X_train, y_train)
    preds = clf.predict(X_test)

    results[name] = {
        "accuracy": accuracy_score(y_test, preds),
        "precision": precision_score(y_test, preds, zero_division=0),
        "recall": recall_score(y_test, preds, zero_division=0),
        "f1": f1_score(y_test, preds, zero_division=0),
    }

    print(f"\n=== {name} ===")
    print(classification_report(y_test, preds, target_names=le.classes_, zero_division=0))

    cm = confusion_matrix(y_test, preds)
    plt.figure(figsize=(6, 5))
    sns.heatmap(
        cm,
        annot=True,
        fmt="d",
        cmap="Blues",
        xticklabels=le.classes_,
        yticklabels=le.classes_,
    )
    plt.title(f"Confusion Matrix - {name}")
    plt.ylabel("Actual label")
    plt.xlabel("Predicted label")
    plt.tight_layout()
    plt.show()

print("\nSummary:")
print(pd.DataFrame(results).T)


from wordcloud import WordCloud

reviews = pd.read_csv("deceptive-opinion.csv")
reviews.columns = reviews.columns.str.strip()
label_col = "Review Type" if "Review Type" in reviews.columns else "deceptive"

truthful_txt = " ".join(reviews.loc[reviews[label_col] == "truthful", "text"].astype(str))
deceptive_txt = " ".join(reviews.loc[reviews[label_col] != "truthful", "text"].astype(str))

for title, corpus in [("Truthful", truthful_txt), ("Fake", deceptive_txt)]:
    wc = WordCloud(width=1000, height=500, background_color="blue").generate(corpus)
    plt.figure(figsize=(10, 5))
    plt.imshow(wc, interpolation="bilinear")
    plt.axis("off")
    plt.title(f"{title} WordCloud")
    plt.tight_layout()
    plt.show()

