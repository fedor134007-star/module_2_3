package org.example;

import org.example.controller.label.LabelController;
import org.example.controller.label.LabelControllerImpl;
import org.example.controller.post.PostController;
import org.example.controller.post.PostControllerImpl;
import org.example.controller.writer.WriterController;
import org.example.controller.writer.WriterControllerImpl;
import org.example.model.Label;
import org.example.model.Post;
import org.example.model.Writer;
import org.example.repository.GenericRepository;
import org.example.repository.hibernate.LabelRepository;
import org.example.repository.hibernate.PostRepository;
import org.example.repository.hibernate.WriterRepository;
import org.example.service.label.LabelService;
import org.example.service.label.LabelServiceImpl;
import org.example.service.post.PostService;
import org.example.service.post.PostServiceImpl;
import org.example.service.writer.WriterService;
import org.example.service.writer.WriterServiceImpl;
import org.example.view.LabelView.LabelView;
import org.example.view.LabelView.LabelViewImpl;
import org.example.view.PostView.PostView;
import org.example.view.PostView.PostViewImpl;
import org.example.view.WriterView.WriterView;
import org.example.view.WriterView.WriterViewImpl;

import java.util.Scanner;

public class ConsoleApplication {
    public void run() {
        boolean exit = true;
        Scanner scanner = new Scanner(System.in);

        ///  init repository
        GenericRepository<Label, Long> labelRepository = LabelRepository.getInstance();
        GenericRepository<Post, Long> postRepository = PostRepository.getInstance();
        GenericRepository<Writer, Long> writerRepository = WriterRepository.getInstance();

        /// init service
        WriterService writerService = new WriterServiceImpl(writerRepository);
        LabelService labelService = new LabelServiceImpl(labelRepository);
        PostService postService = new PostServiceImpl(postRepository);

        ///  init controller
        WriterController writerController = new WriterControllerImpl(writerService);
        PostController postController = new PostControllerImpl(postService);
        LabelController labelController = new LabelControllerImpl(labelService);

        /// init view
        WriterView writerView = new WriterViewImpl(writerController, scanner);
        PostView postView = new PostViewImpl(postController, writerController, scanner);
        LabelView labelView = new LabelViewImpl(labelController, postController, scanner);

        while (exit) {
            System.out.println("Добро пожаловать в консольное приложение\nЧто бы продолжить работу выберете пункт из меню");
            System.out.println("1 - Пользователи");
            System.out.println("2 - Посты");
            System.out.println("3 - Лейблы");
            System.out.println("0 - Выход из программы");
            String text = scanner.nextLine();

            if (text.equalsIgnoreCase("1")) {
                writerView.mainMenu();
            } else if (text.equalsIgnoreCase("2")) {
                postView.mainMenu();
            } else if (text.equalsIgnoreCase("3")) {
                labelView.mainMenu();
            } else if (text.equalsIgnoreCase("N")) {
                exit = false;
            }
        }
        scanner.close();
        System.out.println("Вы вышли из программы");
    }
}
