package com.example.courseenrollment.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import java.text.DecimalFormat;

@FacesConverter("feeConverter")
public class FeeConverter implements Converter {

    private static final DecimalFormat CURRENCY_FORMAT = new DecimalFormat("$#,##0.00");

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        // Remove currency symbols and commas
        String cleanValue = value.replaceAll("[$,]", "").trim();

        try {
            return Double.parseDouble(cleanValue);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid fee format");
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value == null) {
            return "";
        }

        if (value instanceof Double || value instanceof Float) {
            return CURRENCY_FORMAT.format(((Number) value).doubleValue());
        }

        return value.toString();
    }
}
