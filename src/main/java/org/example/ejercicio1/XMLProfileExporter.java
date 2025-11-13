package org.example.ejercicio1;

public class XMLProfileExporter implements IProfileExporter {
    @Override
    public String export(UserProfile profile) {
        return "<UserProfile>\n" +
                "  <username>" + profile.getUsername() + "</username>\n" +
                "  <email>" + profile.getEmail() + "</email>\n" +
                "  <password>" + profile.getPassword() + "</password>\n" +
                "</UserProfile>";
    }
}
