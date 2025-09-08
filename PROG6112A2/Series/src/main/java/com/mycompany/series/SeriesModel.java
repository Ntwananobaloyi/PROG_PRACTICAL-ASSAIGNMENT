/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.series;

/**
 *
 * @author RC_Student_lab
 */
class SeriesModel {
    public String SeriesName;
    public String SeriesAgeRestriction;
    public String SeriesEpisodes;
    public String SeriesID;
    
    public SeriesModel(String name,String ageRestriction,String episodes,String id){
        this.SeriesName = name;
        this.SeriesAgeRestriction = ageRestriction;
        this.SeriesEpisodes = episodes;
        this.SeriesID = id;
    }
}
