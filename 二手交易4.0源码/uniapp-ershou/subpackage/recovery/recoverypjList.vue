<template>
	<view class="">
		<view class="" style="margin-top: 30rpx;" v-if="type == 0">
			<view class="" v-for="(item,index) in ljList" :key="index"
				style="width: calc(100% - 60rpx);margin: auto;border-radius: 24rpx;background-color: #fff;padding: 30rpx;margin-bottom: 20rpx;">
				<view class="flex sb alic">
					<view class="flex">
						<view style="width: 76rpx;height: 76rpx;border-radius: 50%;overflow: hidden;margin-right: 20rpx;">
							<image class="icon" style="width: 100%;height: 100%;" :src="item.avatar || '/static/logo.png'"></image>
						</view>
						<view style="width: 54%;">
							<text class="f26 c333">{{item.userName}}</text>
							<view class="f24 c999">上门回收{{item.goodsTitle || ''}}</view>
						</view>
					</view>
					<view class="">
						<text class="f24 c999">{{item.createTime}}</text>
					</view>
				</view>
				<view class="f28 c333" style="margin-top: 20rpx;">{{item.evaluateMessage}}</view>
				<view class="grid_item_" v-if="item.evaluateImg&&item.evaluateImg != null">
					<image :src="item" v-for="(item, index) in item.evaluateImg.split(',')" :key="index">
					</image>
				</view>
			</view>
		</view>
		<empty v-if="ljList.length == 0&&type == 0"></empty>
		<view class="" v-if="type == 1||type == 2">
			<view class="comment_list mt24" v-if="commentLists&&commentLists.length>0">
				<view class="list" v-if="type == 1">
					<template v-for="(item, index) in commentLists">
						<view class="swipe-action_ ">
							<u-image class="icon" width="76rpx" height="76rpx" shape="circle"
								:src="item.avatar||'../../static/logo.png'" @click="selectBlackByUserIdTo(item.userId)"></u-image>
							<!-- #ifdef MP-WEIXIN -->
							<view style="margin-left: 20rpx;width: 54%;">
							<!-- #endif -->
								<!-- #ifndef MP-WEIXIN -->
								<view style="width: 54%;">
								<!-- #endif -->
									<view class="flex align-center">
										<view class="" style="color: #666666;font-size: 28rpx;">{{item.userName||''}}</view>
										<view class="margin-left-sm" style="color: #666666;font-size: 24rpx;"
											v-if="userId == goodInfo.userId" @click="tapBtn(1,item.messageId,item.userId)">
											回复</view>
										<view class="margin-left-sm" style="color: #666666;font-size: 24rpx;"
											@click="tapBtn(0,item.messageId,item.userId)" v-if="userId == goodInfo.userId">
											删除
										</view>
									</view>
									<view class="label">{{ item.messageContent ||''}}</view>
								</view>
								<view class="value" v-if="item.createTime">{{ item.createTime.substring(0, 16) ||''}}</view>
							</view>
							<view class="" v-for="(option, optionIndex) in item.goodsMessageList">
								<view class="swipe-action ">
									<u-image class="icon" width="76rpx" height="76rpx" shape="circle"
										:src="option.avatar||'../../static/logo.png'"
										@click="selectBlackByUserIdTo(option.userId)"></u-image>
									<!-- #ifdef MP-WEIXIN -->
									<view style="margin-left: 20rpx;width: 54%;">
									<!-- #endif -->
										<!-- #ifndef MP-WEIXIN -->
										<view style="width: 54%;">
										<!-- #endif -->

											<view class="flex align-center">
												<view class="" style="color: #666666;font-size: 28rpx;">
													{{option.userName||''}}
												</view>
												<view class="margin-left-sm" style="color: #666666;font-size: 24rpx;"
													@click="tapBtn(2,option.messageId,option.userId)"
													v-if="userId == goodInfo.userId && userId == option.userId">
													删除
												</view>
											</view>
											<view class="label">{{ option.messageContent ||''}}</view>
										</view>
										<view class="value" v-if="option.createTime">
											{{ option.createTime.substring(0, 16) ||''}}
										</view>
									</view>
								</view>
					</template>
				</view>
				<view class="list" v-if="type == 2">
					<template v-for="(item, index) in commentLists">
						<view class="swipe-action_ ">
							<u-image class="icon" width="76rpx" height="76rpx" shape="circle"
								:src="item.avatar||'../../static/logo.png'" @click="selectBlackByUserIdTo(item.userId)"></u-image>
							<!-- #ifdef MP-WEIXIN -->
							<view style="margin-left: 20rpx;width: 54%;">
							<!-- #endif -->
								<!-- #ifndef MP-WEIXIN -->
								<view style="width: 54%;">
								<!-- #endif -->
									<view class="flex align-center">
										<view class="" style="color: #666666;font-size: 28rpx;">{{item.userName||''}}</view>
										<view class="margin-left-sm" style="color: #666666;font-size: 24rpx;"
											v-if="userId == trendsInfo.userId" @click="tapBtn(1,item.commentId,item.userId)">
											回复</view>
										<view class="margin-left-sm" style="color: #666666;font-size: 24rpx;"
											@click="tapBtn(0,item.commentId,item.userId)" v-if="userId == trendsInfo.userId">
											删除
										</view>
									</view>
									<view class="label">{{ item.commentContent ||''}}</view>
								</view>
								<view class="value" v-if="item.createTime">{{ item.createTime.substring(0, 16) ||''}}</view>
							</view>
							<view class="" v-for="(option, optionIndex) in item.commentList">
								<view class="swipe-action ">
									<u-image class="icon" width="76rpx" height="76rpx" shape="circle"
										:src="option.avatar||'../../static/logo.png'"
										@click="selectBlackByUserIdTo(option.userId)"></u-image>
									<!-- #ifdef MP-WEIXIN -->
									<view style="margin-left: 20rpx;width: 54%;">
									<!-- #endif -->
										<!-- #ifndef MP-WEIXIN -->
										<view style="width: 54%;">
										<!-- #endif -->
											<view class="flex align-center">
												<view class="" style="color: #666666;font-size: 28rpx;">
													{{option.userName||''}}
												</view>
												<view class="margin-left-sm" style="color: #666666;font-size: 24rpx;"
													@click="tapBtn(2,option.commentId,option.userId)"
													v-if="userId == trendsInfo.userId && userId == option.userId">
													删除
												</view>
											</view>
											<view class="label">{{ option.commentContent ||''}}</view>
										</view>
										<view class="value" v-if="option.createTime">{{ option.createTime.substring(0, 16) ||''}}</view>
									</view>
								</view>
					</template>
				</view>
			</view>
			<empty v-if="commentLists.length == 0&&type == 1||type == 2"></empty>
		</view>
		<!-- 回复留言框 -->
		<u-popup :show="hfshowPopup" mode="bottom" @close="closes" :closeOnClickOverlay="true">
			<view class="fabBtn_">
				<view class="" style="width: 80%;margin: 50rpx auto;">
					<u--input placeholder="说点什么吧~" border="surround" v-model="commentTextHf" @change="change"
						class="input"></u--input>
				</view>
				<view class="fabBtn" @click="hfMessage">发布</view>
			</view>
		</u-popup>
	</view>
