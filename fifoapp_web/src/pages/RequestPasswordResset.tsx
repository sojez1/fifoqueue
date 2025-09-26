import React from 'react'

export default function RequestPasswordResset() {
  return (
    <div>
        <h3>Vous avez oublie votre mot de passe?</h3>
        <form action="">
            <div>
                <label htmlFor="email">Email</label>
                <input type="email" name="email" id="email" />
            </div>
            <div>
                <button type='submit'>Envoyer</button>
            </div>
        </form> 
    </div>
  )
}
