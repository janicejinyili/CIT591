import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import file.MovieDB;

class MovieTriviaTest {

	// instance of movie trivia object to test
	MovieTrivia mt;
	// instance of movieDB object
	MovieDB movieDB;

	@BeforeEach
	void setUp() throws Exception {
		// initialize movie trivia object
		mt = new MovieTrivia();

		// set up movie trivia object
		mt.setUp("moviedata.txt", "movieratings.csv");

		// get instance of movieDB object from movie trivia object
		movieDB = mt.movieDB;
	}

	@Test
	void testSetUp() {
		assertEquals(6, movieDB.getActorsInfo().size(),
				"actorsInfo should contain 6 actors after reading moviedata.txt.");
		assertEquals(7, movieDB.getMoviesInfo().size(),
				"moviesInfo should contain 7 movies after reading movieratings.csv.");

		assertEquals("meryl streep", movieDB.getActorsInfo().get(0).getName(),
				"\"meryl streep\" should be the name of the first actor in actorsInfo.");
		assertEquals(3, movieDB.getActorsInfo().get(0).getMoviesCast().size(),
				"The first actor listed in actorsInfo should have 3 movies in their moviesCasted list.");
		assertEquals("doubt", movieDB.getActorsInfo().get(0).getMoviesCast().get(0),
				"\"doubt\" should be the name of the first movie in the moviesCasted list of the first actor listed in actorsInfo.");

		assertEquals("doubt", movieDB.getMoviesInfo().get(0).getName(),
				"\"doubt\" should be the name of the first movie in moviesInfo.");
		assertEquals(79, movieDB.getMoviesInfo().get(0).getCriticRating(),
				"The critics rating for the first movie in moviesInfo is incorrect.");
		assertEquals(78, movieDB.getMoviesInfo().get(0).getAudienceRating(),
				"The audience rating for the first movie in moviesInfo is incorrect.");
	}

