import { useEffect, useState } from "react";
import { Link, useSearchParams } from "react-router";

const VerifyPage = () => {

    let [searchParams] = useSearchParams();

    console.log(searchParams.get('token'));
    const params = new URLSearchParams();
    params.append("token", searchParams.get('token')!);

    const [message, setMessage] = useState('');

    useEffect(() => {
        const verifyUser = async () => {
            const res = await fetch(`http://localhost:3000/api/auth/verify-token?${params}`, {
                method: "GET",

                headers: { 'Content-Type': 'application/json' }
            });

            if (res.ok) {
                setMessage("Verify correctly!")
            }
        }
        verifyUser();

    }, [])

    return (
        <>
            <p>Hola verify</p>
            <p>{message}</p>
            <Link to={'/'}>Go to home</Link>
        </>
    )
}

export default VerifyPage;