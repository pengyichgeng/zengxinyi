<template>
	<view class="publish container">
		<v-card padding="36rpx">
			<textarea class="f28" placeholder="说点好玩的..." placeholder-style="font-size:28rpx;color:#b3b3b3;"
				v-model="trendsContent"></textarea>
			<view class="" style="display: flex;flex-wrap: wrap;">
				<!-- 图片 -->
				<view class="flex  flex-wrap" style="margin-bottom: 10rpx;">
					<view class="flex" style="width: 190rpx;height:210rpx;margin-right: 15rpx;position: relative;"
						v-for="(item,index) in contentImage" :key="index">
						<image :src="item" style="width: 100%;height: 100%;border-radius: 12rpx;"></image>
						<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;" @click="removeImg(0,index)"
							mode="aspectFill">
							<u-icon name="close-circle-fill" color="#27AE60" size="50rpx"></u-icon>
						</view>
					</view>
					<view class="flex" style="width: 190rpx;margin-right: 15rpx;position: relative;"
						v-for="(item,index) in videoList" :key="index">
						<video v-if="videoList.length > 0" id="myVideo" :src="item" controls
							style="width:180rpx;height: 210rpx;border-radius: 12rpx;margin-bottom: 10rpx;"></video>
						<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;" @click="removeImg(1,index)">
							<u-icon name="close-circle-fill" color="#27AE60" size="50rpx"></u-icon>
						</view>
					</view>
					<view class="upload_style flex-c alic jc" @click="chooseVideoImage"
						v-if="Number(contentImage.length)+Number(videoList.length) <= 8">
						<u-icon name="plus"></u-icon>
						<text class="f24 c666" style="margin-top: 14rpx;">添加图片</text>
					</view>
				</view>
				<!-- 视频 -->
				<!-- <view class="flex flex-wrap" style="margin-bottom: 10rpx;">
					<view class="flex" style="width: 190rpx;margin-right: 15rpx;position: relative;"
						v-for="(item,index) in videoList" :key="index">
						<video v-if="videoList.length > 0" id="myVideo" :src="item" controls
							style="width:180rpx;height: 210rpx;border-radius: 12rpx;margin-bottom: 10rpx;"></video>
						<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;" @click="removeImg(1,index)">
							<u-icon name="close-circle-fill" color="#27AE60" size="50rpx"></u-icon>
						</view>
					</view>
				</view> -->

			</view>
			<view class="" style="display: flex;">
				<v-button type="disabled" :bold="false" width="182rpx" height="56rpx" style="margin-right: 20rpx;">
					<text class="f26 c666 nowrap"
						@click="navigate('/subpackage/my_activity/my_exchange?type=2&choose=choose')">{{goodsInfo ? '切换商品' : '关联商品'}}</text>
				</v-button>
				<v-button type="disabled" :bold="false" width="182rpx" height="56rpx" @click="addLocation">
					<view class="flex alic" v-if="!location.city">
						<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/15/82926ff3a675ae42a617b613d3c44f59.png"
							mode="scaleToFill" class="p_local"></image>
						<text class="f26 c666 nowrap" style="margin-left: 14rpx;">添加位置</text>
					</view>
					<view class="flex alic" v-else @click="addLocation">
						<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/15/82926ff3a675ae42a617b613d3c44f59.png"
							mode="scaleToFill" class="p_local"></image>
						<text class="f26 c666 nowrap" style="margin-left: 14rpx;">{{location.city}}</text>
					</view>
				</v-button>
			</view>
		</v-card>
		<!-- 关联的商品 -->
		<view class=" " style="" v-if="goodsInfo"
			@click="navigate('/subpackage/goodDetail/goodDetail?goodId='+goodsInfo.goodId)">
			<view class="good_info flex alic">
				<view style="width: 150rpx;height: 150rpx;">
					<image :src="goodsInfo.coverImg" v-if="goodsInfo&&goodsInfo.coverImg"
						style="border-radius: 12rpx;width: 100%;height: 100%;" mode=""></image>
					<!-- <video v-else id="myVideo" :src="goodsInfo.videos.split(',')[0]" controls
						style="border-radius: 12rpx;width: 100%;height: 100%;"></video> -->
					<image src="/static/images/sp.png" mode="aspectFill" style="border-radius: 12rpx;width: 100%;height: 100%;"
						v-else>
					</image>
				</view>
				<view class="flex-c sb ml24" style="height: 100%; width:calc(100% - 170rpx);">
					<u-cell-group :border="false">
						<u-cell :border="false">
							<view slot="title" class="f30 c333 bold text-cut">
								{{goodsInfo.goodTitle}}
							</view>
							<view slot="label" class="tags flex sb alic">
								<view class="goods_description_tags flex" style="flex-wrap: nowrap;padding: 8rpx 0;">
									<view class="tag nowrap">{{goodsInfo.brandName}}</view>
									<view class="tag nowrap">{{ goodsInfo.degreeName }}</view>
								</view>
								<!-- <view style="margin-right: -15%;width: 200rpx;text-align: end;">{{ goodsInfo.needCount ||'0'}}人想要</view> -->
							</view>
						</u-cell>
					</u-cell-group>
					<view class="price f32 bold" style="color: red;"><text
							v-if="goodsInfo.goodPrice">￥</text>{{ goodsInfo.goodPrice?goodsInfo.goodPrice:'面议'}}</view>
				</view>
			</view>
		</view>
		<view class="footer">
			<v-button width="686rpx" height="100rpx" type="active" font-size="32rpx" @click="saveTrends">发布</v-button>
		</view>
		<!-- <u-modal :show="isShowTips" title="提示" content='申请(获取定位)权限，便于您使用该功能用于发布动态展示给附近用户' @confirm="confirmQx"></u-modal> -->
		<!-- <u-modal :show="isShowTipXc" title="提示" content='申请(获取相册/相机)权限，便于您使用该功能用于发布动态展示给附近用户' -->
		<!-- @confirm="confirmQxXc"></u-modal> -->
		<u-popup :show="isShowTipXc" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请(获取相册/相机)权限，便于您使用该功能用于发布动态展示给附近用户
			</view>
		</u-popup>
		<u-popup :show="isShowTips" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请(获取定位)权限，便于您使用该功能用于发布动态展示给附近用户
			</view>
		</u-popup>
	</view>