	@Test
	void testInsertActor() {

		// try to insert new actor with new movies
		mt.insertActor("test1", new String[] { "testmovie1", "testmovie2" }, movieDB.getActorsInfo());
		assertEquals(7, movieDB.getActorsInfo().size(),
				"After inserting an actor, the size of actorsInfo should have increased by 1.");
		assertEquals("test1", movieDB.getActorsInfo().get(movieDB.getActorsInfo().size() - 1).getName(),
				"After inserting actor \"test1\", the name of the last actor in actorsInfo should be \"test1\".");
		assertEquals(2, movieDB.getActorsInfo().get(movieDB.getActorsInfo().size() - 1).getMoviesCast().size(),
				"Actor \"test1\" should have 2 movies in their moviesCasted list.");
		assertEquals("testmovie1",
				movieDB.getActorsInfo().get(movieDB.getActorsInfo().size() - 1).getMoviesCast().get(0),
				"\"testmovie1\" should be the first movie in test1's moviesCasted list.");

		// try to insert existing actor with new movies
		mt.insertActor("   Meryl STReep      ", new String[] { "   DOUBT      ", "     Something New     " },
				movieDB.getActorsInfo());
		assertEquals(7, movieDB.getActorsInfo().size(),
				"Since \"meryl streep\" is already in actorsInfo, inserting \"   Meryl STReep      \" again should not increase the size of actorsInfo.");

		// look up and inspect movies for existing actor
		// note, this requires the use of properly implemented selectWhereActorIs method
		// you can comment out these two lines until you have a selectWhereActorIs
		// method
		assertEquals(4, mt.selectWhereActorIs("meryl streep", movieDB.getActorsInfo()).size(),
				"After inserting Meryl Streep again with 2 movies, only one of which is not on the list yet, the number of movies \"meryl streep\" appeared in should be 4.");
		assertTrue(mt.selectWhereActorIs("meryl streep", movieDB.getActorsInfo()).contains("something new"),
				"After inserting Meryl Streep again with a new Movie \"     Something New     \", \"somenthing new\" should appear as one of the movies she has appeared in.");

		// TODO add additional test case scenarios
		
		// Scenario 1. try to insert existing actor with existing movies
		mt.insertActor("   Meryl Streep      ", new String[] { "   THE POST " },
				movieDB.getActorsInfo());
		assertEquals(7, movieDB.getActorsInfo().size(),
				"Since \"meryl streep\" is already in actorsInfo, inserting \"   Meryl Streep      \" again should not increase the size of actorsInfo.");
		assertEquals(4, mt.selectWhereActorIs("meryl streep", movieDB.getActorsInfo()).size(),
				"After inserting Meryl Streep again with 1 existing movie, the number of movies should still be 3.");
		assertTrue(mt.selectWhereActorIs("meryl streep", movieDB.getActorsInfo()).contains("the post"),
				"After inserting Meryl Streep again, \"the post\" should still appear as one of the movies she has appeared in.");

		// Scenario 2. try to insert a new actor with no movie
		mt.insertActor("Jinyi", new String[0] ,
				movieDB.getActorsInfo());
		assertEquals(8, movieDB.getActorsInfo().size(),
				"Since Jinyi is a new actor, the size of actorsInfo should be 8 now.");
		assertEquals(0, mt.selectWhereActorIs("jinyi", movieDB.getActorsInfo()).size(),
				"After inserting Jinyi as an actor with no movies, the number of movies she casted in should be 0");

		// Scenario 3. try to insert a new actor with new movie

		mt.insertActor("Sakurai Takahiro", new String[] { "   Final Fantasy vii " }, movieDB.getActorsInfo());
		assertEquals(9, movieDB.getActorsInfo().size(),
				"After inserting an actor, the size of actorsInfo should have increased by 1.");
		assertEquals("sakurai takahiro", movieDB.getActorsInfo().get(movieDB.getActorsInfo().size() - 1).getName(),
				"After inserting actor Sakurai Takahiro, the name of the last actor in actorsInfo should be sakurai takahiro.");
		assertEquals(1, movieDB.getActorsInfo().get(movieDB.getActorsInfo().size() - 1).getMoviesCast().size(),
				"Actor Sakurai Takahiro should have 1 movie in their moviesCasted list.");
		assertEquals("final fantasy vii",
				movieDB.getActorsInfo().get(movieDB.getActorsInfo().size() - 1).getMoviesCast().get(0),
				"final fantasy vii should be the movie in the moviesCasted list.");
		
		// Scenario 4. try to insert an existing actor(different format) with new and existing movies

				mt.insertActor("   SAKURAI Takahiro", new String[] { "   FINAL Fantasy VII ", "   FINAL Fantasy VII RE "  }, movieDB.getActorsInfo());
				assertEquals(9, movieDB.getActorsInfo().size(),
						"After inserting an actor, the size of actorsInfo should not change.");
				assertEquals("sakurai takahiro", movieDB.getActorsInfo().get(movieDB.getActorsInfo().size() - 1).getName(),
						"The name of the last actor in actorsInfo should still be sakurai takahiro.");
				assertEquals(2, movieDB.getActorsInfo().get(movieDB.getActorsInfo().size() - 1).getMoviesCast().size(),
						"Actor Sakurai Takahiro should have 2 movies in their moviesCasted list.");
				assertEquals("final fantasy vii re",
						movieDB.getActorsInfo().get(movieDB.getActorsInfo().size() - 1).getMoviesCast().get(1),
						"final fantasy vii re should be the second movie in the moviesCasted list.");

	}

