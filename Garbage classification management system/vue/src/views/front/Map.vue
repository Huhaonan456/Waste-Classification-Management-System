<template>
  <div class="map-container">
    <div class="page-title">垃圾投放点地图</div>
    
    <div class="map-wrapper">
      <div id="map" class="map">
        <div class="locate-btn" @click="locateUser">
          <svg width="24" height="24" viewBox="0 0 24 24" fill="none">
            <circle cx="12" cy="12" r="3" fill="#3498db"/>
            <path d="M12 2C8.13 2 5 5.13 5 9c0 5.25 7 13 7 13s7-7.75 7-13c0-3.87-3.13-7-7-7zm0 9.5c-1.38 0-2.5-1.12-2.5-2.5s1.12-2.5 2.5-2.5 2.5 1.12 2.5 2.5-1.12 2.5-2.5 2.5z" fill="#3498db"/>
          </svg>
          <span>定位</span>
        </div>
      </div>
      
      <div class="map-sidebar">
        <div class="sidebar-title">附近投放点</div>
        <div class="filter-box">
          <el-select v-model="data.type" placeholder="请选择站点类型" clearable style="width: 150px">
            <el-option label="全部" value="" />
            <el-option label="综合投放" value="综合投放" />
            <el-option label="可回收物" value="可回收物" />
            <el-option label="有害垃圾" value="有害垃圾" />
            <el-option label="湿垃圾" value="湿垃圾" />
            <el-option label="干垃圾" value="干垃圾" />
            <el-option label="瓶子回收" value="瓶子回收" />
            <el-option label="衣物回收" value="衣物回收" />
            <el-option label="电池回收" value="电池回收" />
          </el-select>
          <el-button type="info" plain @click="loadStations">筛选</el-button>
        </div>
        <div class="station-list">
          <div v-if="data.stations.length === 0" class="empty-tip">暂无投放点数据</div>
          <div 
            v-for="station in data.stations" 
            :key="station.id" 
            class="station-item"
            :class="{ active: data.selectedStation === station.id }"
            @click="selectStation(station)"
          >
            <div class="station-name">{{ station.name }}</div>
            <div class="station-address">{{ station.address }}</div>
            <div class="station-type">
              <el-tag :type="getTypeColor(station.type)">{{ station.type }}</el-tag>
            </div>
            <div class="station-distance">距离: {{ station.distance }} km</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, onMounted, onUnmounted } from "vue";
import request from "@/utils/request.js";

const data = reactive({
  stations: [],
  selectedStation: null,
  selectedStationData: {},
  type: '',
  userLocation: {
    latitude: 24.3028,
    longitude: 109.4188
  },
  isLocating: false
})

let map = null
let userMarker = null
let stationMarkers = []
let mapBounds = null

const getTypeColor = (type) => {
  const colorMap = {
    '综合投放': 'success',
    '可回收物': 'info',
    '有害垃圾': 'danger',
    '湿垃圾': 'warning',
    '干垃圾': 'primary',
    '瓶子回收': 'warning',
    '衣物回收': 'primary',
    '电池回收': 'danger'
  }
  return colorMap[type] || 'default'
}

const getTypeIconColor = (type) => {
  const colorMap = {
    '综合投放': '#27ae60',
    '可回收物': '#3498db',
    '有害垃圾': '#e74c3c',
    '湿垃圾': '#f39c12',
    '干垃圾': '#95a5a6',
    '瓶子回收': '#e67e22',
    '衣物回收': '#9b59b6',
    '电池回收': '#e74c3c'
  }
  return colorMap[type] || '#3498db'
}

const createUserIcon = () => {
  const svgStr = `<svg xmlns="http://www.w3.org/2000/svg" width="32" height="32" viewBox="0 0 32 32">
    <circle cx="16" cy="16" r="14" fill="#3498db" stroke="white" stroke-width="3"/>
    <circle cx="16" cy="16" r="6" fill="white"/>
  </svg>`
  return new (window.L).Icon({
    iconUrl: 'data:image/svg+xml;base64,' + btoa(svgStr),
    iconSize: [32, 32],
    iconAnchor: [16, 16]
  })
}

