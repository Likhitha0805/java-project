package com.knowledge;

import com.mongodb.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import static com.mongodb.client.model.Filters.eq;

public class KnowledgeDAO {
    private MongoCollection<Document> collection;

    public KnowledgeDAO() {
        MongoClient client = new MongoClient("localhost", 27017);
        MongoDatabase database = client.getDatabase("knowledge_db");
        collection = database.getCollection("knowledge");
    }

    // CREATE
    public void addKnowledge(Knowledge knowledge) {
        Document doc = new Document("title", knowledge.getTitle())
                .append("description", knowledge.getDescription())
                .append("author", knowledge.getAuthor());
        collection.insertOne(doc);
        System.out.println("✅ Knowledge Added Successfully!");
    }

    // READ
    public void viewAllKnowledge() {
        System.out.println("\n📚 All Knowledge Records:");
        for (Document doc : collection.find()) {
            System.out.println(doc.toJson());
        }
    }

    // UPDATE
    public void updateKnowledge(String title, String newDescription) {
        collection.updateOne(eq("title", title),
                new Document("$set", new Document("description", newDescription)));
        System.out.println("✏️ Knowledge Updated Successfully!");
    }

    // DELETE
    public void deleteKnowledge(String title) {
        collection.deleteOne(eq("title", title));
        System.out.println("🗑️ Knowledge Deleted Successfully!");
    }
}
