<template>
	<view class="page">
		<view class="feedback-title">
			<text>评价</text>
			<!-- <text @tap="chooseMsg">快速键入</text> -->
		</view>
		<view class="feedback-body"><textarea placeholder="请输入你的评价..." v-model="sendDate.content"
				class="feedback-textare" /></view>
		<!-- <view class="feedback-title"><text>QQ/邮箱</text></view> -->
		<!-- <view class="feedback-body"><input class="feedback-input" v-model="sendDate.mail" placeholder="方便我们联系你 " /></view> -->
		<view class="feedback-title feedback-star-view">
			<text>订单评分</text>
			<view class="feedback-star-view">
				<!-- <text class="feedback-star" v-for="(value, key) in stars" :key="key" :class="key < sendDate.score ? 'active' : ''" @tap="chooseStar(value)"></text> -->
			</view>
			<u-rate :count="count" v-model="value"></u-rate>
		</view>
		<view class="feedback-title">
			<text>评价图片</text>
		</view>
		<view class="release_image">
			<shmily-drag-image :list.sync="imageList" :number="6"></shmily-drag-image>
		</view>
		<button type="primary" style="background:rgb(255, 230, 15);margin-top: 32upx;" class="feedback-submit"
			@tap="send">提交</button>
	</view>
</template>

<script>
	import shmilyDragImage from '../../components/shmily-drag-image/shmily-drag-image.vue'
	export default {
		components: {
			shmilyDragImage
		},
		data() {
			return {
				msgContents: ['界面显示错乱', '启动缓慢，卡出翔了', 'UI无法直视，丑哭了', '偶发性崩溃'],
				stars: [1, 2, 3, 4, 5],
				imageList: [],
				sendDate: {
					score: 5,
					content: '',
					contact: ''
				},
				orderTakingId: '',
				count: 5,
				value: 5,
				indentNumber: '',
				userId: '',
				evaluateType: ''
			};
		},
		onLoad(e) {
			this.orderId = e.orderId
			// this.indentNumber = e.indentNumber
			// this.evaluateType = e.evaluateType
			this.userId = uni.getStorageSync('userId')
			// let deviceInfo = {
			// 	appid: plus.runtime.appid,
			// 	imei: plus.device.imei, //设备标识
			// 	p: plus.os.name === 'Android' ? 'a' : 'i', //平台类型，i表示iOS平台，a表示Android平台。
			// 	md: plus.device.model, //设备型号
			// 	app_version: plus.runtime.version,
			// 	plus_version: plus.runtime.innerVersion, //基座版本号
			// 	os: plus.os.version,
			// 	net: '' + plus.networkinfo.getCurrentType()
			// };
			// this.sendDate = Object.assign(deviceInfo, this.sendDate);
		},
		methods: {
			close(e) {
				this.imageList.splice(e, 1);
			},
			chooseMsg() {
				//快速输入
				uni.showActionSheet({
					itemList: this.msgContents,
					success: res => {
						this.sendDate.content = this.msgContents[res.tapIndex];
					}
				});
			},
			chooseImg() {
				//选择图片
				uni.chooseImage({
					sourceType: ['camera', 'album'],
					sizeType: 'compressed',
					count: 8 - this.imageList.length,
					success: res => {
						this.imageList = this.imageList.concat(res.tempFilePaths);
					}
				});
			},
			chooseStar(e) {
				//点击评星
				this.sendDate.score = e;
			},
			previewImage() {
				//预览图片
				uni.previewImage({
					urls: this.imageList
				});
			},
			send() {
				//发送反馈
				let images = '';
				console.log(JSON.stringify(this.sendDate));

				if (!this.sendDate.content) {
					uni.showToast({
						icon: 'none',
						title: '请输入评价内容'
					});
					return;
				}
				if (this.$queue.getChatSearchKeys(this.sendDate.content)) {
					uni.showToast({
						title: '输入内容带有非法关键字请重新输入',
						mask: false,
						duration: 1500,
						icon: "none"
					});

					return;
				}
				if (this.imageList.length == 0) {
					uni.hideLoading();
					this.$queue.showToast('请添加图片!');
					return;
				} else {
					for (var i = 0; i < this.imageList.length; i++) {
						if (i === 0) {
							images = this.imageList[i];
						} else {
							images = images + ',' + this.imageList[i];
						}
					}
				}
				this.$queue.showLoading('加载中...');
				let data = {
					userId: this.userId, //用户id
					orderId: this.orderId, //订单id
					satisfactionFlag: this.value, //评级 1:非常差 2:差 3:一般 4:满意 5:非常满意
					evaluateImg: images, //评价图片
					evaluateMessage: this.sendDate.content
				}
				uni.showLoading({
					title: '评价中...'
				})
				this.$Request.postT('/app/orders/appEvaluate', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '评价成功'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 500)
						} else {
							uni.showToast({
								title: '评价失败',
								icon: 'none'
							})
						}
					})
			}
		}
	};
