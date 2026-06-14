<template>
	<view class="good_detail container">
		<view class="content" style="padding: 20rpx 0 0 0;">
			<view class="good_seller flex sb alic" style="margin-bottom: 20rpx;padding: 0 30rpx;" v-if="goodInfo">
				<view class="seller_info flex alic" @click="userToken? goUser():noLogin()">
					<u-image width="78rpx" height="78rpx" shape="circle"
						:src="goodInfo.avatar || '../../static/logo.png'"></u-image>
					<view class="flex-c" style="margin-left: 18rpx;">
						<text>{{goodInfo.userName||''}}</text>
						<view class="">
							<view v-if="goodInfo.createTime" style="font-size: 24rpx; color: #999;">
								{{goodInfo.createTime.substring(0, 16)}}
							</view>
							<!-- <view class="" style="border-right: solid 1rpx #dcdcdc;width: 1rpx;height: 30rpx;;"></view> -->
						</view>
					</view>
				</view>
				<view class="flex align-center">
					<v-button type="active" width="180rpx" height="60rpx" v-if="userId != goodInfo.userId"
						@click="userToken?callRouter():noLogin()">联系TA</v-button>
					<image src="/static/images/msg/gdh.png" mode="" style="width: 50rpx;height: 50rpx;margin-left: 10rpx;"
						@click="userToken?showPopupTs = true:noLogin()">
					</image>
				</view>
			</view>
			<view class="good_browser flex sb alic" style="padding: 0 30rpx;">
				<view class="good_seller flex sb alic">
					<view class="" style="color: #FF1B1B;font-weight: 700;"
						:style="{fontSize:goodInfo.goodPrice == '0'?'38rpx':'48rpx'}">
						<text style="font-size: 30rpx;"
							v-if="goodInfo.goodPrice">￥</text>{{goodInfo.goodPrice? goodInfo.goodPrice:'面议'}}
					</view>
				</view>
				<view class="" style="display: flex;justify-content: space-between;align-items: center;">
					<text style="padding-right: 8rpx;"
						v-if="goodInfo.isStock == 2&&goodInfo.outStock">{{goodInfo.outStock || '0'}}人已购</text>
					<view class="" style="border-right: solid 1rpx #dcdcdc;width: 1rpx;height: 30rpx;;"
						v-if="goodInfo.isStock == 2&&goodInfo.outStock"></view>
					<text style="padding-right: 8rpx;padding-left: 8rpx;">浏览{{goodInfo.browseCount || '0'}}</text>
					<view class="" style="border-right: solid 1rpx #dcdcdc;width: 1rpx;height: 30rpx;;"></view>
					<text style="padding-left: 8rpx;">{{goodInfo.needCount || '0'}}人想要</text>
				</view>
			</view>
			<view class="title" @click="showGz = true"
				style="display: flex;align-items: center;padding:15rpx 0rpx;background-color: rgb(247, 247, 247); width: calc(100% - 40rpx);margin: auto;border-radius: 12rpx;">
				<text style="font-size: 28rpx;font-weight: bold;padding-left: 20rpx;">交易须知</text>
				<view class="flex alic f24 c999" style="width: 80%;justify-content: space-between;">
					<view style="text-align: left;padding-left: 20rpx;">买前了解规则,保障你的交易权益</view>
					<u-icon name="arrow-right" size="12"></u-icon>
				</view>
			</view>
			<view class="good" style="padding: 0 30rpx;">
				<view class="desc" style="margin: 20rpx 0;padding: 0;">{{goodInfo.goodTitle||''}}</view>
			</view>
			<!-- 传承码信息 -->
			<view class="legacy-info" v-if="legacyCode"
				style="margin: 0 30rpx 20rpx 30rpx; background: linear-gradient(135deg, #A8E6CF, #2ECC71); border-radius: 16rpx; padding: 24rpx;"
				@click="routerUrlTab('/subpackage/legacy/storyDetail?code=' + legacyCode)">
				<view class="flex sb alic">
					<view class="flex alic">
						<u-icon name="clock" color="#fff" size="32rpx" style="margin-right: 12rpx;"></u-icon>
						<text class="f28 bold cfff">此物品有传承故事</text>
					</view>
					<view class="flex alic">
						<text class="f24 cfff" style="background: rgba(255,255,255,0.3); padding: 6rpx 16rpx; border-radius: 20rpx;">查看故事</text>
						<u-icon name="arrow-right" color="#fff" size="24rpx"></u-icon>
					</view>
				</view>
			</view>
			<!-- 分类typeId  品牌brandId 成色degreeId -->
			<view class="" style="padding: 30rpx 30rpx 10rpx 30rpx;display: flex;align-items: center;">
				<scroll-view class="bf scroll_tab" :scroll-x="true"
					style="width: 100%;margin-right: 10rpx;align-items: center;">
					<view class="" style="display: flex;white-space: nowrap;align-items: center;">
						<view class="text_center" style="text-align: left;">
							<view class="is-h7" style="color: #999999;font-size: 24rpx;padding-bottom: 20rpx;">分类</view>
							<view class="text-cut" style="color: #000000;font-size: 26rpx;">{{goodInfo.typeName||''}}
							</view>
						</view>
						<view class="" style="border-left: solid 1rpx #d8d8d8;width: 1rpx;height: 60rpx;margin: 0 30rpx;"></view>
						<view class="text_center" style="text-align: left;">
							<view class="is-h7" style="color: #999999;font-size: 24rpx;padding-bottom: 20rpx;">品牌</view>
							<view class="text-cut" style="color: #000000;font-size: 26rpx;">{{goodInfo.brandName||''}}
							</view>
						</view>
						<view class="" style="border-left: solid 1rpx #d8d8d8;width: 1rpx;height: 60rpx;margin: 0 30rpx;"
							v-if="goodInfo.degreeId"></view>
						<view class="text_center" style="text-align: left;" v-if="goodInfo.degreeId">
							<view class="is-h7" style="color: #999999;font-size: 24rpx;padding-bottom: 20rpx;">成色</view>
							<view style="color: #000000;font-size: 26rpx;">{{goodInfo.degreeName||''}}</view>
						</view>
						<view class="" style="border-left: solid 1rpx #d8d8d8;width: 1rpx;height: 60rpx;margin: 0 30rpx;"
							v-if="goodInfo.specifications"></view>
						<view class="speBox" style="display: flex;align-items: center;" v-for="item in goodInfo.specifications">
							<view class="text_center" style="text-align: left;" v-if="goodInfo.specifications">
								<view class="is-h7" style="color: #999999;font-size: 24rpx;padding-bottom: 20rpx;">
									{{item.attributeName}}
								</view>
								<view style="color: #000000;font-size: 26rpx;" v-for="detali in item.attributes">
									{{detali.attName||''}}
								</view>
							</view>
							<view class="speBox_" style="border-left: solid 1rpx #d8d8d8;width: 1rpx;height: 60rpx;margin: 0 30rpx;">
							</view>
						</view>
					</view>
				</scroll-view>
			</view>
			<view class="container_image">
				<!-- 当数组长度 <= 2 时，展示为大图或视频 -->
				<view v-if="goodInfo.imgVedioList&&goodInfo.imgVedioList.length <= 2" class="item-large-container">
					<view v-for="(item, index) in goodInfo.imgVedioList" :key="index" class="item-large">
						<image v-if="isImage(item)" :src="item" class="image-large" mode="aspectFill"
							@click="previewImage(index)" />
						<video v-else :src="item" class="video-large" controls :id="'myVideo'+index" @play="fullscreenclick(index)"
							@fullscreenchange="fullscreenchange($event,index)" @pause="pause($event,index)"></video>
					</view>
				</view>
				<!-- 当数组长度 > 2 时，第一张为大图或视频，剩余为小图或视频网格展示 -->
				<view v-else class="item-grid-container">
					<view class="item-large" v-if="goodInfo.imgVedioList">
						<image v-if="isImage(goodInfo.imgVedioList[0])" :src="goodInfo.imgVedioList[0]" class="image-large"
							mode="aspectFill" @click="previewImage(0)" />
						<video v-else :src="goodInfo.imgVedioList[0]" class="video-large" controls id="myVideo0"
							@play="fullscreenclick(0)" @fullscreenchange="fullscreenchange($event,0)"
							@pause="pause($event,0)"></video>
					</view>
					<view class="item-grid">
						<!-- 从第二张开始，展示为网格形式 -->
						<view v-for="(row, rowIndex) in itemRows" :key="rowIndex" class="item-row"
							:style="{'grid-template-columns': `repeat(${row.length}, ${100 /row.length}%)`}">
							<view v-for="(item, index) in row" :key="index" class="item-small">
								<image v-if="isImage(item)" :src="item" class="image-small" mode="aspectFill"
									@click="previewImage(rowIndex * 3 + index + 1)" />
								<video v-else :src="item" class="video-small" controls :id="'myVideo'+(rowIndex * 3 + index + 1)"
									@play="fullscreenclick(rowIndex * 3 + index + 1)"
									@fullscreenchange="fullscreenchange($event,rowIndex * 3 + index + 1)"
									@pause="pause($event,rowIndex * 3 + index + 1)"></video>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view class="comment_list">
			<view class="title" style="display: flex;justify-content: space-between;align-items: center;">
				留言（{{goodInfo.messageCount||'0'}}）<view class="flex alic f24 c999" v-if="commentList&&commentList.length>0"
					@click="navigate('/subpackage/recovery/recoverypjList?type=1&goodId='+goodId)">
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
									<view class="margin-left-sm" style="color: #666666;font-size: 24rpx;" v-if="userId == goodInfo.userId"
										@click="tapBtn(1,item.messageId,item.userId)">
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
									:src="option.avatar||'../../static/logo.png'" @click="selectBlackByUserIdTo(option.userId)"></u-image>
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
		</view>
		<view style="height: 150rpx;" v-if="commentList&&commentList.length>0"></view>
		<empty v-if="commentList&&commentList.length == 0" :content="emptyText" :height="emptyH" :top="emptyT"></empty>
		<view class="operater flex sb alic" v-if="userId != goodInfo.userId&&goodZhuangt == false">
			<view class="footer_tab">
				<view class="" @click="showsPopup">
					<image src="/static/comment.png" mode="" style="width: 38rpx;height: 36rpx;"></image>
					<view style="color: #333333;font-size: 26rpx;">留言</view>
				</view>
				<view class="" @click="updateFollow(1)" v-if="goodInfo.isFollowMe == 0 || goodInfo.isFollowMe == null">
					<image src="/static/star.png" mode="" style="width: 38rpx;height: 36rpx;"></image>
					<view style="color: #333333;font-size: 26rpx;">收藏</view>
				</view>
				<view class="" @click="updateFollow(1)" v-else>
					<image src="/static/star_.png" mode="" style="width: 38rpx;height: 36rpx;"></image>
					<view style="color: #333333;font-size: 26rpx;">收藏</view>
				</view>
				<view class="" @click="updateFollow(2)" v-if="goodInfo.isFollow == 0">
					<image src="/static/like.png" mode="" style="width: 38rpx;height: 36rpx;"></image>
					<view style="color: #333333;font-size: 26rpx;">想要</view>
				</view>
				<view class="" @click="updateFollow(2)" v-else>
					<image src="/static/like_.png" mode="" style="width: 38rpx;height: 36rpx;"></image>
					<view style="color: #333333;font-size: 26rpx;">想要</view>
				</view>
			</view>
			<v-button type="active" width="340rpx" height="80rpx" @click="ljgmBtn"
				v-if="goodInfo.goodPrice > 0">立即购买</v-button>
			<v-button type="active" width="340rpx" height="80rpx" v-else
				@click="userToken?callRouter():noLogin()">联系TA</v-button>
		</view>
		<view class="operater flex alic" v-else-if="userId != goodInfo.userId&&goodZhuangt == true"
			style="justify-content: flex-end;">
			<v-button type="inactive" width="340rpx" height="80rpx">已下架</v-button>
		</view>
		<view class="operater_placeholder" :style="[{ height: `${operaterHeight}px` }]"></view>
		<!-- 留言框 -->
		<u-popup :show="showPopup" mode="bottom" @close="close">
			<view class="fabBtn_">
				<view class="" style="width: 80%;margin: 50rpx auto;">
					<u--input placeholder="说点什么吧~" border="surround" v-model="commentText" @change="change"
						class="input"></u--input>
				</view>
				<view class="fabBtn" @click="saveGoodsMessage">发布</view>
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
		<!-- 投诉和黑名单弹框 -->
		<u-popup :show="showPopupTs" mode="bottom" @close="closeshowPopupTs" :round="10" :closeOnClickOverlay="true">
			<view class="transition" style="padding-top: 50rpx;margin-bottom: 20rpx;">
				<button open-type="share" class="" @click="userToken?share():noLogin() "
					style="color: #333;text-align: center;font-size: 36rpx;">
					<text>分享</text>
				</button>
			</view>
			<view class="transition" @click="addToBlacklist" v-if="selectBlackStatus==false">
				加入黑名单
			</view>
			<!-- -->
			<view class="transition" style="padding-top: 50rpx;" @click="deleteToBlacklist" v-if="selectBlackStatus==true">
				移除黑名单
			</view>
			<view class="transition" @click="navigate('/pages/message/complain?complaintId='+goodInfo.goodId+'&orderType=2')"
				style="color: #ff3f38;"> 投诉 </view>
			<view class="" style="color: #666666;font-size: 36rpx;text-align: center;padding-bottom: 30rpx;"
				@click="showPopupTs = false"> 取消</view>
		</u-popup>
		<!-- 分享链接弹框 -->
		<u-modal :show="showShareModal" :content="shareContent" :show-cancel-button="true" confirm-text="复制" title="分享链接"
			@confirm="shareConfirm" @cancel="quxiao"></u-modal>
		<!-- app分享链接 -->
		<u-modal :show="showApp" title="分享链接" class="uModal" :showCancelButton="true" confirmText="复制"
			@confirm="confirmCopy" @cancel="cancelCopy">
			<view class="slot-content" style="width: 100%;">
				<view class="" v-if="appName "
					style="background-color: #f5f5f5;margin: auto;color: #666666;padding: 30rpx;white-space: pre-wrap;word-break: break-all;word-wrap: break-word;border-radius: 30rpx;line-height: 40rpx;">
					【{{appName}}】{{encryptLink}}「快来捡漏【{{goodInfo.goodTitle}}】」复制下载App {{appUpload}}
					<image src="/static/images/fuzhi.png" mode="" style="width: 25rpx;height: 25rpx;margin-top: 12rpx;"
						@click="copyApp"></image>
				</view>
			</view>
		</u-modal>
		<!-- </view> -->
		<!-- 购买前规则 -->
		<u-popup :show="showGz" @close="closeshowGz" :round="10" :closeable="true">
			<view class="" style="text-align: center;font-weight: bold;padding: 20rpx 0;font-size: 38rpx;">交易须知</view>
			<view style="padding: 30rpx; 40rpx 30rpx 40rpx; overflow: scroll;height: 600rpx;">
				<view class="" style="padding-top: 0rpx;">
					{{gzText}}
				</view>
			</view>
		</u-popup>
		<u-popup :show="isShowTips" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请(获取相册储存)权限，便于您使用该功能用于保存商品图片
			</view>
		</u-popup>
	</view>
