package com.example.roundrobinschedule;

import javafx.animation.Animation;
import javafx.animation.FillTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.net.URL;
import java.util.*;

public class Controller implements Initializable {
    @FXML
    private Button ganttChartBTN;
    @FXML
    private Label numberOfProcessLabel;
    @FXML
    private Label timeQuantumLabel;
    @FXML
    private Label arrivalTimeofProcessLabel;
    @FXML
    private Label burstTimeofProcessLabel;
    @FXML
    private TextField numberOfProcessTF;
    @FXML
    private TextField burstTimeOfProcessTF;
    @FXML
    private TextField timeQuantumTF;
    @FXML
    private TextField arrivalTimeOfProcessTF;
    @FXML
    private Button numberOfProcessBTN;
    @FXML
    private Button arrivalTimeOfProcessBTN;
    @FXML
    private Button burstTimeOfProcessBTN;
    @FXML
    private Button timeQuantumBTN;
    @FXML
    private TableView<DataRow> table;
    @FXML
    private TableColumn<DataRow,Integer> pIdCol;
    @FXML
    private TableColumn<DataRow,Integer> BTCol;
    @FXML
    private TableColumn<DataRow,Integer> TaTCol;
    @FXML
    private TableColumn<DataRow,Integer> waitingTimeCol;
    @FXML
    private TableColumn<DataRow,Integer> responseTimeCol;
    @FXML
    private Label aTaTLabel;
    @FXML
    private Label aRTLabel;
    @FXML
    private Label aWTLabel;
    Integer numberOfProcess;
    Integer timeQuantum;
    Integer[] arrivalTimeOfProcesses;
    Integer[] burstTimeOfProcesses;
    float   averageResponseTime=0 , averageWaitingTime=0 , averageTaT=0;
    static Integer mn = Integer.MAX_VALUE;
    public void BurstTimeOfProcessBtnOnClick()//DONE
    {
        if(burstTimeOfProcessTF.getText().matches("^(?!.*(?:,|^)0(?:,|$))\\d+(,\\d+)*$")) {
            burstTimeOfProcesses =  new Integer[numberOfProcess];
            String burstTimeOfProcess = burstTimeOfProcessTF.getText();
            String[] burstTimeOfProcessSplit = burstTimeOfProcess.split(",");
            int[] numericalValuesOfBurstTime = new int[burstTimeOfProcessSplit.length];
            for (int i = 0; i < numberOfProcess; i++) {
                numericalValuesOfBurstTime[i] = Integer.parseInt(burstTimeOfProcessSplit[i]);
                burstTimeOfProcesses[i] = numericalValuesOfBurstTime[i];
            }
            //RRS.setBurstTime(numericalValuesOfBurstTime);
            burstTimeOfProcessTF.setText("");
            burstTimeofProcessLabel.setTextFill(Color.GREEN);
            timeQuantumBTN.setDisable(false);
            burstTimeOfProcessBTN.setDisable(true);
        }
        else{
            System.out.println("not matching");
            try {
                burstTimeofProcessLabel.setText("The input given is not Valid ");
                burstTimeofProcessLabel.setTextFill(Color.RED);
                burstTimeOfProcessTF.setText("");
                Timeline timeline = new Timeline();
                Duration delay = Duration.seconds(2);

                KeyFrame keyFrame = new KeyFrame(delay, new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent event) {
                        burstTimeofProcessLabel.setTextFill(Color.BLACK);
                        burstTimeofProcessLabel.setText("Enter burst time of processes");
                    }
                });
                timeline.getKeyFrames().add(keyFrame);
                timeline.play();
            } catch (Exception e) {
            }
        }
    }
    public void timeQuantumBTNOnClick() //DONE
    {
        if(timeQuantumTF.getText().matches("^(?!0)\\d+$"))
        {
            timeQuantum = Integer.parseInt(timeQuantumTF.getText());
            timeQuantumTF.setText("");
            timeQuantumBTN.setDisable(true);
            timeQuantumLabel.setTextFill(Color.GREEN);
            calculate();
            aTaTLabel.setText("The average turn around time : " + averageTaT);
            aWTLabel.setText("The average  wait time : " + averageWaitingTime);
            aRTLabel.setText("The average  response time : " + averageResponseTime);
        }
        else {
            try {
                timeQuantumLabel.setText("The input given is not Valid ");
                timeQuantumLabel.setTextFill(Color.RED);
                timeQuantumTF.setText("");
                Timeline timeline = new Timeline();
                Duration delay = Duration.seconds(2);

                KeyFrame keyFrame = new KeyFrame(delay, new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent event) {
                        timeQuantumLabel.setTextFill(Color.BLACK);
                        timeQuantumLabel.setText("Enter Time quantum:");
                    }
                });
                timeline.getKeyFrames().add(keyFrame);
                timeline.play();
            } catch (Exception e) {
            }
        }

    }
    public void numberOfProcessBTNOnClick()//DONE
    {
        if (numberOfProcessTF.getText().matches("^(?!0)\\d+$"))
        {
            numberOfProcess = Integer.parseInt(numberOfProcessTF.getText());
            arrivalTimeOfProcessBTN.setDisable(false);
            numberOfProcessTF.setText("");
            numberOfProcessBTN.setDisable(true);
            numberOfProcessLabel.setTextFill(Color.GREEN);
        }
        else {
            try {
                numberOfProcessLabel.setText("The input given is not Valid ");
                numberOfProcessLabel.setTextFill(Color.RED);
                numberOfProcessTF.setText("");
                Timeline timeline = new Timeline();
                Duration delay = Duration.seconds(2);

                KeyFrame keyFrame = new KeyFrame(delay, new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent event) {
                        numberOfProcessLabel.setTextFill(Color.BLACK);
                        numberOfProcessLabel.setText("Enter the number of process:");
                    }
                });
                timeline.getKeyFrames().add(keyFrame);
                timeline.play();
            } catch (Exception e) {
                System.out.println(e);
            }
        }

    }
    public void arrivalTimeOfProcessBTNOnClick()//DONE
    {
        if(arrivalTimeOfProcessTF.getText().matches("^\\d+(,\\d+)*$"))
        {
            arrivalTimeOfProcesses =  new Integer[numberOfProcess];
            String arrivalTimeOfProcessSTR = arrivalTimeOfProcessTF.getText();
            String[] arrivalTimeOfProcessSplit = arrivalTimeOfProcessSTR.split(",");
            int[] arrivalTimOfProcessNumerical = new int[arrivalTimeOfProcessSplit.length];
            for(int i = 0 ; i < numberOfProcess; i++)
            {
                arrivalTimOfProcessNumerical[i] = Integer.parseInt(arrivalTimeOfProcessSplit[i]);
                arrivalTimeOfProcesses[i] = arrivalTimOfProcessNumerical[i];
            }
            arrivalTimeOfProcessBTN.setDisable(true);
            arrivalTimeOfProcessTF.setText("");
            arrivalTimeofProcessLabel.setTextFill(Color.GREEN);
            burstTimeOfProcessBTN.setDisable(false);
        }
        else
        {
            try {
                arrivalTimeofProcessLabel.setText("The input given is not Valid ");
                arrivalTimeofProcessLabel.setTextFill(Color.RED);
                arrivalTimeOfProcessTF.setText("");
                Timeline timeline = new Timeline();
                Duration delay = Duration.seconds(2);

                KeyFrame keyFrame = new KeyFrame(delay, new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent event) {
                        arrivalTimeofProcessLabel.setTextFill(Color.BLACK);
                        arrivalTimeofProcessLabel.setText("Enter arrival time of process:");
                    }
                });
                timeline.getKeyFrames().add(keyFrame);
                timeline.play();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
    List<Process>processes = new ArrayList<>();
    public void calculate()
    {

        for (int i = 0 ; i < numberOfProcess ; i++)
        {
            Process process = new Process();
            process.id = i + 1;
            process.arrivalTime = arrivalTimeOfProcesses[i];
            process.burstTime = burstTimeOfProcesses[i];
            process.remainingTime = burstTimeOfProcesses[i];
            processes.add(process);
            mn = Math.min(mn,processes.get(i).arrivalTime);
        }
        for (Process process : processes)
        {
            process.arrivalTime -= mn;
        }
        for(Process p  :processes){
            System.out.println(p.arrivalTime);
        }
        roundRobin(processes,timeQuantum);
        ObservableList<DataRow> observableList = FXCollections.observableArrayList();
        for(int i = 0 ; i < numberOfProcess ; i++)
        {
            averageResponseTime += processes.get(i).responseTime;
            averageTaT +=processes.get(i).turnAroundTime;
            averageWaitingTime += processes.get(i).waitingTime;
            observableList.add(new DataRow(processes.get(i).id,processes.get(i).responseTime , processes.get(i).burstTime , processes.get(i).turnAroundTime , processes.get(i).waitingTime));
        }
        table.setItems(observableList);
        averageResponseTime /= numberOfProcess;
        averageTaT /=numberOfProcess;
        averageWaitingTime /= numberOfProcess;
    }
    public static void roundRobin(List<Process> processes, int quantum) {
        int time = mn;
        Queue<Process> readyQueue = new LinkedList<>();

        // Initial population of the queue
        for (Process process : processes) {
            if (process.arrivalTime == 0) {
                readyQueue.add(process);
            }
        }

        while (!readyQueue.isEmpty()) {
            Process currentProcess = readyQueue.poll();

            if (currentProcess.remainingTime > 0) {
                if (!currentProcess.isResponseTimeRecorded) {
                    currentProcess.responseTime = time - (currentProcess.arrivalTime + mn);
                    currentProcess.isResponseTimeRecorded = true;
                }

                int execTime = Math.min(currentProcess.remainingTime, quantum);
                currentProcess.remainingTime -= execTime;
                time += execTime;

                // Check for new arrivals in the duration that the current process runs
                for (Process process : processes) {
                    if (process.arrivalTime > time - execTime && process.arrivalTime <= time) {
                        readyQueue.add(process);
                    }
                }

                // If the process is still not finished, push it back into the queue
                if (currentProcess.remainingTime > 0) {
                    readyQueue.add(currentProcess);
                } else {
                    currentProcess.completionTime = time ;
                   // System.out.print(currentProcess.completionTime + " ");
                    currentProcess.turnAroundTime = currentProcess.completionTime - (currentProcess.arrivalTime + mn);
                    System.out.print(currentProcess.turnAroundTime + " ");
                    currentProcess.waitingTime = currentProcess.turnAroundTime - currentProcess.burstTime;
                }
            }
        }
    }

    public void ganttChartBTNOnClick()
    {
        int[] at = new int[numberOfProcess];
        int[] bt = new int[numberOfProcess];

        for (int i = 0; i < numberOfProcess; i++) {
            at[i] = (processes.get(i).arrivalTime) ;
            bt[i] = burstTimeOfProcesses[i];
        }

        String imagePath = GanttChartGenerator.generateGanttChart(numberOfProcess,
                at,
                bt,
                timeQuantum , mn);

        System.out.println(imagePath);

        Image image = new Image(new File(imagePath).toURI().toString());
        ImageView imageView = new ImageView(image);
        Stage imageStage = new Stage();
        StackPane root = new StackPane();

        root.getChildren().add(imageView);

        Scene scene = new Scene(root, image.getWidth(), image.getHeight());
        imageStage.setScene(scene);
        imageStage.setTitle("Generated Gantt Chart");
        imageStage.show();
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        pIdCol.setCellValueFactory(new PropertyValueFactory<>("PID"));
        BTCol.setCellValueFactory(new PropertyValueFactory<>("burstTime"));
        TaTCol.setCellValueFactory(new PropertyValueFactory<>("turnAroundTime"));
        waitingTimeCol.setCellValueFactory(new PropertyValueFactory<>("waitingTime"));
        responseTimeCol.setCellValueFactory(new PropertyValueFactory<>("responseTime"));
    }
}