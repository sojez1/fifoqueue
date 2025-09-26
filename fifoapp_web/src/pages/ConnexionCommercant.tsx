import React from 'react'
import { Link } from 'react-router-dom'

export default function ConnexionCommercant() {
  return (
    <div>
        <h3>Connexion d'un commercant</h3>
        <form action="">
            <div>
                <label htmlFor="codeOrganisation">Code Commerce</label>
                <input type="number" name="codeOrganisation" id="codeOrganisation" />
            </div>

            <div>
                <label htmlFor="email">Email</label>
                <input type="email" name="email" id="email" />
            </div>

            <div>
                <label htmlFor="password">Code Commerce</label>
                <input type="password" name="password" id="password" />
            </div>

            <div>
                <button type='submit'>Valider</button>
            </div>
        </form>

        <Link to="/inscrire-organization">mot de passe oublie</Link>
        <Link to="/inscription">s'inscrire</Link>


    </div>
  )
}
