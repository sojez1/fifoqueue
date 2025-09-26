import { createBrowserRouter } from "react-router-dom";
import Accueil from "../pages/Accueil";
import EnregistrementClient from "../pages/EnregistrementClient";
import ConnexionCommercant from "../pages/ConnexionCommercant";
import RequestPasswordResset from "../pages/RequestPasswordResset";
import DashbordCommercant from "../pages/DashbordCommercant";
import DashbordClient from "../pages/DashbordClient";


export const router = createBrowserRouter([

    {
        path: "/",
        element:<Accueil/>
    },

    {
        path: "client",
        element: <EnregistrementClient/>
    },

    {
        path: "commercant",
        element: <ConnexionCommercant/>
    },

    {
        path: "passwordRecovery",
        element: <RequestPasswordResset/>
    },

    {
        path: "dashbord-commercant",
        element: <DashbordCommercant/>
    },

    {
        path: "client/dashbord-client",
        element: <DashbordClient/>
    }

])