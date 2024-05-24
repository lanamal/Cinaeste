package com.example.cinaeste

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class ActorsFragment() : Fragment() {
    private lateinit var actorsRV:RecyclerView
    private var actorsList= listOf<Cast>()
    private lateinit var actorsRVSimpleAdapter:SimpleCastStringAdapter
    val scope = CoroutineScope(Job() + Dispatchers.Main)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        var view:View = inflater.inflate(R.layout.fragment_actors, container, false)
        val intent = requireActivity().intent
        val extras = intent.extras
        if (extras != null) {
            if (extras.containsKey("movie_id") && !extras.containsKey("exists") ){
                getActorsById(extras.getLong("movie_id"))
            }
            else if (extras.containsKey("movie_id") && extras.containsKey("exists") ){
                getActorsByIdDB(requireContext(),extras.getLong("movie_id"))
            }
        }

        actorsRV = view.findViewById<RecyclerView>(R.id.listActors)
        actorsRV.layoutManager = LinearLayoutManager(activity)
        actorsRVSimpleAdapter = SimpleCastStringAdapter(actorsList)
        actorsRV.adapter = actorsRVSimpleAdapter
        return view
    }
    fun getActorsById(query: Long){

        scope.launch{
            val result =ActorMovieRepository.getCast(query)
            when (result) {
                is GetCastResponse -> onSuccess(result.cast)
                else-> Log.v("meh","meh")
            }
        }
    }
    fun onSuccess(actors:List<Cast>){
        actorsList=actors
        actorsRVSimpleAdapter.list=actors
        actorsRVSimpleAdapter.notifyDataSetChanged();
    }
    fun onError() {
        val toast = Toast.makeText(context, "Search error", Toast.LENGTH_SHORT)
        toast.show()
    }
    fun getActorsByIdDB(context: Context, id: Long){
        scope.launch{
            val result = MovieRepository.getCastDB(context,id)
            when (result) {
                is List<*> -> onSuccess(result)
                else-> onError()
            }
        }
    }
}