import { useState, type FormEvent } from "react"

const HomePage = () => {

    const [username, setUsername] = useState<string>('');
    const [email, setEmail] = useState<string>('');
    const [Password, setPassword] = useState('');


    const Register = (e: FormEvent)=>{
        e.preventDefault();
        fetch('http://localhost:3000/api/auth/register',{
            method: "POST",
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({
                username: username,
                email: email,
                password: Password
            })
        });
    }


    return (
        <>
            <div>
                <form onSubmit={Register}>
                    <div>
                        <label>Username</label>
                        <input value={username} onChange={(e)=> setUsername(e.target.value)} type="text" />
                    </div>
                    <div>
                        <label>Email</label>
                        <input value={email} onChange={(e)=> setEmail(e.target.value)} type="text" />
                    </div>
                    <div>
                        <label>Password</label>
                        <input value={Password} onChange={(e)=> setPassword(e.target.value)}  type="text" />
                    </div>
                    <div>
                        <button type="submit">Register</button>
                    </div>
                </form>
            </div>
        </>
    )
}

export default HomePage;