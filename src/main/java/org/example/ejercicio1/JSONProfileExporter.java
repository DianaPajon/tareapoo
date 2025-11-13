package org.example.ejercicio1;

public class JSONProfileExporter implements IProfileExporter{
    @Override
    public String export(UserProfile profile) {
        return "{\n" +
                "  \"username\": \"" + profile.getUsername() + "\",\n" +
                "  \"email\": \"" + profile.getEmail() + "\",\n" +
                "  \"password\": \"" + profile.getPassword() + "\"\n" +
                "}";
    }
}
