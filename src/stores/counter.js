import { ref } from 'vue'
import { defineStore } from 'pinia'
import request from '@/axios/request'

export const useCounterStore = defineStore('counter', () => {
  

  //商品表
  const productsList = ref([])

  //获取所有的商品
 const getproductsList = function(){
    request({
      url: 'http://localhost:8321/getallProducts',
      method: 'get'
    }).then(res => {
      productsList.value = res.data.data;
      console.log(productsList.value);
    })
  }
  getproductsList();


//轮播图
const ads = ref([])

  //获取所有的轮播图
 const getads = function(){
    request({
      url: 'http://localhost:8321/getallabs',
      method: 'get'
    }).then(res => {
      ads.value = res.data.data;
      console.log(ads.value);
    })
  }
  getads();



//订单表
const ordersList = ref([])

//获取所有的订单表
 const getordersList = function(){
    request({
      url: 'http://localhost:8321/getallorders',
      method: 'get'
    }).then(res => {
      ordersList.value = res.data.data;
      console.log(ordersList.value);
    })
  }
  getordersList();



//投诉
const complaints = ref([])

//获取投诉表
 const getcomplaints = function(){
    request({
      url: 'http://localhost:8321/getAllComplaints',
      method: 'get'
    }).then(res => {
      complaints.value = res.data.data;
      console.log(complaints.value);
    })
  }
  getcomplaints();



// 用户数据
const users = ref([])

//获取所有的用户表
 const getusers = function(){
    request({
      url: 'http://localhost:8321/getallUsers',
      method: 'get'
    }).then(res => {
      users.value = res.data.data;
      console.log(users.value);
    })
  }
  getusers();



// 管理员数据
const admins = ref([])

//获取所有的管理员信息
 const getadmins = function(){
    request({
      url: 'http://localhost:8321/getallAdmins',
      method: 'get'
    }).then(res => {
      admins.value = res.data.data;
      console.log(admins.value);
    })
  }
  getadmins();




//登录者存储的所有的信息
const loginid = ref("");
const loginusername = ref();
const loginpassword = ref();
const loginrealname = ref();
const logindepartment = ref();
const loginrole = ref();
const loginpermission = ref();


  return { 
    productsList,
    ads,
    ordersList,
    complaints,
    users,
    admins,
    loginid,
    loginusername,
    loginpassword,
    loginrealname,
    logindepartment,
    loginrole,
    loginpermission,
    getordersList,
    getcomplaints
   }
})
