package com.example.mytunes;

@Override
public void start(Stage stage) throws Exception {

    DBInitializer.init();

    Parent root = FXMLLoader.load(getClass().getResource("/views/MainView.fxml"));
    stage.setScene(new Scene(root));
    stage.setTitle("MyTunes");
    stage.show();
}