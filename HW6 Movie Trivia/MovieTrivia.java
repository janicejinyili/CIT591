import java.util.ArrayList;

import file.MovieDB;
import movies.Actor;
import movies.Movie;

/**
 * Movie trivia class providing different methods for querying and updating a movie database.
 */
public class MovieTrivia {
	
	/**
	 * Create instance of movie database
	 */
	MovieDB movieDB = new MovieDB();
	
	
	public static void main(String[] args) {
		
		//create instance of movie trivia class
		MovieTrivia mt = new MovieTrivia();
		
		//setup movie trivia class
		mt.setUp("moviedata.txt", "movieratings.csv");
	}
	
	/**
	 * Sets up the Movie Trivia class
	 * @param movieData .txt file
	 * @param movieRatings .csv file
	 */
	public void setUp(String movieData, String movieRatings) {
		//load movie database files
		movieDB.setUp(movieData, movieRatings);
		
		//print all actors and movies
		this.printAllActors();
		this.printAllMovies();		
	}
	
	/**
	 * Prints a list of all actors and the movies they acted in.
	 */
	public void printAllActors () {
		System.out.println(movieDB.getActorsInfo());
	}
	
	/**
	 * Prints a list of all movies and their ratings.
	 */
	public void printAllMovies () {
		System.out.println(movieDB.getMoviesInfo());
	}
	
	
	// TODO add additional methods as specified in the instructions PDF
	
	/**
	 * insert or update the actor's name by appending it to the actor's list along with the movies they casted in
	 * @param actor the actor's name as a string
	 * @param movies the list of movies the actor casted in
	 * @param actorsInfo 
	 */
	public void insertActor (String actor, String [] movies, ArrayList <Actor> actorsInfo) {
		for (int i = 0; i<actorsInfo.size(); i++) {
			//loop over the actor list; if the actor is already present, add the movies using the addMovie method
			if(actorsInfo.get(i).getName().equals(actor.strip().toLowerCase())) {
				actorsInfo.get(i).addMovies(movies);
				return;
			}
		}
		//if no match is found, then create a new actor and add the movies to it
		Actor newActor = new Actor(actor.strip().toLowerCase());
		newActor.addMovies(movies);
		actorsInfo.add(newActor);
	}
	
	/**
	 * insert ratings to a new movie or update a movie with ratings
	 * @param movie the movie to be inserted the rating of
	 * @param ratings a list of 2 ratings
	 * @param moviesInfo the arraylist of movies that need to be inserted ratings into
	 */
	public void insertRating (String movie, int [] ratings, ArrayList <Movie> moviesInfo) {
		//do nothing and return if the input ratings are invalid
		if(ratings == null || ratings.length !=2 || ratings[0]<0 ||ratings[1]<0 || ratings[0]>100 ||ratings[1]>100) {
			return;
		}
		//loop over moviesInfo. If there's the movie is already present in moviesInfo, set the critic and audience ratings based on ratings
		for (int i=0; i<moviesInfo.size();i++) {
			if(moviesInfo.get(i).getName().equals(movie.strip().toLowerCase())) {
				moviesInfo.get(i).setCriticRating(ratings[0]);
				moviesInfo.get(i).setAudienceRating(ratings[1]);
				return;
			}
		}
		// if no movie is updated, create a new Movie with the movie name and ratings
		moviesInfo.add(new Movie(movie.strip().toLowerCase(),ratings[0],ratings[1]));
	}
	
	/**
	 * get the list of movies that the actor casted in given the actor name
	 * @param actor actor's name
	 * @param actorsInfo the list of actors to get info from
	 * @return a list of movies that the actor casted in
	 */
	public ArrayList <String> selectWhereActorIs (String actor, ArrayList <Actor> actorsInfo) {
		//initialize the array list as am empty list
		ArrayList <String> movieList = new ArrayList <String>();
		for (int i=0; i<actorsInfo.size();i++) {
			//loop over the actor list to find the matching actor
			if(actorsInfo.get(i).getName().equals(actor.strip().toLowerCase())) {
				//loop over the movie list and add each movie to the returned move list
				for (int j=0;j<actorsInfo.get(i).getMoviesCast().size();j++) {
					movieList.add(actorsInfo.get(i).getMoviesCast().get(j));
				}
			}
		}
		return movieList;
	}
	