	@Test
	void testInsertRating() {

		// try to insert new ratings for new movie
		mt.insertRating("testmovie", new int[] { 79, 80 }, movieDB.getMoviesInfo());
		assertEquals(8, movieDB.getMoviesInfo().size(),
				"After inserting ratings for a movie that is not in moviesInfo yet, the size of moviesInfo should increase by 1.");
		assertEquals("testmovie", movieDB.getMoviesInfo().get(movieDB.getMoviesInfo().size() - 1).getName(),
				"After inserting a rating for \"testmovie\", the name of the last movie in moviessInfo should be \"testmovie\".");
		assertEquals(79, movieDB.getMoviesInfo().get(movieDB.getMoviesInfo().size() - 1).getCriticRating(),
				"The critics rating for \"testmovie\" is incorrect.");
		assertEquals(80, movieDB.getMoviesInfo().get(movieDB.getMoviesInfo().size() - 1).getAudienceRating(),
				"The audience rating for \"testmovie\" is incorrect.");

		// try to insert new ratings for existing movie
		mt.insertRating("doubt", new int[] { 100, 100 }, movieDB.getMoviesInfo());
		assertEquals(8, movieDB.getMoviesInfo().size(),
				"Since \"doubt\" is already in moviesInfo, inserting ratings for it should not increase the size of moviesInfo.");

		// look up and inspect movies based on newly inserted ratings
		// note, this requires the use of properly implemented selectWhereRatingIs
		// method
		// you can comment out these two lines until you have a selectWhereRatingIs
		// method
		assertEquals(1, mt.selectWhereRatingIs('>', 99, true, movieDB.getMoviesInfo()).size(),
				"After inserting a critic rating of 100 for \"doubt\", there should be 1 movie in moviesInfo with a critic rating greater than 99.");
		assertTrue(mt.selectWhereRatingIs('>', 99, true, movieDB.getMoviesInfo()).contains("doubt"),
				"After inserting the rating for \"doubt\", \"doubt\" should appear as a movie with critic rating greater than 99.");

		// TODO add additional test case scenarios
		
		// Scenario 1: try to insert out of bound ratings for a new movie
		mt.insertRating("testmovie1", new int[] { -1, 80 }, movieDB.getMoviesInfo());
		assertEquals(8, movieDB.getMoviesInfo().size(),
				"The size of moviesInfo should not change.");
		assertEquals("testmovie", movieDB.getMoviesInfo().get(movieDB.getMoviesInfo().size() - 1).getName(),
				"The last movie in moviessInfo should still be \"testmovie\".");

		// Scenario 2: try to insert only one rating for a new movie
		mt.insertRating("testmovie2", new int[] {60}, movieDB.getMoviesInfo());
		assertEquals(8, movieDB.getMoviesInfo().size(),
				"The size of moviesInfo should not change.");
		assertEquals("testmovie", movieDB.getMoviesInfo().get(movieDB.getMoviesInfo().size() - 1).getName(),
				"The last movie in moviessInfo should still be \"testmovie\".");

		// Scenario 3: try to insert an null ratings for a new movie
		mt.insertRating("testmovie3", null, movieDB.getMoviesInfo());
		assertEquals(8, movieDB.getMoviesInfo().size(),
				"The size of moviesInfo should not change.");
		assertEquals("testmovie", movieDB.getMoviesInfo().get(movieDB.getMoviesInfo().size() - 1).getName(),
				"The last movie in moviessInfo should still be \"testmovie\".");
		
		// Scenario 4: try to insert new ratings for an existing movie
		mt.insertRating("  TESTMOVIE  ", new int[] { 100, 100 }, movieDB.getMoviesInfo());
		assertEquals(8, movieDB.getMoviesInfo().size(),
				"The size of moviesInfo should not change.");
		assertEquals("testmovie", movieDB.getMoviesInfo().get(movieDB.getMoviesInfo().size() - 1).getName(),
				"The last movie in the list should still be testmovie");
		assertEquals(100, movieDB.getMoviesInfo().get(movieDB.getMoviesInfo().size() - 1).getCriticRating(),
				"The critics rating for \"testmovie\" is incorrect.");
		assertEquals(100, movieDB.getMoviesInfo().get(movieDB.getMoviesInfo().size() - 1).getAudienceRating(),
				"The audience rating for \"testmovie\" is incorrect.");
		
	}

	@Test
	void testSelectWhereActorIs() {
		assertEquals(3, mt.selectWhereActorIs("meryl streep", movieDB.getActorsInfo()).size(),
				"The number of movies \"meryl streep\" has appeared in should be 3.");
		assertEquals("doubt", mt.selectWhereActorIs("meryl streep", movieDB.getActorsInfo()).get(0),
				"\"doubt\" should show up as first in the list of movies \"meryl streep\" has appeared in.");

		// TODO add additional test case scenarios
		
		//Scenario 1: try to query an existing actor with the different format of the string
		assertEquals(3, mt.selectWhereActorIs("   meRYL Streep   ", movieDB.getActorsInfo()).size(),
				"The number of movies \"meryl streep\" has appeared in should be 3.");
		assertEquals("doubt", mt.selectWhereActorIs("   meRYL Streep   ", movieDB.getActorsInfo()).get(0),
				"\"doubt\" should show up as first in the list of movies \"meryl streep\" has appeared in.");

		//Scenario 2: try to query an actor that doesn't exist in the actor list
		assertEquals(0, mt.selectWhereActorIs("jinyi", movieDB.getActorsInfo()).size(),
				"The number of movies \"jinyi\" has appeared in should be 0.");
		
		//Scenario 3: try to query an existing actor
		assertEquals(0, mt.selectWhereActorIs("   Brandon Krakowsky", movieDB.getActorsInfo()).size(),
				"The number of movies \"Brandon Krakowsky\" has appeared in should be 0.");
		
		//Scenario 4: try to query an existing actor
		assertEquals(2, mt.selectWhereActorIs("      BRAD Pitt", movieDB.getActorsInfo()).size(),
				"The number of movies \"Brad Pitt\" has appeared in should be 0.");
	}

