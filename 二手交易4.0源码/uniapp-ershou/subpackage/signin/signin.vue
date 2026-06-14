<template>
	<view class="signin container">
		<v-navbar back-text="签到中心" bg-color="transparent"></v-navbar>
		<view class="flex alic">
			<text>我的金币</text>
			<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/d30db1f71e67f46944698b35bd462117.png"
				style="width: 52rpx;height: 40rpx;" mode="scaleToFill" />
		</view>
		<view style="position: relative;">
			<view style="position: relative;z-index: 1;">
				<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/fe99f6543a68147d7c5756f377a4c8cb.png"
					style="width: 240rpx;height: 156rpx;position: absolute;right: 30rpx;top: 15rpx;" mode="scaleToFill" />
				<view class=" mb42" @click="navigate('/subpackage/signin/gold_detail')">
					<text class="f66 bold"
						style="color:#282829;text-shadow: 0rpx 6rpx 24rpx rgba(255,237,0,0.41);margin-right: 10rpx;">{{userDataInfo.goldCount || '0'}}</text>
					<text class="f28 c333">明细</text>
				</view>
				<view style="position: relative;">
					<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/2ed2e6a05334b5adca29bff321989b9e.png"
						style="position: absolute;width: 100%;height: 100%;z-index: 0;" mode="scaleToFill" />
					<view class="signin_card pt36 pr24 pl24 pb36 flex-c sb" style="position: relative;z-index: 1;">
						<text class="f34 bold mb45">已连续签到 <text class="f34" style="color:#FE6B02;" v-if="signinList&&signinList[0]">
								{{lxqdDate}} </text> 天</text>
						<view class="flex sb alic">
							<view class="day_item flex-c alic" v-for="(item, index) in signinList" :key="index" @click="signin(item)">
								<view class="day_pic flex-c alic se mb15"
									:style="{border:gettime==item.checkInDate?'#2ECC71 solid 1rpx':'none',background:gettime==item.checkInDate?'#FFFAD4':'none'}">
									<text class="nowrap f28 bold">{{ item.goldCoins||'0' }}</text>

									<image style="width: 48rpx;height: 48rpx;" v-if="item.signStatus&&item.signStatus ==  1"
										src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/aec5a8d3f5d6d1ee84f0a8348b0c9538.png"
										mode="scaleToFill" />
									<image style="width: 48rpx;height: 48rpx;" v-else
										src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/a83a58ed4a7b4d38be01ea752ede02ec.png"
										mode="scaleToFill" />
								</view>
								<text class="date nowrap f28" style="font-size: 26rpx;"
									:style="{color:item.signStatus&&item.signStatus ==  1?'#999999':'#333333'}">{{ item.signStatus&&item.signStatus ==  1?'已签':(gettime==item.checkInDate?'签到':item.date) }}</text>
								<!-- <text class="date nowrap f28"
									:style="{color:item.signStatus&&item.signStatus ==  1?'#999999':'#333333' }">{{ item.date }}</text> -->
								<text></text>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view class="grid_2 mt24 mb24" style="display: flex;justify-content: space-between;">
			<view style="height: 126rpx;width: 49%;">
				<u-image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/d4540d22193ed5a4c2fd6a1fea2c48c8.png"
					width="100%" height="126rpx"></u-image>
			</view>
			<view style="height: 126rpx;width:49%;">
				<u-image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/2b61537ef2264f56dff59be6ab36674a.png"
					width="100%" height="126rpx"></u-image>
			</view>
		</view>

		<view class="" style="width:100%;margin: auto;border-radius: 24rpx;background-color: #fff;padding-bottom: 20rpx;">
			<view class="header">每日任务</view>
			<view class="flex sb" v-for="(item, index) in taskList" :key="index"
				style="width: calc(100% - 60rpx);margin: auto;margin-bottom: 40rpx;">
				<view class="flex">
					<u-image :src="item.taskImg" width="71rpx" height="71rpx" shape="circle"></u-image>
					<view class="" style="margin-left: 20rpx;">
						<text class="f28 c333 bold">{{ item.tasksName }}</text>
						<view class="flex alic">
							<view class="mr7" style="width: 26rpx;height: 26rpx;">
								<u-image
									src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/f6fbf3ea413346c6fb40c597bc9776bd.png"
									width="26rpx" height="26rpx"></u-image>
							</view>
							<text>+{{ item.species }}</text>
						</view>
					</view>
				</view>
				<view class="">
					<view class="" style="width: 140rpx;height: 60rpx;" v-if="item.oneMission == 1"
						:class="{inactive:item.complete == true,active:item.complete == false}"
						@click="item.complete == true?'':routerPage($event,item)">{{item.complete==false?'去完成':'已完成'}}</view>
					<view class="active" style="width: 140rpx;height: 60rpx;" v-else @click="routerPage($event,item)">去完成
					</view>
				</view>
			</view>
		</view>

		<!-- <v-card title="每日任务" :header-border="false">
			<u-cell-group :border="false">
				<u-cell :border="false" v-for="(item, index) in taskList" :key="index">
					<view slot="icon" style="width: 71rpx;height: 71rpx;">
						<u-image :src="item.taskImg" width="71rpx" height="71rpx" shape="circle"></u-image>
					</view>
					<text slot="title" class="f28 c333 bold">{{ item.tasksName }}</text>
					<view slot="label" class="flex alic">
						<view class="mr7" style="width: 26rpx;height: 26rpx;">
							<u-image
								src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/f6fbf3ea413346c6fb40c597bc9776bd.png"
								width="26rpx" height="26rpx"></u-image>
						</view>
						<text>+{{ item.species }}</text>
					</view>
					oneMission是否一次性任务 0否 1是
					<v-button widht="140rpx" height="60rpx" :type="item.complete == true?'inactive':'active'"
						v-if="item.oneMission == 1"
						@click="item.complete == true?'':routerPage($event,item)">{{item.complete==false?'去完成':'已完成'}}
					</v-button>
					<v-button widht="140rpx" height="60rpx" type="active" v-else @click="routerPage($event,item)">去完成
					</v-button>
				</u-cell>
			</u-cell-group>
		</v-card> -->
	</view>
