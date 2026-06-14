<template>
	<view>
		<view class="feedback-title">
			<text>问题和意见</text>
			<text @tap="chooseMsg">快速键入</text>
		</view>
		<view class="feedback-body"><textarea placeholder="请详细描述你的问题和意见..." v-model="sendDate.content"
				class="feedback-textare" /></view>
		<view class="feedback-title"><text>QQ/邮箱</text></view>
		<view class="feedback-body"><input class="feedback-input" v-model="sendDate.contact" placeholder="方便我们联系你 " />
		</view>

		<button style="" class="feedback-submit" @tap="send">提交</button>
		<view class="callkef" @click="callShop">
			<image src="../../static/icon_mine_kfzx.png" mode=""></image>
			<view>反馈客服</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				msgContents: ['界面显示错乱', '启动缓慢，卡出翔了', 'UI无法直视，丑哭了', '偶发性崩溃'],
				stars: [1, 2, 3, 4, 5],
				imageList: [],
				sendDate: {
					score: 5,
					content: '',
					contact: ''
				}
			};
		},
		onLoad() {},
		methods: {
			chooseMsg() {
				//快速输入
				uni.showActionSheet({
					itemList: this.msgContents,
					success: res => {
						this.sendDate.content = this.msgContents[res.tapIndex];
					}
				});
				// uni.chooseImage({
				// 	sourceType: ['camera', 'album'],
				// 	sizeType: 'compressed',
				// 	count: 8 - this.imageList.length,
				// 	success: res => {
				// 		this.imageList = this.imageList.concat(res.tempFilePaths);
				// 	}
				// });
			},
			chooseImg() {
				//选择图片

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
				console.log(JSON.stringify(this.sendDate));

				if (!this.sendDate.content) {
					uni.showToast({
						icon: 'none',
						title: '请输入反馈内容'
					});
					return;
				}
				if (!this.sendDate.contact) {
					uni.showToast({
						icon: 'none',
						title: '请填写QQ或邮箱'
					});
					return;
				}
				let data = {
					phone: this.sendDate.contact,
					content: this.sendDate.content,
					state: 2
				}
				this.$Request.postJson('/app/message/insertMessage', {
					phone: this.sendDate.contact,
					content: this.sendDate.content,
					state: 2
				}).then(res => {
					if (res.code === 0) {
						uni.showToast({
							title: '提交成功'
						});
						setTimeout(function() {
							uni.navigateBack();
						}, 1000);
					}
				});
			},
			callShop() {
				let that = this;
				// 获取客服
				if (uni.getStorageSync('kefuType') == 1) {
					uni.makePhoneCall({
						phoneNumber: uni.getStorageSync('kefuPhone')
					});
				} else if (uni.getStorageSync('kefuType') == 3) {
					uni.navigateTo({
						url: '/mine/kefu/kefu'
					})
				} else {
					// #ifdef MP-WEIXIN
					try {
						wx.openCustomerServiceChat({
							extInfo: {
								url: that.$queue.getData('kefuUrl')
							},
							corpId: that.$queue.getData('kefuAppId'),
							success(res) {},
							fail(res) {
								console.error(res)
							}
						})
					} catch (error) {
						console.error("catchcatch" + error)
						uni.showToast({
							title: '请更新至微信最新版本'
						});
					}
					// #endif
					// #ifndef MP-WEIXIN
					let url = this.$queue.getData('kefuUrl');
					if (url.indexOf('/pages/') !== -1 || url.indexOf('/my/') !== -1) {
						uni.navigateTo({
							url
						});
					} else {
						//#ifndef H5
						uni.navigateTo({
							url: '/pages/index/webView?url=' + url
						});
						//#endif
						//#ifdef H5
						window.location.href = url;
						//#endif
					}
					// #endif
				}
			},
		}
	};
</script>

<style>
	@font-face {
		font-family: uniicons;
		font-weight: normal;
		font-style: normal;
		src: url('https://img-cdn-qiniu.dcloud.net.cn/fonts/uni.ttf') format('truetype');
	}

	page {
		background-color: #F5F7FF;
	}

	view {
		font-size: 28upx;
	}

	.callkef {
		background-color: #FFE60F;
		width: 120rpx;
		height: 120rpx;
		border-radius: 50%;
		padding-top: 22rpx;
		position: fixed;
		right: 30rpx;
		top: 70%;
	}

	.callkef image {
		width: 40rpx;
		height: 40rpx;
		display: block;
		margin: auto;
	}

	.callkef view {
		text-align: center;
		font-size: 22upx;
		padding-top: 5rpx;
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

	}

	.feedback-input {
		font-size: 32upx;
		height: 60upx;
		padding: 15upx 20upx;
		line-height: 60upx;
	}


	.feedback-submit {
		background: #FFE60F;
		color: #ffffff;
		margin: 20upx;
		margin-top: 32upx;
	}
</style>