</script>

<style>
	::v-deepuni-button:after {
		border: none;
	}

	@font-face {
		font-family: uniicons;
		font-weight: normal;
		font-style: normal;
		src: url('https://img-cdn-qiniu.dcloud.net.cn/fonts/uni.ttf') format('truetype');
	}

	page {
		background-color: #F5F5F5;
	}

	view {
		font-size: 28upx;
	}

	.input-view {
		font-size: 28upx;
	}

	.close-view {
		text-align: center;
		line-height: 14px;
		height: 16px;
		width: 16px;
		border-radius: 50%;
		background: #ff5053;
		color: #ffffff;
		position: absolute;
		top: -6px;
		right: -4px;
		font-size: 12px;
	}

	/* 上传 */
	.uni-uploader {
		flex: 1;
		flex-direction: column;
	}

	.uni-uploader-head {
		display: flex;
		flex-direction: row;
		justify-content: space-between;
	}

	.uni-uploader-info {
		color: #b2b2b2;
	}

	.uni-uploader-body {
		margin-top: 16upx;
	}

	.uni-uploader__files {
		display: flex;
		flex-direction: row;
		flex-wrap: wrap;
	}

	.uni-uploader__file {
		margin: 10upx;
		width: 210upx;
		height: 210upx;
	}

	.uni-uploader__img {
		display: block;
		width: 210upx;
		height: 210upx;
	}

	.uni-uploader__input-box {
		position: relative;
		margin: 10upx;
		width: 208upx;
		height: 208upx;
		border: 2upx solid #d9d9d9;
	}

	.uni-uploader__input-box:before,
	.uni-uploader__input-box:after {
		content: ' ';
		position: absolute;
		top: 50%;
		left: 50%;
		-webkit-transform: translate(-50%, -50%);
		transform: translate(-50%, -50%);
		background-color: #d9d9d9;
	}

	.uni-uploader__input-box:before {
		width: 4upx;
		height: 79upx;
	}

	.uni-uploader__input-box:after {
		width: 79upx;
		height: 4upx;
	}

	.uni-uploader__input-box:active {
		border-color: #999999;
	}

	.uni-uploader__input-box:active:before,
	.uni-uploader__input-box:active:after {
		background-color: #999999;
	}

	.uni-uploader__input {
		position: absolute;
		z-index: 1;
		top: 0;
		left: 0;
		width: 100%;
		height: 100%;
		opacity: 0;
	}

	/*问题反馈*/
	.feedback-title {
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		align-items: center;
		padding: 20upx;
		color: #8f8f94;
		font-size: 28upx;
	}

	.feedback-star-view.feedback-title {
		justify-content: flex-start;
		margin: 0;
	}

	.feedback-quick {
		position: relative;
		padding-right: 40upx;
	}

	.feedback-quick:after {
		font-family: uniicons;
		font-size: 40upx;
		content: '\e581';
		position: absolute;
		right: 0;
		top: 50%;
		color: #bbb;
		-webkit-transform: translateY(-50%);
		transform: translateY(-50%);
	}

	.feedback-body {
		font-size: 32upx;
		padding: 16upx;
		margin: 16upx;
		border-radius: 16upx;
		background: #FFFFFF;
		/* color: #FFF; */
	}

	.feedback-textare {
		height: 200upx;
		font-size: 34upx;
		line-height: 50upx;
		width: 100%;
		box-sizing: border-box;
		padding: 20upx 30upx 0;
		color: #8f8f94;
	}

	.feedback-input {
		font-size: 32upx;
		height: 60upx;
		padding: 15upx 20upx;
		line-height: 60upx;
	}

	.feedback-uploader {
		padding: 22upx 20upx;
	}

	.feedback-star {
		font-family: uniicons;
		font-size: 40upx;
		margin-left: 6upx;
	}

	.feedback-star-view {
		margin-left: 20upx;
	}

	.feedback-star:after {
		content: '\e408';
	}

	.feedback-star.active {
		color: #ffb400;
	}

	.feedback-star.active:after {
		content: '\e438';
	}

	.feedback-submit {
		background: rgb(255, 230, 15);
		color: #333333;
		margin: 20upx;
	}
</style>