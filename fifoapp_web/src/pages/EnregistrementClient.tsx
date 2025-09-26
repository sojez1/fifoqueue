import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'

export default function EnregistrementClient() {
    let navigateTo = useNavigate()

    const [gestUser, setgestUser] = useState({
        codeOrganisation: '',
        prenom: ""
    })

    const handleGestUserChange = (e: React.ChangeEvent<HTMLInputElement>) => {
        setgestUser({
            ...gestUser,
            [e.target.name]: e.target.value
        })
    }


  
  
  const handbleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    alert("Client enregistré avec succès")
    navigateTo('dashbord-client')
  }
  
    return (
    <div>
        <h3 className='text text-uppercase'>S'inscrire dans la file</h3>
        
        <form action="" onSubmit={handbleSubmit}>
            <div>
                <label htmlFor="codeOrganisation" className='form-label'>Code Commerce</label>
                <input className="form-control" type="number" name="codeOrganisation" id="codeOrganisation" value={gestUser.codeOrganisation} onChange={handleGestUserChange} />
            </div>

            <div>
                <label htmlFor="codeOrganisation" className='form-label'>Votre prenom</label>
                <input className="form-control" type="text" name="prenom" id="prenom" value={gestUser.prenom} onChange={handleGestUserChange}/>
            </div>
            <div>
                <button type='submit' className='btn btn-primary my-4'>Valider</button>
            </div>

        </form>
    </div>
  )
}
