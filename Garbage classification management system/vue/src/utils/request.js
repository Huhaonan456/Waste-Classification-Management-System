import axios from "axios";
import { ElMessage } from "element-plus";
import router from "@/router/index.js";

const request = axios.create({
    baseURL: "/api",
    timeout: 30000
})

let isRefreshing = false

// request 拦截器
request.interceptors.request.use(config => {
    config.headers['Content-Type'] = 'application/json;charset=utf-8';
    let user = JSON.parse(localStorage.getItem("xm-user") || '{}')
    config.headers['token'] = user.token || ''
    return config
}, error => {
    return Promise.reject(error)
});

// response 拦截器
request.interceptors.response.use(
    response => {
        let res = response.data;
        if (response.config.responseType === 'blob') {
            return res
        }
        if (res.code === '401') {
            if (!isRefreshing) {
                isRefreshing = true
                ElMessage.error(res.msg || '登录已失效，请重新登录')
                localStorage.removeItem('xm-user')
                setTimeout(() => {
                    router.push('/login')
                    isRefreshing = false
                }, 1000)
            }
            return Promise.reject(res)
        }
        if (typeof res === 'string') {
            res = res ? JSON.parse(res) : res
        }
        return res;
    },
    error => {
        if (error.response && error.response.status === 404) {
            ElMessage.error('未找到请求接口')
        } else if (error.response && error.response.status === 500) {
            ElMessage.error('系统异常，请查看后端控制台报错')
        } else {
            console.error(error.message)
        }
        return Promise.reject(error)
    }
)

export default request