const createStationIcon = (color) => {
  const size = 30
  const iconUrl = `data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='${size}' height='${size}' viewBox='0 0 48 48' fill='none'%3E%3Cpath d='M24 4C13 4 4 13 4 24c0 11 9 20 20 20s20-9 20-20c0-11-9-20-20-20zm0 34c-7.7 0-14-6.3-14-14S16.3 10 24 10s14 6.3 14 14-6.3 14-14 14zm0-22c-3.3 0-6 2.7-6 6s2.7 6 6 6 6-2.7 6-6-2.7-6-6-6z' fill='${encodeURIComponent(color)}'/%3E%3Ccircle cx='24' cy='22' r='5' fill='white'/%3E%3C/svg%3E`
  return new (window.L).Icon({
    iconUrl: iconUrl,
    iconSize: [size, size],
    iconAnchor: [size / 2, size]
  })
}

const calculateDistance = (station) => {
  const lat1 = data.userLocation.latitude
  const lon1 = data.userLocation.longitude
  const lat2 = parseFloat(station.latitude)
  const lon2 = parseFloat(station.longitude)
  
  const R = 6371
  const dLat = (lat2 - lat1) * Math.PI / 180
  const dLon = (lon2 - lon1) * Math.PI / 180
  const a = 
    Math.sin(dLat/2) * Math.sin(dLat/2) +
    Math.cos(lat1 * Math.PI / 180) * Math.cos(lat2 * Math.PI / 180) * 
    Math.sin(dLon/2) * Math.sin(dLon/2)
  const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a))
  const distance = R * c
  return distance.toFixed(2)
}

const initMap = () => {
  if (!window.L) {
    setTimeout(initMap, 100)
    return
  }
  
  map = window.L.map('map').setView([data.userLocation.latitude, data.userLocation.longitude], 14)
  
  window.L.tileLayer('https://webrd0{s}.is.autonavi.com/appmaptile?lang=zh_cn&size=1&scale=1&style=8&x={x}&y={y}&z={z}', {
    subdomains: ['1', '2', '3', '4'],
    attribution: '© 高德地图'
  }).addTo(map)
  
  map.addControl(new window.L.Control.Scale())
  map.addControl(new window.L.Control.Zoom({ position: 'topright' }))
  
  mapBounds = window.L.latLngBounds()
  
  addUserMarker(data.userLocation.latitude, data.userLocation.longitude)
  loadStations()
}

const addUserMarker = (lat, lng) => {
  if (userMarker) {
    map.removeLayer(userMarker)
  }
  
  userMarker = window.L.marker([lat, lng], {
    icon: createUserIcon(),
    title: '我的位置',
    zIndexOffset: 1000
  }).addTo(map)
  
  mapBounds.extend([lat, lng])
}

const locateUser = () => {
  data.isLocating = true
  
  if (navigator.geolocation) {
    navigator.geolocation.getCurrentPosition(
      (position) => {
        data.userLocation.latitude = position.coords.latitude
        data.userLocation.longitude = position.coords.longitude
        
        map.setView([position.coords.latitude, position.coords.longitude], 16)
        addUserMarker(position.coords.latitude, position.coords.longitude)
        
        data.stations = data.stations.map(station => ({
          ...station,
          distance: calculateDistance(station)
        })).sort((a, b) => parseFloat(a.distance) - parseFloat(b.distance))
        
        data.isLocating = false
      },
      (error) => {
        console.log('获取位置失败')
        data.isLocating = false
        alert('无法获取您的位置，请检查定位权限设置')
      }
    )
  } else {
    alert('您的浏览器不支持定位功能')
    data.isLocating = false
  }
}

