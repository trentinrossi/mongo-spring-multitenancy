package br.com.fullcustom.multitenancy.config;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import br.com.fullcustom.multitenancy.domain.Post;
import br.com.fullcustom.multitenancy.domain.User;
import br.com.fullcustom.multitenancy.dto.AuthorDTO;
import br.com.fullcustom.multitenancy.dto.CommentDTO;
import br.com.fullcustom.multitenancy.repository.PostRepository;
import br.com.fullcustom.multitenancy.repository.UserRepository;

@Configuration
public class Instantiation implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
	private PostRepository postReposiroty;

    @Override
    public void run(String... args) throws Exception {
        var sdf = new SimpleDateFormat("dd/MM/yyyy");
		sdf.setTimeZone(TimeZone.getTimeZone("GMT"));

        userRepository.deleteAll();
        postReposiroty.deleteAll();

        var maria = new User(null, "Maria Brown", "maria@gmail.com");
        var alex = new User(null, "Alex Green", "alex@gmail.com");
        var bob = new User(null, "Bob Grey", "bob@gmail.com");

        userRepository.saveAll(List.of(maria, alex, bob));

        var post1 = new Post(null, sdf.parse("21/03/2018"), "Partiu viagem", "Vou viajar para São Paulo. Abraços!", new AuthorDTO(maria));
        var post2 = new Post(null, sdf.parse("23/03/2018"), "Bom dia", "Acordei feliz hoje!", new AuthorDTO(maria));
        
        var c1 = new CommentDTO("Boa viagem mano!", sdf.parse("21/03/2018"), new AuthorDTO(alex));
		var c2 = new CommentDTO("Aproveite", sdf.parse("22/03/2018"), new AuthorDTO(bob));
		var c3 = new CommentDTO("Tenha um ótimo dia!", sdf.parse("23/03/2018"), new AuthorDTO(alex));

		post1.getComments().addAll(List.of(c1, c2));
		post2.getComments().addAll(List.of(c3));

        postReposiroty.saveAll(List.of(post1, post2));

        maria.getPosts().addAll(List.of(post1, post2));        
		userRepository.save(maria);
    }

}