	@Test
	void testSelectWhereMovieIs() {
		assertEquals(2, mt.selectWhereMovieIs("doubt", movieDB.getActorsInfo()).size(),
				"There should be 2 actors in \"doubt\".");
		assertEquals(true, mt.selectWhereMovieIs("doubt", movieDB.getActorsInfo()).contains("meryl streep"),
				"\"meryl streep\" should be an actor who appeared in \"doubt\".");
		assertEquals(true, mt.selectWhereMovieIs("doubt", movieDB.getActorsInfo()).contains("amy adams"),
				"\"amy adams\" should be an actor who appeared in \"doubt\".");

		// TODO add additional test case scenarios
		
		//Scenario 1: try to query a non-existent movie
		assertEquals(0, mt.selectWhereMovieIs("blablabla", movieDB.getActorsInfo()).size(),
				"There should be 0 actors in \"blablabla\".");

		//Scenario 2: try to query an existing movie with different string format
		assertEquals(2, mt.selectWhereMovieIs("DOUBT   ", movieDB.getActorsInfo()).size(),
				"There should be 2 actors in \"doubt\".");
	    assertEquals(true, mt.selectWhereMovieIs("DOUBT   ", movieDB.getActorsInfo()).contains("meryl streep"),
	    		"\"meryl streep\" should be an actor who appeared in \"doubt\".");
	    assertEquals(true, mt.selectWhereMovieIs("DOUBT   ", movieDB.getActorsInfo()).contains("amy adams"),
	    		"\"amy adams\" should be an actor who appeared in \"doubt\".");
		
	   //Scenario 3: try to query an existing movie 
	  	assertEquals(2, mt.selectWhereMovieIs("The Post   ", movieDB.getActorsInfo()).size(),
	  			"There should be 2 actors in \"The Post\".");
	  	assertEquals(true, mt.selectWhereMovieIs("The Post   ", movieDB.getActorsInfo()).contains("meryl streep"),
	  	    	"\"meryl streep\" should be an actor who appeared in \"The Post\".");
	  	    
    	//Scenario 4: try to query an existing movie 
		assertEquals(1, mt.selectWhereMovieIs("  Seven   ", movieDB.getActorsInfo()).size(),
				"There should be 1 actor in \"Seven\".");
		assertEquals(true, mt.selectWhereMovieIs("  Seven    ", movieDB.getActorsInfo()).contains("brad pitt"),
		    	"\"Brad Pitt\" should be an actor who appeared in \"Seven\".");
		
		
		
	}

	@Test
	void testSelectWhereRatingIs() {
		assertEquals(6, mt.selectWhereRatingIs('>', 0, true, movieDB.getMoviesInfo()).size(),
				"There should be 6 movies where critics rating is greater than 0.");
		assertEquals(0, mt.selectWhereRatingIs('=', 65, false, movieDB.getMoviesInfo()).size(),
				"There should be no movie where audience rating is equal to 65.");
		assertEquals(2, mt.selectWhereRatingIs('<', 30, true, movieDB.getMoviesInfo()).size(),
				"There should be 2 movies where critics rating is less than 30.");

		// TODO add additional test case scenarios
		//Scenario 1: try to input invalid operator
		assertEquals(0, mt.selectWhereRatingIs('%', 0, true, movieDB.getMoviesInfo()).size(),
				"There should be no match of movies.");
		//Scenario 2: try to input invalid target rating
		assertEquals(0, mt.selectWhereRatingIs('>', 1000, true, movieDB.getMoviesInfo()).size(),
				"There should be no match of movies.");
		//Scenario 3: try to find movies with >100 critic rating
		assertEquals(0, mt.selectWhereRatingIs('>', 100, true, movieDB.getMoviesInfo()).size(),
				"There should be no movie with rating > 100.");
		//Scenario 4: try to find movies with 78 audience rating
		assertEquals(1, mt.selectWhereRatingIs('=', 78, false, movieDB.getMoviesInfo()).size(),
				"There should be one match.");
		assertEquals("doubt", mt.selectWhereRatingIs('=', 78, false, movieDB.getMoviesInfo()).get(0),
				"doubt should be the movie that satisfies the requirement.");
	}

