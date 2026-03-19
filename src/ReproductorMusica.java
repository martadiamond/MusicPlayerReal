
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

//how to play audio with java (.wav .au .aiff)

public class ReproductorMusica {
    public static void main(String[] args) {
        String filePath = "src//Justin_Bieber_-_Off_My_Face_Live_from_Paris_48KBPS.wav";
        String f2 = "src\\Ed Sheeran - Perfect (Official Music Video).wav";
        File file = new File(filePath);
        File file2 = new File(f2);
        int respuesta;

        try (Scanner sc = new Scanner(System.in); // only we can use resources if it has an auto close option.
                AudioInputStream audioStrem = AudioSystem.getAudioInputStream(file);
                AudioInputStream audio2 = AudioSystem.getAudioInputStream(file2)) { // if we put it here, we don't
                                                                                    // need to use finally

            Clip clip = AudioSystem.getClip(); // clip, music player
            clip.open(audioStrem);
            FloatControl volume = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);

            Clip clip2 = AudioSystem.getClip(); // clip, music player
            clip2.open(audio2);
            FloatControl volume2 = (FloatControl) clip2.getControl(FloatControl.Type.MASTER_GAIN);

            // clip.start();// when we start the clip we imediately finsh program we need to
            // wait to keep clip open

            String response;
            do {
                System.out.print(
                        " 1- Cancion 1 Off my face- Justin \n 2- Cancion2 Perfect- Edd Sheeran \n 3- salir \n Introduce tu respuesta: ");
                respuesta = sc.nextInt();
                response = "";

                if (respuesta == 1) {
                    while (!response.equals("Q")) {
                        System.out.print(
                                " P = Play \n S = Stop \n R = Restart \n Q = Quit \n U = Volume up \n D = volume down \n E = Volume even more down \n Choose ur option:");
                        response = sc.next().toUpperCase();

                        switch (response) {
                            case "P" -> clip.start();
                            case "S" -> clip.stop();
                            case "R" -> clip.setMicrosecondPosition(0);
                            case "Q" -> clip.close();
                            case "U" -> volume.setValue(0.0f);
                            case "D" -> volume.setValue(-10.0f);
                            case "E" -> volume.setValue(-30.0f);

                            default -> System.out.println("Invalid option");
                        }
                        System.out.println();

                    }
                }
                if (respuesta == 2) {
                    while (!response.equals("Q")) {
                        System.out.print(
                                " P = Play \n S = Stop \n R = Restart \n Q = Quit \n U = Volume up \n D = volume down \n E = Volume even more down \n Choose ur option:");
                        response = sc.next().toUpperCase();

                        switch (response) {
                            case "P" -> clip2.start();
                            case "S" -> clip2.stop();
                            case "R" -> clip2.setMicrosecondPosition(0);
                            case "Q" -> clip2.close();
                            case "U" -> volume2.setValue(0.0f);
                            case "D" -> volume2.setValue(-10.0f);
                            case "E" -> volume2.setValue(-30.0f);

                            default -> System.out.println("Invalid option");
                        }
                        System.out.println();

                    }

                }
            } while (respuesta != 3);
            // System.out.println("No problems detected");

        } catch (FileNotFoundException e) {
            System.out.println("Could not locate file");
        } catch (LineUnavailableException e) {
            System.out.println("Unable to access audio resources");
        } catch (UnsupportedAudioFileException e) {
            System.out.println("Audio file is not supportedd");
        } catch (IOException e) {
            System.out.println("SOMETHING WENT WRONG");
        } finally {
            System.out.println("Byeee");

        }
    }
}
