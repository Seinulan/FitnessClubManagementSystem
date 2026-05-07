package org.example;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.List;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.set;

public class Main {
    public static void main(String[] args) {
        String uri = "mongodb+srv://alanusseinovkz_db_user:3orPKaYBhiMLBDnF@cluster0.tr30rij.mongodb.net/?appName=Cluster0";

        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("fitness_club_db");

            MongoCollection<Document> collection = database.getCollection("members");

            System.out.println("✅ Successful Connection to MongoDB!");


            System.out.println("\n--- 1. CREATE: Adding New Client ---");
            Document subscription = new Document("plan", "Premium Annual")
                    .append("start_date", "2026-05-01")
                    .append("status", "Active");

            Document newMember = new Document("_id", new ObjectId())
                    .append("first_name", "Alex")
                    .append("last_name", "Smith")
                    .append("email", "alex.smith@example.com")
                    .append("phone", "555-0999")
                    .append("subscriptions", List.of(subscription));

            collection.insertOne(newMember);
            System.out.println("New Client Added!");


            System.out.println("\n--- 2. READ: Finding Client ---");
            Document foundMember = collection.find(eq("email", "alex.smith@example.com")).first();
            if (foundMember != null) {
                System.out.println("Client Found: " + foundMember.toJson());
            }


            System.out.println("\n--- 3. UPDATE: Updating Data ---");
            collection.updateOne(eq("email", "alex.smith@example.com"), set("phone", "111-2222"));
            System.out.println("Phone Number Updated to 111-2222.");


            System.out.println("\n--- 4. DELETE: Deleting Client ---");


        } catch (Exception e) {
            System.err.println("❌ Connection Error: " + e.getMessage());
        }
    }
}