</template>


<script>
	import configdata from "@/common/config.js"
	export default {
		data() {
			return {
				contentImage: [],
				trendsContent: '',
				location: {},
				lng: '',
				lat: '',
				titType: '',
				goodsInfo: '',
				videoList: [],
				timer: '',
				isShowTips: false,
				isShowTipXc: false
			}
		},
		onLoad(option) {
			this.titType = option.titType
			if (option.titType == 1) {
				uni.setNavigationBarTitle({
					title: '分享好物'
				})
			} else {
				uni.setNavigationBarTitle({
					title: '发布动态'
				})
			}
			let that = this
			// #ifndef APP
			uni.getLocation({
				type: 'wgs84',
				success: function(res) {
					console.log('当前位置信息：' + res);
					console.log('当前位置的经度：' + res.longitude);
					console.log('当前位置的纬度：' + res.latitude);
					that.lng = res.longitude
					that.lat = res.latitude
					that.selectCity(res.longitude, res.latitude);
				}
			});
			// #endif
		},
		onShow() {
			uni.$once('goodsInfo', data => {
				this.goodsInfo = data
			})
			console.log(this.goodsInfo, "this.goodsInfothis.goodsInfo")
		},
		methods: {
			// 详情图删除
			removeImg(type, index) {
				console.log(index)
				if (type == 0) {
					this.contentImage.splice(index, 1)
				} else {
					this.videoList.splice(index, 1)
				}
			},
			// 选择上传图片或视频
			chooseVideoImage() {
				let that = this;
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios

				} else { //安卓
					console.log('走这里了')
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission
						.READ_EXTERNAL_STORAGE)
					console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTipXc = true
						plus.android.requestPermissions(['android.permission.READ_EXTERNAL_STORAGE'], (
							success) => {
							if (success.deniedAlways && success.deniedAlways.length > 0) {
								that.isShowTipXc = true
								uni.showModal({
									title: '获取您的相册/相机信息',
									content: '申请(获取相册/相机)权限，便于您使用该功能用于发布动态展示给附近用户',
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
										that.isShowTipXc = false
									}
								});

							} else {
								that.isShowTipXc = false
							}
						}, (err) => {
							console.log(err)
							that.isShowTipXc = false
						})
						return
					} else {
						that.isShowTipXc = false
					}
				}
				that.isShowTipXc = false
				uni.showActionSheet({
					title: '选择上传类型',
					itemList: ['图片', '视频'],
					success: res => {
						console.log(res);
						if (res.tapIndex == 0) {
							that.chooseImages();
						} else {
							that.chooseVideo();
						}
					}
				});
				// #endif
				// #ifndef APP
				uni.showActionSheet({
					title: '选择上传类型',
					itemList: ['图片', '视频'],
					success: res => {
						console.log(res);
						if (res.tapIndex == 0) {
							that.chooseImages();
						} else {
							that.chooseVideo();
						}
					}
				});
				// #endif
			},
			// 上传图片
			chooseImages(url) {
				let that = this
				console.log(that.config, 'that.config')
				uni.chooseImage({
					count: 9,
					sourceType: ['album', 'camera'],
					success: res => {
						console.log(res.tempFilePaths, "res.tempFilePaths")
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							// console.log(res.tempFilePaths[i], "res.tempFilePaths[i]")
							that.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								// url: 'http://192.168.0.129:8081/alioss/upload', //真实的接口地址
								url: that.config("APIHOSTA") + '/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									that.contentImage.push(JSON.parse(uploadFileRes.data).data)
									console.log(that.contentImage, "that.contentImage")
									uni.hideLoading();
								}
							});
						}
					}
				})
			},
			// 上传视频
			chooseVideo() {
				let that = this
				uni.chooseVideo({
					maxDuration: 60,
					count: 1,
					sourceType: ['camera', 'album'],
					success: res => {
						uni.showLoading({
							title: "上传中..."
						})
						// console.log(res.tempFilePath);
						// this.res_url2 = res.tempFilePath;
						// console.log(this.res_url2)
						var that = this;
						uni.uploadFile({
							url: that.config("APIHOSTA") + '/alioss/uploadMusic',
							filePath: res.tempFilePath,
							name: 'file',
							success(res1) {
								uni.hideLoading();
								let a = JSON.parse(res1.data);
								that.videoList.push(a.data.url)
								console.log(a, "aaaaaa")
							},
							fail(res) {
								uni.hideLoading();
								console.log(res)
							}
						});
					}
				});
			},
			// 选择地址
			addLocation() {
				let that = this;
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
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
						that.lng = res.longitude
						that.lat = res.latitude
						that.selectCity(res.longitude, res.latitude);
					}
				});
				// #endif
				// #ifndef APP
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
						that.lng = res.longitude
						that.lat = res.latitude
						that.selectCity(res.longitude, res.latitude);
					}
				});
				// #endif
			},
			// 获取城市
			selectCity(longitude, latitude) {
				let data = {
					lat: latitude,
					lng: longitude
					// lat: '34.22259',
					// lng: '108.94878'
				}
				this.$Request.getT('/app/Login/selectCity', data).then(res => {
					if (res.code == 0) {
						this.location = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 发布动态
			saveTrends() {
				let trendsImage = this.contentImage.toString()
				console.log(trendsImage, "trendsImagetrendsImagetrendsImage")
				if (this.trendsContent == '') {
					uni.showToast({
						title: '说点好玩的~',
						icon: 'none'
					})
					return
				}
				if ((this.contentImage == '' || this.contentImage == null) && (this.videoList == '' ||
						this.videoList == null)) {
					uni.showToast({
						title: '还需要图片/视频才能发布哦~',
						icon: 'none'
					})
					return
				}
				let data = {
					// lat: '34.22259',
					// lng: '108.94878',
					userId: uni.getStorageSync('userId'),
					trendsImage: this.contentImage.toString(),
					trendsContent: this.trendsContent,
					province: this.location.province || '',
					city: this.location.city || '',
					district: this.location.district || '',
					lng: this.lng,
					lat: this.lat,
					goodId: this.goodsInfo.goodId || '',
					videoUrl: this.videoList.toString()
				}
				uni.showLoading({
					title: '发布中....'
				})
				this.timer = setTimeout(() => {
					uni.showLoading({
						title: 'AI正在审核中....'
					})
				}, 3000);
				this.$Request.postT('/app/trends/saveTrends', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: "发布成功",
							icon: 'none'
						})
						setTimeout(() => {
							uni.redirectTo({
								url: '/subpackage/my_activity/my_dynamic'
							})
						}, 500)
						clearTimeout(this.timer);
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
						clearTimeout(this.timer);
					}
				})
			},
			config: function(name) {
				var info = null;
				if (name) {
					var name2 = name.split("."); //字符分割
					if (name2.length > 1) {
						info = configdata[name2[0]][name2[1]] || null;
					} else {
						info = configdata[name] || null;
					}
					if (info == null) {
						let web_config = cache.get("web_config");
						if (web_config) {
							if (name2.length > 1) {
								info = web_config[name2[0]][name2[1]] || null;
							} else {
								info = web_config[name] || null;
							}
						}
					}
				}
				return info;
			},
			beforeDestroy() {
				// 组件销毁前清理定时器
				if (this.timer) {
					clearTimeout(this.timer);
				}
			}
		}
	}