const addStationMarkers = () => {
  stationMarkers.forEach(marker => {
    map.removeLayer(marker)
  })
  stationMarkers = []
  
  data.stations.forEach(station => {
    const lat = parseFloat(station.latitude)
    const lng = parseFloat(station.longitude)
    const color = getTypeIconColor(station.type)
    
    const marker = window.L.marker([lat, lng], {
      icon: createStationIcon(color),
      title: station.name
    }).addTo(map)
    
    marker.bindPopup(`<div style="padding: 8px; min-width: 200px;">
      <h4 style="margin: 0 0 8px 0; color: #333;">${station.name}</h4>
      <p style="margin: 4px 0; font-size: 14px; color: #666;">📍 ${station.address}</p>
      <p style="margin: 4px 0; font-size: 13px; color: #999;">类型: ${station.type}</p>
      <p style="margin: 4px 0; font-size: 13px; color: #555;">${station.description}</p>
    </div>`)
    
    stationMarkers.push({ marker, station })
    mapBounds.extend([lat, lng])
  })
  
  if (stationMarkers.length > 0) {
    map.fitBounds(mapBounds, { padding: [50, 50], maxZoom: 15 })
  }
}

const selectStation = (station) => {
  data.selectedStation = station.id
  data.selectedStationData = station
  
  const lat = parseFloat(station.latitude)
  const lng = parseFloat(station.longitude)
  
  map.setView([lat, lng], 17)
  
  const popup = stationMarkers.find(({ station: s }) => s.id === station.id)
  if (popup) {
    popup.marker.openPopup()
  }
}

const loadStations = () => {
  request.get('/garbageStation/selectAll', {
    params: {
      type: data.type || null
    }
  }).then(res => {
    if (res.code === '200') {
      data.stations = (res.data || []).map(station => ({
        ...station,
        distance: calculateDistance(station)
      })).sort((a, b) => parseFloat(a.distance) - parseFloat(b.distance))
      
      addStationMarkers()
    }
  })
}

onMounted(() => {
  const cssLink = document.createElement('link')
  cssLink.href = 'https://unpkg.com/leaflet@1.9.4/dist/leaflet.css'
  cssLink.rel = 'stylesheet'
  document.head.appendChild(cssLink)
  
  const script = document.createElement('script')
  script.src = 'https://unpkg.com/leaflet@1.9.4/dist/leaflet.js'
  script.onload = initMap
  document.head.appendChild(script)
})

onUnmounted(() => {
  if (map) {
    map.remove()
  }
})
</script>

<style scoped>
.map-container {
  padding: 20px;
  max-width: 1400px;
  margin: 0 auto;
}
.page-title {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center;
  color: #333;
}
.map-wrapper {
  display: flex;
  gap: 20px;
  height: 600px;
  position: relative;
}
.map {
  flex: 1;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  position: relative;
}
.locate-btn {
  position: absolute;
  top: 80px;
  left: 10px;
  z-index: 1000;
  background: white;
  border: none;
  border-radius: 8px;
  padding: 10px 15px;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 6px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.15);
  transition: all 0.3s;
}
.locate-btn:hover {
  background: #f8f9fa;
  transform: scale(1.05);
}
.locate-btn:active {
  transform: scale(0.98);
}
.locate-btn span {
  font-size: 14px;
  color: #333;
  font-weight: 500;
}
.map-sidebar {
  width: 300px;
  background: white;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
}
.sidebar-title {
  padding: 15px;
  font-weight: bold;
  border-bottom: 1px solid #e0e0e0;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}
.filter-box {
  padding: 15px;
  border-bottom: 1px solid #e0e0e0;
  display: flex;
  gap: 10px;
}
.station-list {
  flex: 1;
  overflow-y: auto;
  padding: 10px;
}
.empty-tip {
  text-align: center;
  color: #999;
  padding: 40px;
}
.station-item {
  padding: 15px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  margin-bottom: 10px;
  cursor: pointer;
  transition: all 0.3s;
  background: #fafafa;
}
.station-item:hover {
  border-color: #3498db;
  background: #f8fafc;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(52, 152, 219, 0.15);
}
.station-item.active {
  border-color: #3498db;
  background: #e3f2fd;
  box-shadow: 0 4px 12px rgba(52, 152, 219, 0.2);
}
.station-name {
  font-weight: bold;
  color: #333;
  margin-bottom: 6px;
  font-size: 15px;
}
.station-address {
  font-size: 13px;
  color: #666;
  margin-bottom: 8px;
}
.station-type {
  margin-bottom: 6px;
}
.station-distance {
  font-size: 12px;
  color: #3498db;
  font-weight: 500;
}
</style>
