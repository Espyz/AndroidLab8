package com.example.lab8;

import com.google.gson.annotations.SerializedName;

public class ResponseModels {
    public int id;
    public String slug;

    @SerializedName("specialty_name")
    public String name;

    @SerializedName("specialty_name_en")
    public String nameEn;

    @SerializedName("math_point")
    public int mathPoint;

    @SerializedName("rus_point")
    public int rusPoint;

    @SerializedName("itk_point")
    public int itkPoint;

    @SerializedName("chem_point")
    public int chemPoint;

    @SerializedName("soc_point")
    public int socPoint;

    @SerializedName("phys_point")
    public int physPoint;

    @SerializedName("en_point")
    public int enPoint;

    @SerializedName("content_ru")
    public String contentRu;

    public String url;
    public boolean approved;

    public String getName() {
        return name;
    }
}