</template>

<script>
	import config from "../../common/config.js"
	export default {
		data() {
			return {
				showGz: false,
				shareInfo: {
					title: '',
					path: '',
					imageUrl: ''
				},
				showPopupTs: false,
				price: '',
				showShareModal: false,
				shareContent: '',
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
				emptyText: '暂无留言',
				emptyH: '65vh',
				emptyT: '60rpx',
				titleStyle: {
					fontSize: '28rpx',
					color: '#999'
				},
				operaterHeight: 0,
				commentList: [],
				type: 'text',
				border: 'false',
				goodInfo: {},
				page: 1,
				limit: 10,
				commitotal: 0,
				showPopup: false, //留言弹框
				commentText: '', //留言内容
				goodId: '',
				payWay: '',
				commentIndex: 0,
				userToken: uni.getStorageSync('token'),
				userId: uni.getStorageSync('userId'),
				selectBlackStatus: '',
				arr: [],
				invitationCode: uni.getStorageSync('invitation'),
				gzText: '',
				showApp: false,
				appTkl: '', //app开关是否口令分享
				encryptLink: '', //淘口令链接
				appUpload: '', //app下载链接
				appName: '', //app名称
				goodStatus: '', //goodStatus 1 通过分享弹框进入的商品
				goodZhuangt: false, //商品状态
				videoContext: '',
				isShowTips: false,
				commentId: '',
				hfshowPopup: false,
				commentTextHf: '', //回复内容
				byUserId: '',
				commentListIndex: 0,
				legacyCode: '' //传承码
			}
		},
		computed: {
			// 将剩余的项目分配到多行，每行最多 3 个项目
			itemRows() {
				const rows = [];
				let currentRow = [];
				let images = this.goodInfo.imgVedioList ? this.goodInfo.imgVedioList : ''
				for (let i = 1; i < images.length; i++) {
					currentRow.push(images[i]);
					if (currentRow.length === 3) {
						rows.push(currentRow);
						currentRow = [];
					}
				}
				if (currentRow.length) {
					rows.push(currentRow); // 如果最后一行不足 3 个项目，剩下的放在最后一行
				}
				return rows;
			}
		},
		onLoad(option) {
			// 分类typeId  品牌brandId 成色degreeId
			let that = this;
			if (option.goodStatus) {
				this.goodStatus = option.goodStatus
			}
			if (option.goodId) {
				this.goodId = option.goodId
				this.getGoodsById()
				this.getGoodsMessageList()
				this.$Request.getT('/app/common/type/521').then(res => { //信用分规则
					if (res.code == 0) {
						if (res.data && res.data.value) {
							this.gzText = res.data.value
						}
					}
				})
			}
			// app开关是否口令分享
			this.$Request.getT('/app/common/type/523').then(res => { //信用分规则
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.appTkl = res.data.value
						uni.setStorageSync('appTkl', res.data.value)
					}
				}
			})
			// app下载链接
			this.$Request.getT('/app/common/type/25').then(res => { //信用分规则
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.appUpload = res.data.value
					}
				}
			})
			// app名称
			this.$Request.getT('/app/common/type/524').then(res => { //信用分规则
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.appName = res.data.value
					}
				}
			})
			// 二维码
			// #ifdef MP-WEIXIN
			if (option.scene) {
				const scene = decodeURIComponent(option.scene);
				console.log('邀请码' + scene)
				// that.$queue.setData('invitationCode', scene.split(',')[1]);
				that.goodId = scene.split(',')[0]
				let invitCode = scene.split(',')[1]
				console.log('邀请码' + invitCode)
			}
			// #endif
			if (option.invitationCode) {
				// this.invitationCode = option.invitationCode
				uni.setStorageSync('invitationCode', option.invitationCode)
			}
			console.log(option, "option")
			// #ifndef MP-WEIXIN
			const pages = getCurrentPages()
			const currentPage = pages[pages.length - 1]
			const route = '/' + currentPage.route
			this.shareContent = config.SHAREPATH + route + '?goodId=' + this.goodId + '&invitationCode=' + uni.getStorageSync(
				'invitation')
			// #endif

		},
		onShow() {
			if (this.goodId) {
				this.getGoodsById()
				this.getGoodsMessageList()
			}
		},
		onReady() {
			// uni.createSelectorQuery().in(this).select('.operater').boundingClientRect(data => {
			// 	this.operaterHeight = data.height
			// }).exec()
		},
		onPullDownRefresh() {
			this.page = 1
			this.getGoodsMessageList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getGoodsMessageList()
			}
		},
		// 分享给朋友
		onShareAppMessage() {
			console.log(this.shareInfo, "shareInfo")
			return {
				title: this.shareInfo.title,
				path: '/subpackage/goodDetail/goodDetail?goodId=' + this.goodInfo.goodId +
					'&invitationCode=' + uni.getStorageSync('invitation'),
				imageUrl: this.shareInfo.imageUrl
			}
		},
		// 分享到朋友圈
		onShareTimeline() {
			return {
				title: this.shareInfo.title,
				path: '/subpackage/goodDetail/goodDetail?goodId=' + this.goodInfo.goodId +
					'&invitationCode=' + uni.getStorageSync('invitation'),
				imageUrl: this.shareInfo.imageUrl
			};
		},
		methods: {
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
			pause(e, index) {
				// this.videoContext.play();  播放
				this.videoContext = uni.createVideoContext('myVideo' + index);
				this.videoContext.pause(); //暂停
				console.log(e, "eeeeeeeeeee")
			},
			// 查看商品是否被买走
			checkGoods() {
				let data = {
					goodId: this.goodId
				}
				this.$Request.getT('/app/goods/selectByGoodId', data).then(res => {
					// 0下 1上
					console.log(res, "resresres")
					if (res.code == 0) {
						// if (res.data.isEnable == 0) {
						// 	uni.setClipboardData({
						// 		data: '', // 设置为空字符串以清除剪切板内容
						// 		showToast: false,
						// 		success: function() {
						// 			console.log('剪切板已清除');
						// 		}
						// 	});
						// 	uni.showToast({
						// 		title: '商品已经被买走了',
						// 		icon: 'none',
						// 		duration: 2000
						// 	})
						// 	if (this.goodStatus == 1) {
						// 		setTimeout(() => {
						// 			uni.navigateBack()
						// 		}, 2000)
						// 	}
						// 	this.goodZhuangt = true
						// }
					} else {
						this.goodZhuangt = true
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 2000
						})
						if (this.goodStatus == 1) {
							setTimeout(() => {
								uni.navigateBack()
							}, 2000)
						}
						uni.setClipboardData({
							data: '', // 设置为空字符串以清除剪切板内容
							showToast: false,
							success: function() {
								console.log('剪切板已清除');
							}
						});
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
			// 判断是否是图片
			isImage(url) {
				return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') || url
					.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith('.GIF') || url.endsWith(
						'.bmp');
			},
			closeshowGz() {
				this.showGz = false
			},
			previewImage(index) {
				// //预览图片
				let that = this;
				const urls = that.goodInfo.imgVedioList.filter(this.isImage);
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
									content: '您是否允许码兄申请(获取相册储存)权限，便于您使用该功能用于保存商品图片',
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
					current: urls[index], // 当前显示图片的http链接
					urls: urls, // 需要预览的图片http链接列表
				});
				// #endif
				// #ifndef APP
				uni.previewImage({
					current: urls[index], // 当前显示图片的http链接
					urls: urls, // 需要预览的图片http链接列表
				});
				// #endif

			},
			// 移除黑名单
			deleteToBlacklist(id) {
				uni.showLoading({
					title: '请稍后...'
				})
				let data = {
					userId: this.userId,
					byUserId: this.goodInfo.userId
				}
				this.$Request.postT('/app/user/deleteToBlacklist', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '移除成功',
								icon: 'none'
							})
							setTimeout(() => {
								this.selectBlackByUserId()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						this.showPopupTs = false
					})
			},
			// 去用户首页
			goUser() {
				if (this.selectBlackStatus == false) {
					uni.navigateTo({
						url: '/subpackage/dynamic/dynamic?userId=' + this.goodInfo.userId
					})
				} else if (this.selectBlackStatus == true) {
					uni.showToast({
						title: '您已被拉黑不能查看该用户主页',
						icon: 'none'
					})
				}
			},
			// 联系他
			callRouter() {
				if (this.selectBlackStatus == false) {
					uni.navigateTo({
						url: '/pages/message/chat?goodId=' + this.goodId + '&byNickName=' + this.goodInfo
							.userName +
							'&byUserId=' +
							this.goodInfo.userId
					})
				} else if (this.selectBlackStatus == true) {
					uni.showToast({
						title: '您已被拉黑不能与该用户的聊天',
						icon: 'none'
					})
				}
			},
			// 加入黑名单
			addToBlacklist() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					// userId: this.userId,
					blockUserId: this.goodInfo.userId
				}
				this.$Request.postT('/app/user/addToBlacklist', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '已加入黑名单',
								icon: 'none'
							})
							setTimeout(() => {
								this.selectBlackByUserId()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
						this.showPopupTs = false
					})
			},
			// 查看商品详情前,看是否被拉黑
			selectBlackByUserId() {
				let data = {
					byUserId: this.goodInfo.userId
				}
				this.$Request.getT('/app/user/selectBlackByUserId', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.selectBlackStatus = false
					} else {
						this.selectBlackStatus = true
					}
				})
			},
			// 立即购买
			ljgmBtn() {
				if (uni.getStorageSync('token')) {
					if (this.selectBlackStatus == false) {
						uni.navigateTo({
							url: '/subpackage/goodDetail/orderDet?goodId=' + this.goodInfo.goodId
						})
					} else if (this.selectBlackStatus == true) {
						uni.showToast({
							title: '您已被拉黑不能购买该用户的商品',
							icon: 'none'
						})
					}
				} else {
					this.noLogin()
				}
			},
			quxiao() {
				this.showShareModal = false
			},
			copyApp() {
				let that = this;
				uni.setClipboardData({
					data: that.appUpload,
					success() {
						uni.showToast({
							title: '复制成功',
							icon: 'successs'
						})
					}
				})
			},
			// app淘口令分享传值
			appShare() {
				if (this.appTkl == "是") {
					let data = {
						invitationCode: uni.getStorageSync('invitation'),
						shareLink: config.SHAREPATH + 'subpackage/goodDetail/goodDetail',
						goodId: this.goodId
					}
					this.$Request.postT('/app/sharingEncryption/addSharingEncryption', data).then(res => {
						if (res.code == 0) {
							this.encryptLink = res.data.encryptLink
							this.showApp = true
							this.showPopupTs = false
						}
					})
				} else {
					let downloadLink = this.appUpload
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
				}
			},
			share() {
				let that = this;
				// #ifdef H5
				this.showShareModal = true
				// this.appShare()
				// #endif
				// #ifdef APP-PLUS
				this.appShare()
				// #endif
			},
			cancelCopy() {
				this.showApp = false
			},
			// APP分享
			confirmCopy() {
				let shareContent = "【" + this.appName + "】" + this.encryptLink + "「 快来捡漏【" + this.goodInfo.goodTitle +
					"】」 复制下载App" + this.appUpload
				uni.setClipboardData({
					data: shareContent,
					success() {
						uni.showToast({
							title: '复制成功',
							icon: 'successs'
						})
					}
				})
				this.showApp = false
			},
			// H5分享弹框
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
				this.showPopupTs = false
				this.showShareModal = false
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
					messageId: this.commentId,
					goodId: this.goodId,
					messageContent: this.commentTextHf
				}
				this.$Request.postT('/app/goodsMessage/replyGoodsMessage', data).then(res => {
					if (res.code == 0) {
						this.hfshowPopup = false
						setTimeout(() => {
							this.page = 1
							this.getGoodsMessageList()
							this.getGoodsById()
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
			change(e) {
				console.log('change', e);
			},
			closeshowPopupTs() {
				this.showPopupTs = false
			},
			closes() {
				this.hfshowPopup = false
			},
			close() {
				this.showPopup = false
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
					// loginUserId: this.goodInfo.userId
				}
				this.$Request.getT('/app/goods/getGoodsById', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0 && res.data && res.data.data) {
							this.goodInfo = res.data.data
							let videoUrl = res.data.data.videos ? res.data.data.videos : ''
							let trendsImage = res.data.data.descImg ? res.data.data.descImg : ''
							let imgVedioList = []
							if (trendsImage && videoUrl) {
								imgVedioList = [...trendsImage.split(','), ...videoUrl.split(',')]
							} else if (trendsImage) {
								imgVedioList = [...trendsImage.split(',')]
							} else if (videoUrl) {
								imgVedioList = [...videoUrl.split(',')]
							}
							imgVedioList.map(item => {
								console.log(item.split('.').pop(), "split('.').pop()")
							})
							this.goodInfo.imgVedioList = imgVedioList
							this.price = this.goodInfo.goodPrice
							let userId = uni.getStorageSync('userId')
							if (userId) {
								this.selectBlackByUserId()
							}
							console.log(this.goodInfo.imgVedioList, "this.goodInfo.imgVedioList ")
							this.checkGoods()
							this.getLegacyCode()
							this.shareInfo.title = that.goodInfo.goodTitle
							// this.shareInfo.path = '/subpackage/goodDetail/goodDetail?goodId=' + that.goodInfo.goodId +
							// 	'&invitationCode=' + that.invitationCode

							this.shareInfo.imageUrl = that.goodInfo.coverImg
						} else {
							this.goodInfo = {}
							uni.showToast({
								title: res.msg || '商品信息加载失败',
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
					}).catch(() => {
					this.goodInfo = {}
				})
			},
			// 获取传承码信息
			getLegacyCode() {
				this.$Request.getT('/app/legacy/getCodeByGoodId?goodId=' + this.goodId).then(res => {
					if (res.code == 0 && res.data) {
						this.legacyCode = res.data.code || ''
					}
				})
			},
			// 跳转
			routerUrlTab(url) {
				uni.navigateTo({
					url: url
				})
			},
			// 获取商品留言
			getGoodsMessageList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					goodId: this.goodId, //this.goodId
					page: this.page,
					limit: 10
				}
				this.$Request.getT('/app/goodsMessage/getGoodsMessageList', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							if (res.data.records.length > 2) {
								this.commentList = res.data.records.slice(0, 2)
							} else {
								this.commentList = res.data.records
							}
							// this.commentList = res.data.records.slice(0, 2)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
					})
			},
			showsPopup(labelId) {
				if (uni.getStorageSync('token')) {
					this.showPopup = true
				} else {
					this.noLogin()
				}
			},
			noLogin() {
				let that = this;
				uni.showModal({
					title: '提示',
					content: '您还未登录,请先登录！',
					showCancel: false, // 是否显示取消按钮
					success: function(res) {
						if (res.confirm) {
							uni.navigateTo({
								url: '/pages/public/login?invitationCode=' + uni.getStorageSync(
									'invitationCode')
							})
						}
					}
				});
			},
			// 添加/修改商品留言
			saveGoodsMessage() {
				if (!this.commentText) {
					uni.showToast({
						title: '请输入留言内容',
						icon: 'none'
					})
					return
				}
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					userId: uni.getStorageSync('userId'),
					goodId: this.goodId, //this.goodId
					messageContent: this.commentText
				}
				this.$Request.postJson('/app/goodsMessage/saveGoodsMessage', data).then(res => {
					this.showPopup = false
					uni.hideLoading()
					if (res.code == 0) {
						setTimeout(() => {
							this.getGoodsMessageList()
							this.getGoodsById()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					this.commentText = ''
				})
			},
			// 删除商品留言
			deleteGoodsMessageById(messageId, title) {
				let that = this
				uni.showModal({
					title: '删除提示',
					content: title ? title : '确认删除本条评论吗？删除后本条评论以及回复内容都将删除！',
					success: function(res) {
						if (res.confirm) {
							let data = {
								messageId: messageId
							}
							console.log('用户点击确定');
							that.$Request.postT('/app/goodsMessage/deleteGoodsMessageById', data).then(res => {
								if (res.code == 0) {
									uni.showToast({
										title: '删除成功'
									})
									// that.$refs.item + commentIndex.forEach(item => item.closeHandler(true))

									setTimeout(() => {
										that.getGoodsMessageList()
										that.getGoodsById()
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
			// 收藏/想要商品
			updateFollow(classify) {
				if (uni.getStorageSync('token')) {
					let data = {
						byId: this.goodInfo.goodId,
						classify: classify //类型 1商品收藏 2商品想要 3关注用户
					}
					this.$Request.postT('/app/scFollow/updateFollow', data).then(res => {
						if (res.code == 0) {
							console.log(res, "32233333333333")
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
							setTimeout(() => {
								this.getGoodsById()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				} else {
					this.noLogin()
				}
			}
		}
	}
</script>

<style lang="scss" scoped>
	::v-deep uni-button {
		background-color: transparent;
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

	::v-deep button {
		background-color: transparent !important;
	}

	::v-deep.uni-video-control-button {
		width: 20rpx;
		height: 25rpx;
		margin-left: -26rpx;
	}

	::v-deep .uni-video-current-time {
		display: none !important;
	}

	::v-deep .uni-video-progress-container {
		display: none !important;
	}

	::v-deep .uni-video-fullscreen {
		margin-right: 20rpx;
	}

	::v-deep.uModal .u-popup__content {
		border-radius: 30rpx !important;
	}

	.speBox:last-child {
		.speBox_:last-child {
			border: none !important;
		}
	}

	.container_image {
		padding: 10px;
		border-radius: 10px;
		/* 添加圆角 */
		overflow: hidden;
		/* 确保内容不会溢出容器 */
	}

	.item-large-container {
		display: flex;
		flex-direction: column;
		gap: 1px;
		border-radius: 10px;
		/* 给大图或视频添加圆角 */
		overflow: hidden;
		/* 确保内容不会溢出容器 */
	}

	.item-large {
		width: 100%;
		height: 300px;
		position: relative;
		margin-bottom: 1px;
	}

	.image-large {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.video-large {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	.item-grid-container {
		display: flex;
		flex-direction: column;
		border-radius: 10px;
		/* 给大图或视频添加圆角 */
		overflow: hidden;
		/* 确保内容不会溢出容器 */
	}

	.item-grid {
		display: flex;
		flex-direction: column;
		gap: 1px;
		width: 99.5%;
	}

	.item-row {
		display: grid;
		gap: 1px;
	}

	.item-small {
		position: relative;
		height: 120px;
	}

	.image-small {
		width: 100%;
		height: 120px;
		object-fit: cover;
	}

	.video-small {
		width: 100%;
		height: 120px;
		object-fit: cover;
	}

	button::after {

		border: none;

	}

	::v-deep .u-swiper {
		height: 420rpx !important;
		// border-radius: 0 !important;
	}

	::v-deep .u-swiper__wrapper__item__wrapper__image {
		height: 100% !important;
		// border-radius: 0 !important;
	}

	::v-deep .u-swiper__wrapper__item__wrapper__video {
		height: 100% !important;
	}

	::v-deep .u-swiper__wrapper {
		height: 420rpx !important;
	}

	::v-deep.u-modal__content__text {
		overflow: hidden !important;
	}

	::v-deep.uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.transition {
		color: #333;
		text-align: center;
		font-size: 36rpx;
		margin-bottom: 50rpx;
		// font-weight: 600;
	}

	.card {
		background: #fff;
		border-radius: 16rpx;
		width: calc(100% - 64rpx);
		margin: 0 auto;
		margin-bottom: 12rpx;

		.title {
			color: #999;
			padding: 28rpx;
			padding-bottom: 0;
		}
	}

	::v-deep.u-radio-group {
		width: 100% !important;
		box-sizing: border-box;
		padding: 0 24rpx;

		.u-radio {
			padding: 40rpx 0;
			width: 100% !important;
			flex-direction: row-reverse;
		}

		.u-radio__label {
			flex: 1;
			position: relative;

		}
	}

	.popup_view {
		// background: #F5F5F5;
		padding-bottom: 12rpx;
		border-radius: 30rpx 30rpx 0 0;
		overflow: hidden;

		.header {
			padding: 48rpx;
			background: #fff;
			border-radius: 30rpx 30rpx 0 0;
			overflow: hidden;
			margin-bottom: 24rpx;
			font-size: 32rpx;
			font-weight: bold;
			text-align: center;
		}

		image {
			border-radius: 50%;
		}

		.pay_btn {
			width: 643rpx;
			height: 80rpx;
			border-radius: 40rpx;
			background: #D64046;
			color: #fff;
			margin: 0 auto;
		}
	}

	.card {
		background: #fff;
		border-radius: 16rpx;
		width: 710rpx;
		margin: 0 auto;
		margin-bottom: 12rpx;

		.title {
			color: #999;
			padding: 28rpx;
			padding-bottom: 0;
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

	::v-deep.u-swipe-action-item__content {
		padding-right: 20rpx;
	}

	.confirmBtn {
		width: calc(100% - 160rpx);
		background-color: #27AE60;
		padding: 20rpx 0;
		text-align: center;
		border-radius: 20rpx;
		margin: 50rpx auto;
	}

	.radioGroup {
		width: calc(100% - 120rpx);
		margin: auto;
	}

	.u-radio {
		margin-bottom: 50rpx !important;
	}

	.payTitle {
		font-size: 34rpx;
		text-align: center;
		padding: 20rpx 0;
		font-weight: 700;
	}

	.popupTitle {
		font-size: 34rpx;
		font-weight: 700;
		text-align: center;
		padding: 40rpx 0;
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
		line-height: 74rpx;
		height: 74rpx;
	}

	.input {}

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
		padding-left: 50rpx;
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
		// padding-bottom: 150rpx;

		&>view {
			// background: #fff;
		}

		.content {
			padding: 20rpx 32rpx;

			background: #fff;

			.good {
				.desc {
					padding-top: 22rpx;
					font-size: 32rpx;
				}
			}

			.good_browser {
				font-size: 26rpx;
				color: #999;
				margin: 10rpx 0;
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

		::v-deep .page-box {
			// margin-bottom: 150rpx;
		}

		.comment_list {
			padding: 33rpx 40rpx;
			padding-bottom: 0;
			background: #fff;
			// position: relative;
			margin-top: 20rpx;

			.title {
				font-size: 28rpx;
				font-weight: bold;
			}

			.list {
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
	}
</style>