<template>
	<view class="good_detail">
		<view class="good_detail container">
			<view class="content" style="padding: 20rpx 0;">
				<view class="good_seller flex sb alic" style="padding: 0rpx 30rpx 30rpx 30rpx;">
					<view class="seller_info flex">
						<u-image width="78rpx" height="78rpx" shape="circle" :src="trendsInfo.avatar||'../../static/logo.png'"
							mode="aspectFill" @click="selectBlackByUserIdTo(trendsInfo.userId)"></u-image>
						<view class="flex-c" style="margin-left: 18rpx;justify-content: center;margin-top: 10rpx;">
							<text>{{trendsInfo.userName}}</text>
							<text>{{trendsInfo.createTime}}</text>
						</view>
					</view>
				</view>
				<view class="good">
					<u-swiper :list="trendsInfo.imgVedioList" @click="previewImage" circular :indicator="true"></u-swiper>
					<view class="desc" style="padding: 20rpx 30rpx 0 30rpx;" :autoplay="false">{{trendsInfo.trendsContent}}</view>
				</view>
				<view class="good_browser flex sb" style="padding: 0 30rpx;">
					<text>浏览{{trendsInfo.browseCount || '0'}}</text>
					<!-- <text>{{trendsInfo.wantCount || '0'}}人想要</text> -->
				</view>
				<view class=""
					style="width: calc(100% - 50rpx);margin: auto;margin-top: 20rpx;background-color: #f7f7f7;padding: 20rpx;border-radius: 20rpx;"
					v-if="goodInfo&&goodInfo.goodTitle"
					@click="navigate('/subpackage/goodDetail/goodDetail?goodId='+goodInfo.goodId)">
					<view class="good_info flex alic">
						<view style="width: 90rpx;height: 90rpx;">
							<image :src="goodInfo.coverImg" style="border-radius: 12rpx;width: 100%;height: 100%;"
								v-if="goodInfo.coverImg" mode="aspectFill">
							</image>
							<image src="/static/images/sp.png" mode="aspectFill"
								style="border-radius: 12rpx;width: 100%;height: 100%;" v-else>
							</image>
						</view>
						<view class="flex-c sb ml24" style="height: 100%;margin-top: -10rpx;width:calc(100% - 110rpx);">
							<u-cell-group :border="false">
								<u-cell :border="false">
									<text slot="title" class="f30 c333 bold text-cut"
										style="margin-bottom: 10rpx;">{{goodInfo.goodTitle}}</text>
								</u-cell>
							</u-cell-group>
							<view class="price f32 bold" style="color: red;"
								:style="{fontSize:goodInfo.goodPrice == '0'?'30rpx':'32rpx'}"><text
									v-if="goodInfo.goodPrice">￥</text>{{ goodInfo.goodPrice?goodInfo.goodPrice:'面议'}}</view>
						</view>
					</view>
				</view>
			</view>
			<view class="comment_list mt24">
				<view class="title" style="display: flex;justify-content: space-between;align-items: center;">
					全部评论（{{trendsInfo.commentsCount||'0'}}）<view class="flex alic f24 c999" v-if="trendsInfo.commentsCount > 0"
						@click="navigate('/subpackage/recovery/recoverypjList?type=2&trendsId='+trendsInfo.trendsId+'&trendsUserId='+trendsInfo.userId)">
						<text>查看更多</text>
						<u-icon name="arrow-right" size="12"></u-icon>
					</view>
				</view>
				<view class="list">
					<template v-for="(item, index) in commentList">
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
			<empty v-if="trendsInfo.commentsCount == 0" :content="emptyText" :height="emptyH" :top="emptyT"></empty>
		</view>
		<view class="operater flex sb alic">
			<view class="commentText" @click="showLYB">说点什么吧~</view>
			<view class="footer_tab  alic">
				<view class=" alic" @click="updateFollow(4)">
					<!-- isCollect是否收藏 -->
					<image src="/static/star.png" mode="" style="width: 47rpx;height: 45rpx;" v-if="trendsInfo.isCollect == 0">
					</image>
					<image src="/static/star_.png" mode="" style="width: 47rpx;height: 45rpx;" v-else></image>
					<view style="color: #333333;font-size: 26rpx;text-align: center;">
						{{trendsInfo.collectCount || '0'}}
					</view>
				</view>
				<view class=" alic" @click="showPopup = true">
					<image src="/static/d_comment.png" mode="" style="width: 42rpx;height: 42rpx;margin-top: 7rpx;"></image>
					<view style="color: #333333;font-size: 26rpx;text-align: center;padding-bottom: 2rpx;">
						{{trendsInfo.commentsCount || '0'}}
					</view>
				</view>
				<view class=" alic" @click="updateFollow(2)">
					<image src="/static/like.png" mode="" style="width: 47rpx;height: 45rpx;" v-if="trendsInfo.isLike == 0">
					</image>
					<image src="/static/like_.png" mode="" style="width: 47rpx;height: 50rpx;" v-else></image>
					<view style="color: #333333;font-size: 26rpx;text-align: center;">{{trendsInfo.likeCount || '0'}}</view>
				</view>
				<button open-type="share" class="courseInfo_content_top_right" @click="share"
					style="margin:0;background-color:transparent;line-height: 35rpx;padding: 0;">
					<image src="/static/share.png" mode="" style="width: 49rpx;height: 47rpx;"></image>
					<view class="" style="font-size: 24rpx;">分享</view>
				</button>
			</view>
		</view>
		<!-- 留言框 -->
		<u-popup :show="showPopup" mode="bottom" @close="close">
			<view class="fabBtn_">
				<view class="" style="width: 80%;margin: 50rpx auto;">
					<u--input placeholder="说点儿什么吧~" border="surround" v-model="commentText" @change="change"
						class="input"></u--input>
				</view>
				<view class="fabBtn" @click="saveTrendsComment">发布</view>
			</view>
		</u-popup>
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
		<!-- 分享链接弹框 -->
		<u-modal :show="showShareModal" :content="shareContent" :show-cancel-button="true" confirm-text="复制" title="分享链接"
			@confirm="shareConfirm" @cancel="quxiao"></u-modal>
		<u-popup :show="isShowTips" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请(获取相册储存)权限，便于您使用该功能用于保存动态图片
			</view>
		</u-popup>
	</view>