</template>


<script>
	import icons from './importIcon'

	export default {
		components: {},
		data() {
			return {
				icons: Object.freeze(icons),
				list: [],
				ljList: [],
				listCategory: [],
				total: '0', //最近成交数
				keyValue: '',
				page: 1,
				userToken: uni.getStorageSync('token'),
				userId: uni.getStorageSync('userId'),
				type: '', //0--回收评论  1--商品评论  2--动态评论
				commentLists: [],
				options1: [{
					text: '删除',
					style: {
						backgroundColor: '#f56c6c'
					}
				}],
				goodId: '',
				commentIndex: 0,
				trendsUserId: '',
				trendsId: '',
				goodInfo: {},
				commentId: '',
				hfshowPopup: false,
				commentTextHf: '', //回复内容
				byUserId: '',
				commentListIndex: 0,
				trendsInfo: {}
			}
		},
		onLoad(option) {
			if (option.type) {
				this.type = option.type
			}
			console.log(this.type, "eeeeeeeeeeeeeee")
			if (option.goodId) {
				this.goodId = option.goodId
				this.getGoodsById()
			}
			if (option.trendsId) {
				this.trendsId = option.trendsId
				this.getTrendsInfo()
			}
			if (option.trendsUserId) {
				this.trendsUserId = option.trendsUserId
			}
			this.commentLists = []
			if (option.type == 1 || option.type == 2) {
				this.getGoodsMessageList()
			} else {
				this.lListByStatus()
			}
			if (option.type == 1) {
				uni.setNavigationBarTitle({
					title: '全部留言'
				})
			}
		},
		methods: {
			getTrendsInfo() {
				let data = {
					byUserId: uni.getStorageSync('userId'),
					trendsId: this.trendsId
				}
				uni.showLoading({
					title: "加载中..."
				})
				this.$Request.getT('/app/trends/getTrendsInfo', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.trendsInfo = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 查看个人主页前,看是否被拉黑
			selectBlackByUserIdTo(userId) {
				let data = {
					byUserId: userId
				}
				this.$Request.getT('/app/user/selectBlackByUserId', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.navigateTo({
							url: '/subpackage/dynamic/dynamic?userId=' + userId
						})
						console.log(res.code, 'res.code')
					} else {
						uni.showToast({
							title: '您已被拉黑不能查看该用户主页',
							icon: 'none'
						})
					}
				})
			},
			change(e) {
				console.log('change', e);
			},
			getGoodsMessageList() {
				uni.showLoading({
					title: '加载中...'
				})
				let url;
				let data;
				console.log(this.type, "eeeeeeeeeeeeeee")
				if (this.type == 1) {
					data = {
						goodId: this.goodId, //this.goodId
						page: this.page,
						limit: 10
					}
					url = '/app/goodsMessage/getGoodsMessageList'
				} else if (this.type == 2) {
					data = {
						page: this.page,
						limit: 10,
						trendsId: this.trendsId,
						byUserId: this.trendsUserId
					}
					url = '/app/trendsComment/getCommentList'
				}
				this.$Request.getT(url, data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							if (this.page == 1) {
								this.commentLists = res.data.records
							} else {
								this.commentLists = [...this.commentLists, ...res.data.records]
							}
							this.total = res.data.total
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
					})
			},
			// 累计成交评论列表
			lListByStatus() {
				let data = {
					page: this.page,
					limit: 10
				}
				this.$Request.getT('/app/orders/getTbOrdersListByStatus', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						if (this.page == 1) {
							this.ljList = res.data
						} else {
							this.ljList = [...this.ljList, ...res.data]
						}
						this.total = res.total
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			tapBtn(indes, commentId, userId, index) {
				this.commentIndex = indes
				this.byUserId = userId
				this.commentListIndex = index
				if (this.commentIndex == 0) {
					this.deleteGoodsMessageById(commentId)
				} else if (this.commentIndex == 1) {
					this.hfshowPopup = true
					this.commentId = commentId
				} else if (this.commentIndex == 2) {
					this.deleteGoodsMessageById(commentId, '确认删除本条评论吗？')
				}
				console.log(this.commentListIndex, "commentListIndex")
				// console.log('eeeeeeeee', e)
			},
			// 回复留言
			hfMessage() {
				let data = {
					byUserId: this.byUserId,
				}
				let url = '';
				if (this.type == 1) {
					data.goodId = this.goodId
					url = '/app/goodsMessage/replyGoodsMessage'
					data.messageContent = this.commentTextHf
					data.messageId = this.commentId
				} else {
					data.trendsId = this.trendsId
					url = '/app/trendsComment/replyTrendsComment'
					data.commentContent = this.commentTextHf
					data.commentId = this.commentId
				}
				this.$Request.postT(url, data).then(res => {
					if (res.code == 0) {
						this.hfshowPopup = false
						setTimeout(() => {
							this.page = 1
							this.getGoodsMessageList()
						}, 100)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
				this.commentTextHf = ''
			},
			closes() {
				this.hfshowPopup = false
			},
			// 删除商品留言
			deleteGoodsMessageById(messageId, title) {
				let that = this
				let url = '';
				let data = {};
				if (this.type == 1) {
					url = '/app/goodsMessage/deleteGoodsMessageById'
					data = {
						messageId: messageId
					}
				} else {
					url = '/app/trendsComment/deleteTrendsComment'
					data = {
						commentId: messageId
					}
				}
				uni.showModal({
					title: '删除提示',
					content: title ? title : '确认删除本条评论吗？删除后本条评论以及回复内容都将删除！',
					success: function(res) {
						if (res.confirm) {
							console.log('用户点击确定');
							that.$Request.postT(url, data).then(res => {
								if (res.code == 0) {
									uni.showToast({
										title: '删除成功'
									})
									setTimeout(() => {
										that.getGoodsMessageList()
									}, 100)
								} else {
									uni.showToast({
										title: res.msg,
										icon: 'none'
									})
								}
							})
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});
			},
			// 获取商品详情
			getGoodsById() {
				let that = this;
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					goodId: this.goodId, //this.goodId
					loginUserId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/goods/getGoodsById', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							this.goodInfo = res.data.data
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
					})
			},
		},
		onPullDownRefresh() {
			this.page = 1
			this.lListByStatus()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.lListByStatus()
			}
		},
	}
</script>


<style lang="scss" scoped>
	.fabBtn_ {
		width: calc(100% - 60rpx);
		margin: auto;
		display: flex;
		justify-content: space-between;
		align-items: center;
		/* #ifdef MP-WEIXIN */
		padding-bottom: 20rpx;
		/* #endif */
	}

	.fabBtn {
		background-color: #27AE60;
		color: #333333;
		margin: 30rpx auto;
		padding: 0 30rpx;
		text-align: center;
		border-radius: 12rpx;
		// font-size: 30rpx;
		font-weight: 600;
		margin-left: 20rpx;
		line-height: 74rpx;
		height: 74rpx;
	}

	.grid_item_ {
		display: flex;
		width: 90%;
		margin-top: 30rpx;
		flex-wrap: wrap;
		justify-content: space-between;
		// padding-bottom: 20rpx;
		margin-left: auto;

		image {
			width: calc((100%/3) - 20rpx);
			height: 160rpx;
			border-radius: 12rpx;
			margin-right: 10rpx;
			margin-bottom: 10rpx;
		}

		video {
			width: calc((100%/3) - 20rpx);
			height: 160rpx;
			border-radius: 12rpx;
			margin-right: 10rpx;
			margin-bottom: 10rpx;
		}
	}

	::v-deep.uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	::v-deep.u-cell__title-text {
		font-size: 28rpx !important;
	}

	::v-deep.u-cell__body {
		padding: 0 !important;
		padding-top: 24rpx !important;
	}

	::v-deep.card_header {
		font-size: 28rpx !important;
		padding-top: 24rpx !important;
		height: 60rpx !important;
		padding-left: 24rpx;
	}

	::v-deep.card_content {
		padding-top: 10rpx !important;
	}

	::v-deep.btn {
		margin: 0 auto;
		font-size: 32rpx;
	}

	.comment_list {
		padding: 0rpx 20rpx;
		padding-bottom: 0;
		background: #fff;
		// position: relative;

		.title {
			font-size: 28rpx;
			font-weight: bold;
		}

		.list {
			padding-bottom: 50rpx;

			::v-deep.u-cell-group {
				.u-line {
					background: #f5f5f5 !important;
				}

				.u-cell__body {
					padding: 36rpx 0 !important;
				}
			}
		}

		.icon {
			margin-right: 14rpx;
		}

		.label {
			font-size: 26rpx !important;
			color: #000 !important;
			padding-top: 13rpx;
		}

		.value {
			font-size: 24rpx;
			color: #999;
			margin-left: auto;
		}
	}

	::v-deep.uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.swipe-action_ {
		display: flex;
		align-items: center;
		padding: 34rpx 0;
		border-bottom: 1px solid #F5F5F5;

		.icon {
			margin-right: 20rpx;
		}
	}

	.swipe-action {
		display: flex;
		align-items: center;
		padding: 34rpx 0;
		border-bottom: 1px solid #F5F5F5;
		margin-left: 60rpx;

		.icon {
			margin-right: 20rpx;
		}
	}

	.swipe-action:last-child {
		border-bottom: none !important;
	}

	::v-deep.u-swipe-action-item__content {
		padding-right: 20rpx;
	}
</style>