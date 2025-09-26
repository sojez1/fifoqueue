import React from 'react'
import { Link } from 'react-router-dom'

export default function Accueil() {
  
  const handleClientClick = () => {

  }

  const handleCommercantClick = () => {

  }
  
    return (
    
    <div>
        <h3 className='text'>Bienvenue dans l'application de gestion de file d'attente</h3>

        <div className='container d-flex my-4 mx-4  align-items-center flex-row'>
            <div>
                <img src='../src/assets/img_accueil.webp' alt="" width={300} height={200}/>
            </div>
            <div className='text-center my-4'>
                <h6>Veuillez choisir votre profil</h6>
                <Link to="client" className='btn btn-primary mx-2'>Client</Link>
                <Link to="commercant" className='btn btn-primary mx-2'>Commercants</Link>
            </div>
        </div>   
        
    </div>
  )
}