	/**
	 * return a list of actors casted in the movie
	 * @param movie the movie name
	 * @param actorsInfo the list of actors to get actor info from
	 * @return a list of movies that the actor casted in
	 */
	public ArrayList <String> selectWhereMovieIs (String movie, ArrayList <Actor> actorsInfo) {
		//initialize the array list as am empty list
		ArrayList <String> actorList = new ArrayList <String>();
		//loop over the actors in the actor list
		for (int i=0;i<actorsInfo.size();i++) {
			//loop over the movies casted by each actor. If there's a match of the movie name, add the actor's name into the list of actors returned
			for (int j=0;j<actorsInfo.get(i).getMoviesCast().size();j++) {
				if(actorsInfo.get(i).getMoviesCast().get(j).equals(movie.strip().toLowerCase())) {
					actorList.add(actorsInfo.get(i).getName());
					break;
				}
			}
		}
		return actorList;
		
	}
	
	/**
	 * return a list of movies that satisfy the rating requirement
	 * @param comparison comparison operator
	 * @param targetRating the target rating that's compared with
	 * @param isCritic whether the rating compared is Critic or Audience rating
	 * @param moviesInfo the list of movies to get info from
	 * @return a list of movies that satisfy the rating requirement
	 */
	public ArrayList <String> selectWhereRatingIs (char comparison, int targetRating, boolean isCritic, ArrayList <Movie> moviesInfo) {
		ArrayList <String> movies = new ArrayList <String>();
		//return am empty list of the comparison or target rating input is not valid
		if((comparison!='<'&& comparison!='>'&& comparison!='=') || targetRating<0 || targetRating>100) {
			return movies;
		}
		
		//loop over the movie list
		for (int i=0;i<moviesInfo.size();i++) {
			//if isCritic is true, compare the critic reviews
			if(isCritic) {
				//if the comparison operator is <
				if(comparison=='<') {
					if(moviesInfo.get(i).getCriticRating()<targetRating) {
						//if the match is successful, add the movie name to the list
						movies.add(moviesInfo.get(i).getName());
					}
				}
				//if the comparison operator is >
				else if(comparison=='>') {
					if(moviesInfo.get(i).getCriticRating()>targetRating) {
						movies.add(moviesInfo.get(i).getName());
					}
				}
				//if the comparison operator is =
				else {
					if(moviesInfo.get(i).getCriticRating()==targetRating) {
						movies.add(moviesInfo.get(i).getName());
					}
				}
			}
			//if isCritic is false, compare the audience reviews
			else {
				//if the comparison operator is <
				if(comparison=='<') {
					if(moviesInfo.get(i).getAudienceRating()<targetRating) {
						movies.add(moviesInfo.get(i).getName());
					}
				}
				//if the comparison operator is >
				else if(comparison=='>') {
					if(moviesInfo.get(i).getAudienceRating()>targetRating) {
						movies.add(moviesInfo.get(i).getName());
					}
				}
				//if the comparison operator is =
				else {
					if(moviesInfo.get(i).getAudienceRating()==targetRating) {
						movies.add(moviesInfo.get(i).getName());
					}
				}
			}
		}
		return movies;
	}
	
	
	