</script>


<style lang="scss" scoped>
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

	.good_info {
		width: calc(100% - 60rpx);
		margin: auto;
		background-color: #fff;
		padding: 30rpx 20rpx;
		border-radius: 25rpx;
	}

	::v-deep.uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.good_info_ {
		width: calc(100% - 75rpx);
		margin: auto;
	}

	.tag {
		font-size: 24rpx;
		color: #999;
		position: relative;

		&:not(:first-child) {
			margin-left: 30rpx;

			&::before {
				content: '';
				position: absolute;
				width: 2rpx;
				height: 20rpx;
				left: -14rpx;
				top: 50%;
				transform: translateY(-50%);
				background: #999;
			}
		}
	}

	.footer {
		position: fixed;
		bottom: 26rpx;
		left: 0;
		right: 0;

		::v-deep.btn {
			margin: 0 auto;
		}
	}

	.publish {
		padding-top: 24rpx;

		.upload_style {
			width: 200rpx;
			height: 220rpx;
			border-radius: 12rpx;
			background: #f5f5f5;
		}

		.p_local {
			width: 26rpx;
			height: 26rpx;
		}

		::v-deep.btn {
			margin-top: 34rpx;
		}
	}

	::v-deep .u-cell-group {

		.u-cell {
			.u-cell__body {
				padding-left: 0 !important;
				padding-right: 0 !important;
			}



			&:first-child {
				.u-cell__body {
					padding-top: 0 !important;
				}
			}

			&:last-child {
				.u-cell__body {
					padding-bottom: 0 !important;
				}
			}
		}
	}

	/deep/ .u-cell__body__content {
		width: 100% !important;
	}

	/deep/ .u-cell__title {
		width: 100% !important;
	}
</style>