	@Test
	void testGetCoActors() {
		assertEquals(2, mt.getCoActors("meryl streep", movieDB.getActorsInfo()).size(),
				"\"meryl streep\" should have 2 co-actors.");
		assertTrue(mt.getCoActors("meryl streep", movieDB.getActorsInfo()).contains("tom hanks"),
				"\"tom hanks\" was a co-actor of \"meryl streep\".");
		assertTrue(mt.getCoActors("meryl streep", movieDB.getActorsInfo()).contains("amy adams"),
				"\"amy adams\" was a co-actor of \"meryl streep\".");

		// TODO add additional test case scenarios
		//Scenario 1: try to query a non-existent actor
		assertEquals(0, mt.getCoActors("jinyi", movieDB.getActorsInfo()).size(),
				"\"jinyi\" should have 0 co-actor.");
		
		//Scenario 2: try to query an existing actor with different string format
		assertEquals(2, mt.getCoActors("    Meryl Streep", movieDB.getActorsInfo()).size(),
				"\\\"meryl streep\\\" should have 2 co-actors.");
		
		//Scenario 3: try to query an existing actor
		assertEquals(0, mt.getCoActors("Brad Pitt", movieDB.getActorsInfo()).size(),
				"\"Brad Pitt\" should have 0 co-actor.");
		
		//Scenario 4: try to query an existing actor
		assertEquals(0, mt.getCoActors("    Brandon Krakowsky  ", movieDB.getActorsInfo()).size(),
				"\"Brandon Krakowsky\" should have 0 co-actor.");
		
	}

	@Test
	void testGetCommonMovie() {
		assertEquals(1, mt.getCommonMovie("meryl streep", "tom hanks", movieDB.getActorsInfo()).size(),
				"\"tom hanks\" and \"meryl streep\" should have 1 movie in common.");
		assertTrue(mt.getCommonMovie("meryl streep", "tom hanks", movieDB.getActorsInfo()).contains("the post"),
				"\"the post\" should be a common movie between \"tom hanks\" and \"meryl streep\".");

		// TODO add additional test case scenarios
		//Scenario 1: try to query 2 non-existent actors
		assertEquals(0, mt.getCommonMovie("jinyi", "sakurai takahiro", movieDB.getActorsInfo()).size(),
				"They should have no movie in common.");
		
		//Scenario 2: try to query 1 non-existent actor and 1 existing actor
		assertEquals(0, mt.getCommonMovie("jinyi", "meryl streep", movieDB.getActorsInfo()).size(),
				"They should have no movie in common.");
		
		//Scenario 3: try to query 2 actors with different string format
		assertEquals(1, mt.getCommonMovie("   meryl STreep", "  tom Hanks ", movieDB.getActorsInfo()).size(),
				"\"tom hanks\" and \"meryl streep\" should have 1 movie in common.");
		assertTrue(mt.getCommonMovie("meryl streep", "tom hanks", movieDB.getActorsInfo()).contains("the post"),
				"\"the post\" should be a common movie between \"tom hanks\" and \"meryl streep\".");
		
		//Scenario 4: try to query 2 actors with different string format
		assertEquals(0, mt.getCommonMovie("   Robin Williams", "  Brad Pitt ", movieDB.getActorsInfo()).size(),
						"\"Robin Williams\" and \"Brad Pitt\" should have 0 movie in common.");
		
		//Scenario 5: try to query the same actor twice
		assertEquals(3, mt.getCommonMovie("meryl streep", "meryl streep", movieDB.getActorsInfo()).size(),
				"There should have 3 movies in common.");
	}