    /**
     * return a list of actors that casted in the same movies with the given actor
     * @param actor the actor name
     * @param actorsInfo the list of actors to find co-actors from
     * @return a list of actors
     */
	public ArrayList <String> getCoActors (String actor, ArrayList <Actor> actorsInfo){
		ArrayList <String> actorCoCasted = new ArrayList <String>();
		//find all movies the actor casted in
		ArrayList <String> movies = selectWhereActorIs (actor.strip().toLowerCase(),actorsInfo);
		
		for (String movie:movies) {
			//for each movie, find all actors who casted in the movie and add them to the final list
			actorCoCasted.addAll(selectWhereMovieIs(movie, actorsInfo) );
		}
		
		for (int i=0;i<actorCoCasted.size();i++) {
			//remove the name of the actor themselves
			if(actorCoCasted.get(i).equals(actor.strip().toLowerCase())) {
				actorCoCasted.remove(i);
				i--;
				continue;
			}
			//de-dupe the list of actors
			for (int j=i+1;j<actorCoCasted.size();j++) {
				if (actorCoCasted.get(i).equals(actorCoCasted.get(j))) {
					actorCoCasted.remove(j);
					j--;
				}
			}
		}
		return actorCoCasted;
	
	}
	
	
	/**
	 * return a list of common movies that the 2 actors cast in
	 * @param actor1 name of the first actor
	 * @param actor2 name of the second actor
	 * @param actorsInfo list of actors to get info from
	 * @return a list of common movies that the 2 actors cast in
	 */
	public ArrayList <String> getCommonMovie (String actor1, String actor2, ArrayList <Actor> actorsInfo){
		//get 2 lists of movies in which the 2 actors casted in
		ArrayList <String> movieActor1 = selectWhereActorIs (actor1.strip().toLowerCase(), actorsInfo);
		ArrayList <String> movieActor2 = selectWhereActorIs (actor2.strip().toLowerCase(), actorsInfo);
		ArrayList <String> commonMovies = new ArrayList <String>();
		//find the overlap between 2 movie lists and add them to the common movie list
		for (String movie:movieActor1) {
			if(movieActor2.contains(movie)) {
				commonMovies.add(movie);
			}
		}
		return commonMovies;
	}
	
	/**
	 * return a list of movies that have 85+ audience and critic ratings
	 * @param moviesInfo a list of movies to get ratings from
	 * @return
	 */
	public ArrayList <String> goodMovies (ArrayList <Movie> moviesInfo) {
		//get 2 lists of movies that satisfy the requirements of audience and critic ratings
		ArrayList <String> goodCriticRatingMovies = selectWhereRatingIs('>', 84, true, moviesInfo);
		ArrayList <String> goodAudienceRatingMovies = selectWhereRatingIs('>', 84, false, moviesInfo);
		ArrayList <String> goodMovies = new ArrayList <String>();
		// find the overlap between the 2 movie lists to find movies that satisfy both requirements
		for (String movie:goodCriticRatingMovies) {
			if(goodAudienceRatingMovies.contains(movie)) {
				goodMovies.add(movie);
			}
		}
		return goodMovies;
	}
	
	
	public ArrayList <String> getCommonActors (String movie1, String movie2, ArrayList <Actor> actorsInfo) {
		//get 2 lists of actors that movie 1 and movie 2 have separately
		ArrayList <String> actorMovie1 = selectWhereMovieIs(movie1.strip().toLowerCase(), actorsInfo);
		ArrayList <String> actorMovie2 = selectWhereMovieIs (movie2.strip().toLowerCase(), actorsInfo);
		ArrayList <String> commonActors = new ArrayList <String>();
		// find the overlap between the 2 actor lists to find actors who casted in both movies
		for (String actor:actorMovie1) {
			if(actorMovie2.contains(actor)) {
				commonActors.add(actor);
			}
		}
		return commonActors;
	}
	
	public static double [] getMean (ArrayList <Movie> moviesInfo) {
		double criticSum =0.0;
		double audienceSum =0.0;
		for(int i=0;i<moviesInfo.size();i++) {
			//loop over moviesInfo to sum up both critic and audience ratings
			criticSum+=moviesInfo.get(i).getCriticRating();
			audienceSum+=moviesInfo.get(i).getAudienceRating();
		}
		
		double[] mean= {0.0,0.0};
		if(moviesInfo.size()==0) {
			//if there is no movies in the movie list, return 0 ,0 to avoid dividing by 0
			return mean;
		}
		//calculate the means by dividing the sums by the number of movies
		mean[0]=criticSum/(double)moviesInfo.size();
		mean[1]=audienceSum/(double)moviesInfo.size();
		return mean;

	}
	
	
	
	
	
	
}
