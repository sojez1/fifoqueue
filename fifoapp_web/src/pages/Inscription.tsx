import React from 'react'

export default function Inscription() {
  
  
  
  
    const saveUser = (e:React.FormEvent) => {
    e.preventDefault();
    alert("Utilisateur enregistré avec succès")

  }
  
  
  
    return (
    <div>
        <h3>Inscription d'un promoteur</h3>
        <form action="" onSubmit={saveUser}>
            <div className='form-group row'>
                <label htmlFor="name">Nom</label>
                <input type="text" name="name" id="name" />
            </div>

            <div className='form-group row'>
                <label htmlFor="name">Prenoms</label>
                <input type="text" name="prenom" id="prenom" />
            </div>

            <div className='form-group row'>
                <label htmlFor="email">Nom</label>
                <input type="email" name="email" id="email" />
            </div>

            <div className='form-group row'>
                <label htmlFor="telephone">Nom</label>
                <input type="tel" name="telephone" id="telephone" />
            </div>

            <div className='form-group row'>
                <label htmlFor="motDePasse">Nom</label>
                <input type="password" name="motDePasse" id="motDePasse" />
            </div>

            <div className='form-group row'>
                <label htmlFor="confirmerPassword">Nom</label>
                <input type="password" name="confirmerPassword" id="confirmerPassword" />
            </div>

            <div className='form-group row'>
                <label htmlFor="name">Nom</label>
                <input type="text" name="name" id="name" />
            </div>

            <div>
                <button type='submit'> Enregistrer</button>
            </div>
        </form>


    </div>
  )
}
