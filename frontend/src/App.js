import React, {useEffect, useState} from 'react'
import api from './api'
export default function App(){
    const [tasks,setTasks]=useState([]);
    const [users,setUsers]=useState([]);
    useEffect(()=>{ fetchTasks(); },[]);
    async function fetchTasks(){ try{ let r=await api.get('/tasks'); setTasks(r.data);}catch(e){console.error(e)} }
    return (
        React.createElement('div', {style:{fontFamily:'Arial',padding:20}},
            React.createElement('h2', null, 'Tasks'),
            React.createElement('button',{onClick:fetchTasks},'Refresh'),
            React.createElement('ul', null, tasks.map(t=>React.createElement('li',{key:t.id}, t.title + ' [' + t.status + ']')))
        )
    )
}