</template>


<script>
	import icons from './importIcon'

	export default {
		data() {
			return {
				icons: Object.freeze(icons),
				signinList: [],
				taskList: [],
				page: 1,
				commitotal: 0,
				goldCount: uni.getStorageSync('goldCount'),
				userDataInfo: {},
				lxqdDate: '0',
				yhList: [],
				gettime: '' //当天的日期
			}
		},
		onLoad() {
			this.getTbUserTaskList()
			this.getSignInRewards()
			this.getDataInfo()
			this.getCurrentTime()
		},
		onPullDownRefresh() {
			this.page = 1
			this.getTbUserTaskList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getTbUserTaskList()
			}
		},
		methods: {
			getCurrentTime() {
				let yy = new Date().getFullYear();
				let mm = new Date().getMonth() + 1;
				let dd = new Date().getDate() < 10 ? '0' + new Date().getDate() : new Date().getDate();
				let hh = new Date().getHours() < 10 ? '0' + new Date().getHours() : new Date().getHours();
				let mf = new Date().getMinutes() < 10 ? '0' + new Date().getMinutes() : new Date().getMinutes();
				let ss = new Date().getSeconds() < 10 ? '0' + new Date().getSeconds() : new Date().getSeconds();
				this.gettime = yy + '-' + mm + '-' + dd;
				console.log(this.gettime, "gettimegettime")
			},
			// 用户点击签到
			signin(item) {
				this.$Request.postT('/app/tbSignIn/signin', {
					checkInDate: item.checkInDate,
					taskId: uni.getStorageSync('taskid')
				}).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: '签到成功！',
							icon: 'none'
						})
						setTimeout(() => {
							this.getDataInfo()
							this.getSignInRewards()
							uni.removeStorageSync('taskid')
						}, 1000)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 获取日期
			getFutureDatesArray(daysCount) {
				var datesArray = [];
				for (var i = 0; i < daysCount; i++) {
					var currentDate = new Date();
					var futureDate = new Date(currentDate.getTime() + i * 24 * 60 * 60 * 1000);
					var month = futureDate.getMonth() + 1; // 月份从0开始，所以要+1
					var day = futureDate.getDate();
					month = (month < 10 ? '0' : '') + month;
					day = (day < 10 ? '0' : '') + day;
					datesArray.push(month + '/' + day);
				}
				return datesArray;
			},
			// 获取日期格式
			getFutureDatesArrays(daysCount) {
				var datesArray = [];
				var currentDate = new Date();
				for (var i = 0; i < 7; i++) {
					var futureDate = new Date(currentDate.getTime() + i * 24 * 60 * 60 * 1000);
					var formattedDate = [
						futureDate.getFullYear(),
						('0' + (futureDate.getMonth() + 1)).slice(-2),
						('0' + futureDate.getDate()).slice(-2)
					].join('-');
					datesArray.push(formattedDate);

				}
				return datesArray;
			},
			// 获取用户签到日期
			// getSigninList() {
			// 	let data = {
			// 		userId: uni.getStorageSync('userId')
			// 	}
			// 	uni.showLoading({
			// 		title: '加载中...'
			// 	})
			// 	this.$Request.postT('/app/tbSignIn/getSigninList', data).then(res => {
			// 		if (res.code == 0) {
			// 			res.data.map(item => {
			// 				var month = item.date.substring(5, 7);
			// 				var day = item.date.substring(8, 10);
			// 				item.date = month + '/' + day
			// 				this.signinList.map(items => {
			// 					if (items.date.toString() == item.date.toString()) {
			// 						console.log(items.date, "items")
			// 						console.log(item.date, "item")
			// 						this.$nextTick(() => {
			// 							items.signStatus = item.signStatus
			// 						})
			// 						console.log(item.signStatus, "item.signStatus")
			// 					}
			// 				})
			// 			})
			// 			console.log(this.signinList, "this.signinListthis.signinList")
			// 		} else {
			// 			uni.showToast({
			// 				title: res.msg,
			// 				icon: 'none'
			// 			})
			// 		}
			// 		uni.hideLoading()
			// 	})
			// },
			formatLocalDate(date) {
				return (
					date.getFullYear() + '-' +
					(date.getMonth() + 1).toString().padStart(2, '0') + '-' +
					date.getDate().toString().padStart(2, '0')
				);
			},
			getSignInRewards() {
				uni.showLoading({
					title: '加载中...'
				})
				let signinList = []
				let sevenDaysArray = []
				this.$Request.getT('/app/tbSignIn/getSignInRewards').then(res => {
					if (res.code == 0) {
						if (res.data) {
							let DaysArray = this.getFutureDatesArray(7);
							let dateArray = this.getFutureDatesArrays(7);
							DaysArray.map((item, index) => {
								dateArray.map((items, indexs) => {
									if (indexs == index) {
										sevenDaysArray.push({
											date: item,
											checkInDate: items
										})
									}
								})
							})
						}
						res.data.map((item, index) => {
							sevenDaysArray.map((date, indexs) => {
								if (index == indexs) {
									item.date = date.date
									item.checkInDate = date.checkInDate
								}
							})
						})
						signinList = res.data
						let data = {
							userId: uni.getStorageSync('userId')
						}
						// 获取用户签到日期
						this.$Request.postT('/app/tbSignIn/getSigninList', data).then(ret => {
							if (ret.code == 0) {
								ret.data.map(item => {
									var month = item.date.substring(5, 7);
									var day = item.date.substring(8, 10);
									item.date = month + '/' + day
									signinList.map(items => {
										if (items.date.toString() == item.date.toString()) {
											console.log(items.date, "items")
											console.log(item.date, "item")
											items.signStatus = item.signStatus
											console.log(item.signStatus, "item.signStatus")
										}
									})
								})
								if (ret.data.length > 0) {
									this.lxqdDate = ret.data[0].consecutiveDays
								}
								this.signinList = signinList
								console.log(this.signinList, "this.signinList")
							} else {
								uni.showToast({
									title: res.msg,
									icon: 'none'
								})
							}
							uni.hideLoading()
						})
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
				uni.hideLoading()
			},
			// 更新金币数量
			getDataInfo() {
				let data = {
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/dataCenter/getDataInfo', data).then(res => {
					if (res.code == 0) {
						this.userDataInfo = res.data
						uni.setStorageSync('goldCount', this.userDataInfo.goldCount)
						// this.exchangeList[0].num = res.data.releaseCount
						// this.exchangeList[1].num = res.data.sellCount
						// this.exchangeList[2].num = res.data.buyCount
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 获取用户的任务列表及完成情况
			getTbUserTaskList() {
				let data = {
					pageSize: 10,
					pageNum: this.page,
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/tbUserTask/getTbUserTaskList', data).then(res => {
					if (res.code == 0) {
						if (this.page == 1) {
							this.taskList = res.data.list
						} else {
							this.taskList = [...this.taskList, ...res.data.list]
						}
						this.commitotal = res.data.total
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 跳转页面
			routerPage(e, item) {
				// type 3--商品发布
				if (item.type == 3) {
					uni.reLaunch({
						url: '/subpackage/publish/publish?taskid=' + item.id
					})
				} else if (item.type == 1) { //实名认证
					uni.reLaunch({
						url: '/subpackage/authentication/authentication?taskid=' + item.id
					})
				} else if (item.type == 2) {
					uni.reLaunch({
						url: '/pages/mine/invitationUser?taskid=' + item.id
					})
				} else if (item.type == 4) {
					uni.reLaunch({
						url: '/pages/index/index?taskid=' + item.id
					})
				}
			}
		}
	}
</script>


<style lang="scss" scoped>
	::v-deep.card_header {
		font-size: 32rpx;
	}

	$header_height: 100rpx;

	.header {
		height: $header_height;
		padding-top: 36rpx;
		padding-left: 32rpx;
		padding-right: 32rpx;
		font-weight: bold;
		font-size: 32rpx;
	}

	.active {
		background-color: #2ECC71 !important;
		color: #000;
		text-align: center;
		border-radius: 40rpx;
		font-size: 24rpx;
		line-height: 60rpx;
		font-weight: bold;
	}

	.inactive {
		background: #F5F5F5;
		color: #333333;
		font-weight: bold;
		text-align: center;
		border-radius: 40rpx;
		font-size: 24rpx;
		line-height: 60rpx;
	}

	.signin {
		background: linear-gradient(0deg, #F5F5F5 0%, #FFFAD4 100%);
		padding: 60rpx 34rpx 24rpx 34rpx;

		&_card {
			.day {
				&_item {}

				&_pic {
					width: 80rpx;
					height: 139rpx;
					border-radius: 38rpx;
					background: #F0F0F0;
					color: #808080;

					.date {
						color: #333;
					}
				}

				&_active {
					.day_pic {
						background: #27AE60 !important;
						color: #000 !important;
					}

					.date {
						color: #333 !important;
					}
				}

				&_disabled {
					.day_pic {
						background: #F0F0F0;
						color: #808080 !important;
					}

					.date {
						color: #999 !important;
					}
				}
			}
		}

		.grid_2 {}

		v-card {
			::v-deep.card_content {
				padding-top: 0 !important;
			}
		}

		::v-deep.u-cell__body {
			padding: 20rpx 10rpx;
			padding-top: 28rpx !important;
		}

		::v-deep.card_header {
			height: 60rpx !important;
		}
	}
</style>