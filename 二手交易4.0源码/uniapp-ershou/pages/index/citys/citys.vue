<template>
	<view>
		<city-select @cityClick="cityClick" :formatName="formatName" :obtainCitys="obtainCitys" :isSearch="true"
			:activeCity="activeCity" ref="citys"></city-select>
		<u-popup :show="isShowTips" mode="top" :closeOnClickOverlay="true" @close="close">
			<view class="tips">
				申请(获取定位)权限，便于您使用该功能用于查看附近商品
			</view>
		</u-popup>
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
				lat: '',
				lng: '',
				isShowTips: false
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
				// #ifndef APP
				uni.getLocation({
					type: 'gcj02', //wgs84  gcj02
					success: function(res) {
						console.log(res, '99999999')
						that.lat = res.latitude
						that.lng = res.longitude
						that.selectCity(res.longitude, res.latitude);
					},
					fail: function() {
						console.log('获取地址失败')
					},
					complete: function() {
						console.log('获取地址失败==')
					}
				})
				// #endif
				// #ifdef APP
				if (uni.getStorageSync('locationCity')) {
					uni.getLocation({
						type: 'gcj02', //wgs84  gcj02
						success: function(res) {
							console.log(res, '99999999')
							that.lat = res.latitude
							that.lng = res.longitude
							that.selectCity(res.longitude, res.latitude);
						},
						fail: function() {
							console.log('获取地址失败')
						},
						complete: function() {
							console.log('获取地址失败==')
						}
					})
				}
				// #endif
				//修改构建索引数据
				this.obtainCitys = citys

			}, 100)
			this.activeCity = uni.getStorageSync('locationCity') ? uni.getStorageSync('locationCity') : '点击获取当前城市'
		},
		methods: {
			openAppSettings() {
				uni.showModal({
					title: '提示',
					content: '您已拒绝APP获取定位权限,该功能需要定位才能使用',
					confirmText: '开启',
					success: e => {
						if (e.confirm) {
							uni.openAppAuthorizeSetting({
								success(res) {
									console.log(res)
								}
							})
						}
					}
				});
			},
			// 获取城市
			selectCity(lng, lat) {
				let data = {
					lat: lat,
					lng: lng
				}
				this.$Request.getT('/app/Login/selectCity', data).then(res => {
					if (res.code == 0) {
						if (res.data.city) {
							this.activeCity = res.data.city
							uni.setStorageSync('city', res.data.city)
							uni.setStorageSync('locationCity', res.data.city)
							console.log(this.activeCity, "this.activeCity")
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			cityClick(item) {
				let that = this;
				console.log(item, "itemmmmmm")
				if (!uni.getStorageSync('locationCity')) {
					// #ifdef APP
					// 在弹出选择弹框之前先判断一下是否获取了相册权限
					const sysInfo = uni.getSystemInfoSync()
					if (sysInfo.osName == 'ios') { //ios

					} else { //安卓
						console.log('走这里了')
						var Manifest = plus.android.importClass("android.Manifest");
						var MainActivity = plus.android.runtimeMainActivity();
						let flag = MainActivity.checkSelfPermission(Manifest.permission
							.ACCESS_FINE_LOCATION)
						console.log(flag); // 查看是否拥有相机权限 -1/0
						if (flag == -1) { //没有授权
							that.isShowTips = true
							plus.android.requestPermissions(['android.permission.ACCESS_FINE_LOCATION'], (
								success) => {
								if (success.deniedAlways && success.deniedAlways.length > 0) {
									that.isShowTips = true
									uni.showModal({
										title: '获取您的位置信息',
										content: '您是否允许码兄申请(获取定位)权限，便于您使用该功能用于查看附近商品',
										success: function(res) {
											if (res.confirm) {
												uni.openAppAuthorizeSetting({
													success(res) {
														console.log(res)
													}
												})
											} else if (res.cancel) {
												// console.log('用户点击取消');
											}
											that.isShowTips = false
										}
									});

								} else {
									that.isShowTips = false
								}
							}, (err) => {
								console.log(err)
								that.isShowTips = false
							})
							return
						} else {
							that.isShowTips = false
						}
					}
					that.isShowTips = false
					uni.getLocation({
						type: 'gcj02', //wgs84  gcj02
						success: function(res) {
							console.log(res, '99999999')
							that.lat = res.latitude
							that.lng = res.longitude
							that.selectCity(res.longitude, res.latitude);
						},
						fail: function() {
							console.log('获取地址失败')
						},
						complete: function() {
							console.log('获取地址失败==')
						}
					})
					// #endif
				} else {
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
						// uni.navigateBack()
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
	}
</script>

<style>
	.tips {
		width: 100%;
		padding: 30rpx;
		font-size: 26rpx;
		color: #333333;
		position: fixed;
		top: 0rpx;
		left: 0;
		z-index: 99999 !important;
		background-color: #ffffff;
	}
</style>