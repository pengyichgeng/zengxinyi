<template>
	<view class="share container">
		<v-card padding="36rpx">
			<textarea class="f28" placeholder="晒出你的宝贝，只晒不卖哦~" placeholder-style="font-size:28rpx;color:#b3b3b3;"
				v-model="describeText"></textarea>
			<view class="" style="display: flex;flex-wrap: wrap;justify-content: space-between;">
				<image v-if="contentImage.length > 0" v-for="(item,index) in contentImage" :key="index" @click="chooseImages()"
					:src="item" style="width: calc((100%/3) - 10rpx);height: 220rpx;border-radius: 12rpx;margin-bottom: 10rpx;">
				</image>
				<video v-if="videoList.length > 0" id="myVideo" v-for="(item,index) in videoList" :key="index" :src="item"
					@error="videoErrorCallback" enable-danmu danmu-btn controls></video>
				<view class="upload_style flex-c alic jc" @click="chooseVideoImage" v-if="contentImage.length <= 8">
					<u-icon name="plus"></u-icon>
					<text class="f24 c666" style="margin-top: 14rpx;">添加图片</text>
				</view>
			</view>
			<view class="operate flex alic">
				<v-button type="disabled" :bold="false" width="182rpx" height="56rpx">
					<view class="flex alic">
						<image :src="icons.p_topic" mode="scaleToFill" />
						<text class="f26 c666 nowrap" style="margin-left: 14rpx;">选择话题</text>
					</view>
				</v-button>
				<v-button type="disabled" :bold="false" width="182rpx" height="56rpx">
					<view class="flex alic">
						<image :src="icons.p_local" mode="scaleToFill" />
						<text class="f26 c666 nowrap" style="margin-left: 14rpx;">添加位置</text>
					</view>
				</v-button>
			</view>
		</v-card>
		<view class="footer">
			<v-button width="686rpx" height="100rpx" type="active" font-size="32rpx" @click="savaGoodThings">发布</v-button>
		</view>
	</view>
</template>


<script>
	import icons from './importIcon'
	export default {
		data() {
			return {
				icons: Object.freeze(icons),
				location: {},
				lng: '',
				lat: '',
				contentImage: [],
				videoList: [],
				describeText: '' //好物描述
			}
		},
		onLoad() {
			let that = this
			uni.getLocation({
				type: 'wgs84',
				success: function(res) {
					console.log('当前位置信息：' + res);
					console.log('当前位置的经度：' + res.longitude);
					console.log('当前位置的纬度：' + res.latitude);
					this.lng = res.longitude
					this.lat = res.latitude
					that.selectCity(res.longitude, res.latitude);
				}
			});
			// this.selectCity()
		},
		methods: {
			// 选择上传图片或视频
			chooseVideoImage() {
				uni.showActionSheet({
					title: '选择上传类型',
					itemList: ['图片', '视频'],
					success: res => {
						console.log(res);
						if (res.tapIndex == 0) {
							this.chooseImages();
						} else {
							this.chooseVideo();
						}
					}
				});
			},
			// 上传图片
			chooseImages(url) {
				let that = this
				uni.chooseImage({
					count: 3,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < 1; i++) {
							that.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								// url: 'http://192.168.0.129:8081/alioss/upload', //真实的接口地址
								url: 'https://xianyu.xianmaxiong.com/sqx_fast/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									that.contentImage.push(JSON.parse(uploadFileRes.data).data)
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
						console.log(res.tempFilePath);
						this.res_url2 = res.tempFilePath;
						console.log(this.res_url2)
						var that = this;
						uni.uploadFile({
							url: 'https://xianyu.xianmaxiong.com/sqx_fast/alioss/uploadMusic',
							filePath: that.res_url2,
							name: 'file',
							success(res1) {
								uni.hideLoading();
								let a = JSON.parse(res1.data);
								that.videoList = a.data
								console.log(res1)
								console.log(that.videoList, "dddddddddddd")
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
				let that = this
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
						this.lng = res.longitude
						this.lat = res.latitude
						that.selectCity(res.longitude, res.latitude);
					}
				});
			},
			// 获取城市
			selectCity(latitude, longitude) {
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
			// 添加分享好物
			savaGoodThings() {
				let data = {
					userId: uni.getStorageSync('userId'),
					// thingsName:好物名称
					remark: this.describeText,
					img: this.contentImage.toString(),
					address: '西安市'
				}
				this.$Request.postT('/app/goodThings/savaGoodThings', ).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '分享成功！',
						})
						setTimeout(() => {
							uni.navigateBack()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}

		}
	}
</script>


<style lang="scss" scoped>
	.footer {
		position: fixed;
		bottom: 26rpx;
		left: 0;
		right: 0;

		::v-deep.btn {
			margin: 0 auto;
		}
	}

	::v-deep.uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.share {
		padding-top: 24rpx;

		textarea {
			margin-top: 28rpx;
			margin-bottom: 34rpx;
		}

		image {
			width: 26rpx;
			height: 26rpx;
		}

		.upload_style {
			width: 200rpx;
			height: 220rpx;
			border-radius: 12rpx;
			background: #f5f5f5;
			margin-bottom: 30rpx;
		}

		.operate {
			::v-deep.btn {
				&:first-child {
					margin-right: 14rpx;
				}
			}
		}
	}
</style>