</template>


<script>
	// import Operater from './components/Operater.vue'
	import config from "../../common/config.js"
	export default {
		components: {
			// Operater
		},
		data() {
			return {
				showShareModal: false,
				shareContent: '',
				emptyText: '暂无留言',
				emptyH: '45vh',
				emptyT: '60rpx',
				options1: [{
					text: '删除',
					style: {
						backgroundColor: '#f56c6c'
					}
				}, {
					text: '回复',
					style: {
						backgroundColor: '#1ABC9C'
					}
				}],
				options: [{
					text: '删除',
					style: {
						backgroundColor: '#f56c6c'
					}
				}],
				userId: uni.getStorageSync('userId'),
				emptyText: '暂无留言',
				emptyT: '45rpx',
				trendsId: '', //动态ID
				trendsInfo: {},
				goodInfo: {},
				titleStyle: {
					fontSize: '28rpx',
					color: '#999'
				},
				showPopup: false, //留言弹框
				commentText: '', //留言内容
				commentList: [],
				page: 1,
				limit: 10,
				commitotal: 0,
				commentId: '',
				commentIndex: -1,
				isShowTips: false,
				commentId: '',
				hfshowPopup: false,
				commentTextHf: '', //回复内容
				byUserId: '',
				commentListIndex: 0
			}
		},
		onLoad(option) {
			if (option.trendsId) {
				this.trendsId = option.trendsId
			}
			// #ifndef MP-WEIXIN
			this.shareContent = config.SHAREPATH + this.$route.fullPath
			// #endif
		},
		onShow() {
			this.getTrendsInfo()
		},
		onPullDownRefresh() {
			this.page = 1
			this.getCommentList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getCommentList()
			}
		},
		methods: {
			closes() {
				this.hfshowPopup = false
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
			// 播放视频自动大屏
			fullscreenclick(index) {
				this.videoContext = uni.createVideoContext('myVideo' + index);
				this.videoContext.requestFullScreen();
				console.log(this.videoContext, 'ssssssaaa')
			},
			fullscreenchange(e, index) {
				if (e.detail.fullScreen == false) {
					this.videoContext = uni.createVideoContext('myVideo' + index);
					this.videoContext.pause(); //暂停
				}
			},
			showLYB() {
				this.commentId = '';
				this.showPopup = true
			},
			pause(e, index) {
				// this.videoContext.play();  播放
				this.videoContext = uni.createVideoContext('myVideo' + index);
				this.videoContext.pause(); //暂停
				console.log(e, "eeeeeeeeeee")
			},
			previewImage(index) {
				let image = this.trendsInfo.imgVedioList[index]
				let that = this;
				if (image) {
					let imageGs = image.endsWith('.jpg') || image.endsWith('.jpeg') || image.endsWith('.png') || image.endsWith(
						'.gif') || image.endsWith('.JPG') || image.endsWith('.JPEG') || image.endsWith('.PNG') || image.endsWith(
						'.GIF')
					if (imageGs == true) {
						const urls = this.trendsInfo.imgVedioList.filter(this.isImage);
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
								that.isShowTips = true
								plus.android.requestPermissions(['android.permission.READ_EXTERNAL_STORAGE'], (
									success) => {
									if (success.deniedAlways && success.deniedAlways.length > 0) {
										that.isShowTips = true
										uni.showModal({
											title: '获取您的储存信息',
											content: '您是否允许码兄申请(获取相册储存)权限，便于您使用该功能用于保存动态图片',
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
						uni.previewImage({
							current: urls[index],
							urls: urls
						});
						// #endif
						//预览图片
						// #ifndef APP
						uni.previewImage({
							current: urls[index],
							urls: urls
						});
						// #endif
					}
				}
			},
			isImage(url) {
				return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') ||
					url.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith(
						'.GIF');
			},
			// 获取商品详情
			getGoodsById() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					goodId: this.trendsInfo.goodId, //this.goodId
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
			quxiao() {
				this.showShareModal = false
			},
			// 分享给朋友
			setShareAppMessage(shareInfo) {
				return function() {
					return {
						title: shareInfo.title,
						path: shareInfo.path,
						imageUrl: shareInfo.imageUrl
					};
				};
			},
			// 分享到朋友圈
			setShareTimeline(shareInfo) {
				return function() {
					return {
						title: shareInfo.title,
						path: shareInfo.path,
						imageUrl: shareInfo.imageUrl
					};
				};
			},
			share() {
				let that = this;
				// #ifdef H5
				this.showShareModal = true
				// #endif
				// #ifdef APP-PLUS
				let downloadLink = config.APIHOST + '/pages/public/appEq'
				uni.showModal({
					title: '分享链接',
					content: downloadLink,
					confirmText: '复制',
					success: function(res) {
						if (res.confirm) {
							uni.setClipboardData({
								data: downloadLink,
								success() {
									uni.showToast({
										title: '复制成功',
										icon: 'successs'
									})
								}
							})
							console.log('用户点击确定');
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});
				// #endif
			},
			// 分享弹框
			shareConfirm() {
				let shareContent = this.shareContent
				uni.setClipboardData({
					data: shareContent,
					success() {
						uni.showToast({
							title: '复制成功',
							icon: 'successs'
						})
					}
				})
			},
			tapBtn(indes, commentId, userId, index) {
				this.commentIndex = indes
				this.byUserId = userId
				this.commentListIndex = index
				if (this.commentIndex == 0) {
					this.deleteTrends(commentId)
				} else if (this.commentIndex == 1) {

					this.hfshowPopup = true
					this.commentId = commentId
				} else if (this.commentIndex == 2) {
					this.deleteTrends(commentId, '确认删除本条评论吗？')
				}
				console.log(this.commentListIndex, "commentListIndex")
				// console.log('eeeeeeeee', e)
			},
			// 回复留言
			hfMessage() {
				let data = {
					byUserId: this.byUserId,
					commentId: this.commentId,
					trendsId: this.trendsId,
					commentContent: this.commentTextHf
				}
				this.$Request.postT('/app/trendsComment/replyTrendsComment ', data).then(res => {
					if (res.code == 0) {
						this.hfshowPopup = false
						setTimeout(() => {
							this.page = 1
							this.getCommentList()
							this.getTrendsInfo()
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
			close() {
				this.showPopup = false
				console.log('qqqqqqqqqq')
			},
			change(e) {
				console.log('change', e);
			},
			// 获取动态详情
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
						let videoUrl = res.data.videoUrl ? res.data.videoUrl : ''
						let trendsImage = res.data.trendsImage ? res.data.trendsImage : ''
						let imgVedioList = []
						if (trendsImage && videoUrl) {
							imgVedioList = [...trendsImage.split(','), ...videoUrl.split(',')]
						} else if (trendsImage) {
							imgVedioList = [...trendsImage.split(',')]
						} else if (videoUrl) {
							imgVedioList = [...videoUrl.split(',')]
						}
						this.trendsInfo.imgVedioList = imgVedioList
						console.log(this.trendsInfo.imgVedioList, 'this.trendsInfo.imgVedioList')
						if (res.data.goodId) {
							this.getGoodsById()
						}
						this.getCommentList()
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 获取评论列表
			getCommentList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					page: this.page,
					limit: 10,
					trendsId: this.trendsId,
					byUserId: this.trendsInfo.userId
				}
				this.$Request.getT('/app/trendsComment/getCommentList', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							if (res.data.records.length > 2) {
								this.commentList = res.data.records.slice(0, 2)
							} else {
								this.commentList = res.data.records
							}
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			// 添加/修改动态留言
			saveTrendsComment() {
				if (!this.commentText) {
					uni.showToast({
						title: '请输入评论内容',
						icon: 'none'
					})
					return
				}
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					trendsId: this.trendsId,
					commentContent: this.commentText,
					byUserId: this.trendsInfo.userId
				}
				this.page = 1
				if (this.commentId) {
					data.commentId = this.commentId
				}
				this.$Request.postT('/app/trendsComment/saveTrendsComment', data).then(res => {
					this.showPopup = false
					uni.hideLoading()
					if (res.code == 0) {
						setTimeout(() => {
							this.getTrendsInfo()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					this.commentIndex = -1;
					this.commentText = ''
				})
			},
			// 删除动态留言
			deleteTrends(commentId, title) {
				let that = this
				uni.showModal({
					title: '',
					content: title ? title : '确认删除本条评论吗？删除后本条评论以及回复内容都将删除！',
					success: function(res) {
						if (res.confirm) {
							let data = {
								commentId: commentId
							}
							console.log('用户点击确定');
							that.$Request.postT('/app/trendsComment/deleteTrendsComment', data).then(res => {
								that.commentIndex = -1; //操作完成右侧滑动按钮复位
								if (res.code == 0) {
									uni.showToast({
										title: '删除成功'
									})
									setTimeout(() => {
										that.getTrendsInfo();
										that.getCommentList()
									}, 1000)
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
			// 点赞
			updateFollow(classify) {
				let url;
				let data = {}
				if (classify == 4) {
					url = '/app/scFollow/updateFollow'
					data.byId = this.trendsId
					data.classify = classify //类型 1商品收藏  3关注用户
				} else {
					url = '/app/trendsLike/saveTrendsLike'
					data.trendsId = this.trendsId
				}
				this.$Request.postT(url, data).then(res => {
					if (res.code == 0) {
						console.log(res, "32233333333333")
						// uni.showToast({
						// 	title: classify == 4 ? res.msg : '动态喜欢成功',
						// 	icon: 'none'
						// })
						setTimeout(() => {
							this.getTrendsInfo()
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
	button::after {

		border: none;

	}

	/deep/ .u-cell__body__content {
		width: 100% !important;
	}

	/deep/ .u-cell__title {
		width: 100% !important;
	}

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

	::v-deep .page-box {
		margin-bottom: 10rpx;
	}

	::v-deep .u-swiper {
		height: 600rpx !important;
		border-radius: 0 !important;
	}

	::v-deep .u-swiper__wrapper__item__wrapper__image {
		height: 100% !important;
		border-radius: 0 !important;
	}

	::v-deep .u-swiper__wrapper__item__wrapper__video {
		height: 100% !important;
	}

	::v-deep .u-swiper__wrapper {
		height: 600rpx !important;
	}

	::v-deep .u-modal__content__text {
		overflow: hidden !important;
	}

	::v-deep .uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.commentText {
		background-color: #F5F5F5;
		border-radius: 33rpx;
		padding: 20rpx 0 20rpx 26rpx;
		width: 50%;
		color: #666666;
		font-size: 26rpx;
	}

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
		line-height: 80rpx;
		height: 80rpx;
	}

	.input {
		// width: calc(100% - 180rpx);
		// margin: 50rpx auto;
	}

	.footer_tab {
		display: flex;
		justify-content: space-between;
		width: 42%;
		text-align: center;
	}

	.operater {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		padding: 27rpx 0;
		padding-left: 36rpx;
		padding-right: 36rpx;
		background: #fff;
		z-index: 99;

		.grid_3 {
			// @include grid-layout(3, 62rpx);
			display: grid;
			grid-template-columns: repeat(3, 1fr);
			grid-column-gap: 62rpx;
			grid-row-gap: 0rpx;
			// grid-layout($col, $colGap, $rowGap: 0rpx)
			// @include grid-layout(3, 40rpx, 40rpx);
		}

		.btn_buy {
			width: 339rpx;
			height: 70rpx;
			background: yellow;
			border-radius: 35rpx;
			font-size: 26rpx;
			margin-left: 54rpx;

			&:active {
				filter: brightness(.8);
			}
		}
	}

	.container {
		// min-height: 100vh;
		// background-color: #F5F7FF;
		padding-bottom: 140rpx;

		&>view {
			// background: #fff;
		}

		.content {
			padding: 20rpx 32rpx;
			// margin-bottom: 24rpx;
			background: #fff;

			.good {
				.desc {
					padding-top: 22rpx;
					font-size: 32rpx;
				}
			}

			.good_browser {
				font-size: 24rpx;
				color: #999;
				margin: 20rpx 0;
			}

			.seller_info {
				text {
					&:first-child {
						font-size: 28rpx;
					}

					&:last-child {
						font-size: 24rpx;
						color: #999;
					}
				}
			}
		}

		.comment_list {
			padding: 33rpx 40rpx;
			padding-bottom: 0;
			background: #fff;
			margin-top: 20rpx;

			.title {
				font-size: 28rpx;
				font-weight: bold;
			}

			.list {
				::v-deep .u-cell-group {
					.u-line {
						background: #f5f5f5 !important;
					}

					.u-cell__body {
						padding: 0 !important;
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

	.swipe-action_ {
		display: flex;
		align-items: center;
		padding: 34rpx 0;

		.icon {
			margin-right: 20rpx;
		}
	}

	::v-deep .u-swipe-action-item__content {
		padding-right: 20rpx;
	}

	::v-deep .u-cell__body {
		padding: 0 !important;
	}
</style>