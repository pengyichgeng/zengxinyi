<template>
	<view class="page" style="background-color: #FFFFFF;">
		<view class="feedback-title">
			<text style="font-size: 32rpx;">投诉内容</text>
		</view>
		<view class="feedback-body"><textarea placeholder="请输入投诉内容..." v-model="sendDate.content"
				class="feedback-textare" /></view>
		<view class="feedback-title">
			<text style="font-size: 32rpx;">投诉图片</text>
		</view>
		<view class="release_image" style="margin-left: -4rpx;margin-top: -10rpx;">
			<shmily-drag-image :list.sync="imageList" :number="6" :typeText="1"></shmily-drag-image>
		</view>
		<button class="feedback-submit" @tap="send">提交投诉</button>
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
				complaintId: '',
				platform: 1,
				platformId: '',
				sendDate: {
					content: '',
					contact: ''
				},
				XCXIsSelect: '否',
				userId: uni.getStorageSync('userId'),
				orderType: ''
			};
		},
		onLoad(e) {
			this.XCXIsSelect = this.$queue.getData("XCXIsSelect");
			if (e.complaintId) {
				this.complaintId = e.complaintId;
			}
			if (e.orderType) {
				this.orderType = e.orderType;
			}
			if (e.platformId) {
				this.platformId = e.platformId;
			}
		},
		methods: {
			send() {
				//发送反馈
				let images = '';
				let userId = this.$queue.getData('userId');
				if (!this.sendDate.content) {
					uni.showToast({
						icon: 'none',
						title: '请输入投诉内容'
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
				let data;
				if (this.orderType == 2) {
					data = {
						userId: this.userId,
						orderType: this.orderType,
						wrongExplain: this.sendDate.content,
						goodId: this.complaintId,
						complaintImg: images
					}
				} else {
					data = {
						userId: this.userId,
						orderType: this.orderType,
						wrongExplain: this.sendDate.content,
						defendantUserId: this.complaintId,
						complaintImg: images
					}
				}
				this.$Request.postJson('/app/orders/insertComplaint', data).then(res => {
					if (res.code === 0) {
						this.$queue.showToast('投诉成功，等待平台处理！')
						setTimeout(function() {
							uni.navigateTo({
								url: '/mine/mytousu/index'
							})
						}, 2000);
					} else {
						uni.hideLoading();
						uni.showModal({
							showCancel: false,
							title: '投诉失败',
							content: res.msg
						});
					}
				});
			}
		}
	};
</script>

<style>
	/* @font-face {
		font-family: uniicons;
		font-weight: normal;
		font-style: normal;
		src: url('https://img-cdn-qiniu.dcloud.net.cn/fonts/uni.ttf') format('truetype');
	} */

	text {
		/* color: #FFFFFF; */
	}

	page {
		background-color: #FFFFFF !important;
	}

	view {
		font-size: 28upx;
	}

	.release_image {
		margin: 20rpx;
		width: 95%;
		/* margin: 0 auto; */
	}

	/*问题反馈*/
	.feedback-title {
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		align-items: center;
		padding: 20upx;
		/* color: #8f8f94; */
		color: #000;
		font-size: 28upx;
	}

	.feedback-star-view.feedback-title {
		justify-content: flex-start;
		margin: 0;
	}

	.feedback-body {
		font-size: 28upx;
		padding: 16upx;
		margin: 16upx;
		border-radius: 16upx;
		background: #F5F5F5;
		color: #000;
	}

	.feedback-textare {
		height: 200upx;
		font-size: 30upx;
		line-height: 50upx;
		width: 100%;
		box-sizing: border-box;
		padding: 20upx 30upx 0 0;
	}

	.feedback-input {
		font-size: 32upx;
		height: 60upx;
		padding: 15upx 20upx;
		line-height: 60upx;
	}


	.feedback-submit {
		background: rgb(255, 230, 15);
		color: #333333;
		margin: 20upx;
		margin-top: 32upx;
	}

	::v-deepuni-button:after {
		border: none;
	}
</style>