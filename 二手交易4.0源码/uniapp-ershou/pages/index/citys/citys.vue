<template>
	<view>
		<city-select @cityClick="cityClick" :formatName="formatName" :obtainCitys="obtainCitys" :isSearch="true"
			:activeCity="activeCity" ref="citys"></city-select>
		<view class="manual-input" style="padding: 20rpx 30rpx;">
			<u--input placeholder="请输入城市名" border="surround" v-model="manualCity" fontSize="14"></u--input>
		</view>
	</view>
</template>

<script>
	import citys from './citys.js'
	// console.log(citys.length)
	import citySelect from '@/components/city-select/city-select.vue'
	export default {
		data() {
			return {
				//需要构建索引参数的名称（注意：传递的对象里面必须要有这个名称的参数）
				formatName: 'title',
				//当前城市
				activeCity: '',
				//热门城市
				hotCity: [],
				//显示的城市数据
				obtainCitys: [],
				manualCity: ''
			}
		},
		components: {
			citySelect
		},
		onLoad() {
			//动态更新数据
			setTimeout(() => {
				let that = this
				//修改数据格式
				this.formatName = 'cityName'
				//修改构建索引数据
				this.obtainCitys = citys
			}, 100)
			this.activeCity = uni.getStorageSync('locationCity') ? uni.getStorageSync('locationCity') : ''
		},
		watch: {
			manualCity(val) {
				if (val && val.trim()) {
					uni.setStorageSync('city', val.trim())
					uni.setStorageSync('locationCity', val.trim())
				}
			}
		},
		methods: {
			// 城市点击选择
			cityClick(item) {
				console.log(item, "itemmmmmm")
				uni.showToast({
					icon: 'none',
					title: '切换成功',
					mask: true
				})
				console.log(item)
				let cityName = item;
				if (item.cityName) {
					cityName = item.cityName;
				}
				uni.setStorageSync('city', cityName)
				setTimeout(function() {
					let pages = getCurrentPages(); // 当前页面
					let beforePage = pages[pages.length - 2]; // 上一页
					console.log(beforePage)
					uni.navigateBack({
						success: function() {
							// beforePage.onShow(); // 执行上一页的onShow方法
						}
					});
				}, 500)
			}
		}
	}
</script>

<style>
</style>