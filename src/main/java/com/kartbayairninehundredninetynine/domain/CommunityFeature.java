package com.kartbayairninehundredninetynine.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="community_features")
@Getter @Setter @NoArgsConstructor
public class CommunityFeature {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="community_feature_id")
	private Integer communityFeatureId;
    
  	@Column(name="feature_name")
	private String featureName;
    
  	@Column(name="feature_description")
	private String featureDescription;
    
	




}
