import React from 'react'


export default function DashbordClient() {
  
  const positionDansLaFile = 5; // Exemple de position dans la file d'attente
  const tempsAttenteEstime = 15; // Exemple de temps d'attente estimé en minutes
  
  return (
  
    <div>
        <h3>Tableau de bord client</h3>
        <div className='card'>
            <h2>Votre position dans la file d'attente est :<br/> {positionDansLaFile}</h2>
        </div>
        <div className='card my-4'>
            <h2>Temps d'attente estimé : <br/>{tempsAttenteEstime} minutes</h2>
        </div>
        <div className='btn my-4'>
            <button type='submit' className='btn btn-danger'>Quitter la file</button>
        </div>
    </div>
  )
}