	@Test
	void testGoodMovies() {
		assertEquals(3, mt.goodMovies(movieDB.getMoviesInfo()).size(),
				"There should be 3 movies that are considered good movies, movies with both critics and audience rating that are greater than or equal to 85.");
		assertTrue(mt.goodMovies(movieDB.getMoviesInfo()).contains("jaws"),
				"\"jaws\" should be considered a good movie, since it's critics and audience ratings are both greater than or equal to 85.");

		// TODO add additional test case scenarios
		// Scenario 1: insert a new movie with high ratings
		mt.insertRating("testmovie", new int[] { 90, 90 }, movieDB.getMoviesInfo());
		assertEquals(4, mt.goodMovies(movieDB.getMoviesInfo()).size(),
				"There should be 4 movies that are considered good movies, movies with both critics and audience rating that are greater than or equal to 85.");
		assertTrue(mt.goodMovies(movieDB.getMoviesInfo()).contains("testmovie"),
				"\"testmovie\" should be considered a good movie, since it's critics and audience ratings are both greater than or equal to 85.");

		// Scenario 2: test if Rocky II is in the result
		assertTrue(mt.goodMovies(movieDB.getMoviesInfo()).contains("rocky ii"),
				"\"Rocky II\" should be considered a good movie, since it's critics and audience ratings are both greater than or equal to 85.");
		
		// Scenario 3: test if Arrival is in the result
		assertFalse(mt.goodMovies(movieDB.getMoviesInfo()).contains("arrival"),
				"\"Arrival\" should not be considered a good movie");
		
		// Scenario 4: test if Arrival is in the result
		assertFalse(mt.goodMovies(movieDB.getMoviesInfo()).contains("popeye"),
				"\"Popeye\" should not be considered a good movie");
	}

	@Test
	void testGetCommonActors() {
		assertEquals(1, mt.getCommonActors("doubt", "the post", movieDB.getActorsInfo()).size(),
				"There should be one actor that appeared in both \"doubt\" and \"the post\".");
		assertTrue(mt.getCommonActors("doubt", "the post", movieDB.getActorsInfo()).contains("meryl streep"),
				"The actor that appeared in both \"doubt\" and \"the post\" should be \"meryl streep\".");

		// TODO add additional test case scenarios
		//Scenario 1: input the same movie name twice
		assertEquals(2, mt.getCommonActors("doubt", "doubt", movieDB.getActorsInfo()).size(),
				"There should be 2 actors that appeared in \"doubt\" .");
		
		//Scenario 2: input non-existing movies
		assertEquals(0, mt.getCommonActors("testmovie1", "testmovie2", movieDB.getActorsInfo()).size(),
				"There should be 0 actors in common.");
		
		//Scenario 3: input one existing and one non-existing movie
		assertEquals(0, mt.getCommonActors("doubt", "testmovie1", movieDB.getActorsInfo()).size(),
				"There should be 0 actor in common.");
		
		//Scenario 4: input 2 movies
		assertEquals(1, mt.getCommonActors("   The Post", " Cast Away   ", movieDB.getActorsInfo()).size(),
				"There should be 1 common actor.");
	}

	@Test
	void testGetMean() {
		assertEquals(67.9, mt.getMean(movieDB.getMoviesInfo())[0], 0.1, "The mean of all critics ratings is incorrect.");

		// TODO add additional test case scenarios!
		assertEquals(65.7, mt.getMean(movieDB.getMoviesInfo())[1], 0.1, "The mean of all audience ratings is incorrect.");
		
		mt.insertRating("testmovie", new int[] { 90, 90 }, movieDB.getMoviesInfo());
		assertEquals(68.75, mt.getMean(movieDB.getMoviesInfo())[1], 0.1, "The mean of all audience ratings is incorrect.");
		
		mt.insertRating("testmovie1", new int[] { 0, 0 }, movieDB.getMoviesInfo());
		assertEquals(62.8, mt.getMean(movieDB.getMoviesInfo())[0], 0.1, "The mean of all critic ratings is incorrect.");
		
		mt.insertRating("testmovie2", new int[] { 100, 0 }, movieDB.getMoviesInfo());
		assertEquals(66.5, mt.getMean(movieDB.getMoviesInfo())[0], 0.1, "The mean of all critic ratings is incorrect.");
	}
}
