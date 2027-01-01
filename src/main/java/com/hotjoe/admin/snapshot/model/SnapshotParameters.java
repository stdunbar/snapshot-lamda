package com.hotjoe.admin.snapshot.model;
/*
 *     "volumeId": "vol-0c4077e79d2c5034d",
 *     "description":"Jenkins Snapshot",
 *     "name": "jenkins-snapshot",
 *     "numSnapshotsToKeep", "10"
 */
public record SnapshotParameters (String volumeId, String description, String name, Integer numSnapshotsToKeep) {

}
