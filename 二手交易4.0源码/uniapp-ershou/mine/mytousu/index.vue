<template>
	<view class="my_exchange container">
		<!-- <view class="flex alic sb pl32 pr32 pt24 bf">
			<view style="width: 100%;" @click="navigate('/mine/mytousu/search?type='+listtabIndex)">
				<u-search placeholder="输入搜索内容" v-model="shearchText" :show-action="false" :clearabled="false"
					:inputStyle="{ fontSize: '24rpx' }"></u-search>
			</view>
		</view> -->
		<view class="bf">
			<u-tabs :list="listtab" @click="click" lineColor="#FFE60F" :scrollable="false"></u-tabs>
			<u-tabs :list="listItem" @click="clickItem" lineColor="#FFE60F" v-if="listtabIndex == 0" :current="listItemIndex"
				:scrollable="false"></u-tabs>
			<u-tabs :list="tabList" @click="onclickItem" lineColor="#FFE60F" v-if="listtabIndex == 1" :current="tabIndex"
				:scrollable="false"></u-tabs>
		</view>

		<view class="exchange_card pt28 pl32 pr32 mt24 mb24 bf pb28" v-if="list&&list.length>0"
			@click="listtabIndex == 1?navigate('/mine/mytousu/shensuDet?complaintId='+detail.complaintId):''"
			v-for="(detail, index) in list" :key="index">
			<view class="" style="display: flex;justify-content: space-between;align-items: baseline;">
				<!-- 1可申诉；2申诉中；3申诉未通过；4申诉通过；5用户发起投诉；6用户投诉被拒绝 -->
				<view class="" style="padding-bottom: 22rpx;color: #333333;font-weight: bold;">
					{{orderStatusText(detail.complaintState)}}
				</view>
				<view class="" style="font-size: 24rpx;color: #999999;">投诉时间:{{detail.complaintTime}}</view>
			</view>
			<view class="" style="display: flex;">
				<view class="" style="width: 140rpx;height: 140rpx;border-radius: 12rpx;margin-right: 20rpx;">
					<image :src="detail.userImg" mode="" style="width: 100%;height: 100%;border-radius: 12rpx;"></image>
				</view>
				<view class="">
					<view class="" style="color: #333333;font-weight: bold;margin-bottom: 15rpx;font-size: 30rpx;">
						{{detail.wrongExplain}}
					</view>
					<view class="" style="font-size: 26rpx;color: #999999;">被投诉人:{{detail.defendantUserName}}</view>
				</view>
			</view>
			<view class="operate " v-if="listtabIndex == 1" style="margin-left: auto;">
				<v-button type="active" v-if="detail.complaintState == 1"
					@click="navigate('/mine/mytousu/complain?complaintId='+detail.complaintId)"
					style="margin-left: auto;margin-right: 10rpx;">立即申诉</v-button>
			</view>
		</view>
		<empty v-if="list.length == 0"></empty>
	</view>
</template>


<script>
	export default {
		data() {
			return {
				fhInfo: {
					orderNumber: ''
				}, //发货信息
				fhShow: false,
				type: 1,
				tabIndex: 0,
				listtabIndex: 0,
				wmcdCurrent: '',
				page: 1,
				commitotal: 0,
				list: [],
				listtab: [{
					name: '我投诉的',
					// id: '1'
				}, {
					name: '投诉我的',
					// id: '2'
				}],
				listItemIndex: 0,
				complaintState: '',
				listItem: [{
					name: '全部',
					id: ''
				}, {
					name: '待审核',
					id: '5'
				}, {
					name: '已拒绝',
					id: '6'
				}],
				tabList: [
					//1可申诉；2申诉中；3申诉未通过；4申诉通过
					{
						name: '全部',
						id: ''
					}, {
						name: '可申诉',
						id: '1'
					}, {
						name: '申诉中',
						id: '2'
					},
					{
						name: '未通过',
						id: '3'
					},
					{
						name: '已通过',
						id: '4'
					}
				],
				shearchText: '',
				orderId: ''
			}
		},
		computed: {
			tabItem() {
				return [{
					name: '全部',
					id: ''
				}, ...this.tabList.map(item => ({
					name: item.name,
					id: item.id
				}))]
			},
			tabItems() {
				return [...this.list.map(item => ({
					name: item.name,
					// labelId: item.labelId,
				}))]
			}
		},
		onPullDownRefresh() {
			this.page = 1
			this.getFanList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getFanList()
			}
		},
		onLoad() {
			this.getFanList()
		},
		methods: {
			click(item) {
				this.listtabIndex = item.index
				this.page = 1
				this.list = []
				this.getFanList()
				console.log(this.tabIndex, 'this.tabIndex')
				console.log(this.listItemIndex, 'this.listItemIndex')
				this.tabIndex = 0
				this.listItemIndex = 0
			},
			clickItem(item) {
				this.listItemIndex = item.index
				this.complaintState = item.id
				console.log('item', item);
				this.page = 1
				this.list = []
				this.getFanList()
			},
			// 订单状态文字
			// 1可申诉；2申诉中；3申诉未通过；4申诉通过
			orderStatusText(val) {
				if (val == 1) {
					return "待审核"
				} else if (val == 2) {
					return "申诉中"
				} else if (val == 3) {
					return "未通过"
				} else if (val == 4) {
					return "已通过"
				} else if (val == 5) {
					return "待审核"
				} else if (val == 6) {
					return "已拒绝"
				}
			},
			orderStatusText1(val) {
				if (val == 5) {
					return "待审核"
				} else if (val == 6) {
					return "已拒绝"
				}
			},
			// 发货弹出层
			open() {
				// console.log('open');
			},
			close() {
				this.fhShow = false
				// console.log('close');
			},
			fhBtn(orderId) {
				this.fhShow = true
				this.orderId = orderId
			},
			// 点击顶部tab
			onclickItem(val, index) {
				console.log(val, "aaaaaaaaaaaa")
				if (uni.getStorageSync('userId')) {
					this.page = 1
					this.list = []
					this.tabIndex = val.index
					this.statusId = val.id
					this.getFanList()
				} else {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								console.log('用户点击确定');
								uni.reLaunch({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
				}
			},
			// 获取投诉列表
			getFanList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data;
				let url;
				if (this.listtabIndex == 0) {
					url = '/app/orders/getUserComplaint'
					if (this.listItemIndex == 0) {
						data = {
							page: this.page,
							limit: 10,
						}
					} else {
						data = {
							page: this.page,
							limit: 10,
							complaintState: this.complaintState
						}
					}
				} else {
					url = '/app/orders/findAllComplaint'
					if (this.tabIndex == 0) {
						data = {
							page: this.page,
							limit: 10,
						}
					} else {
						data = {
							page: this.page,
							limit: 10,
							userId: uni.getStorageSync('userId'),
							illegalId: 1,
							complaintState: this.statusId
						}
					}
				}
				this.$Request.getT(url, data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							if (this.listtabIndex == 0) {
								if (this.page == 1) {
									this.list = res.data.records
								} else {
									this.list = [...this.list, ...res.data.records]
								}
								this.commitotal = res.data.total
							} else {
								if (this.page == 1) {
									this.list = res.data.list
								} else {
									this.list = [...this.list, ...res.data.list]
								}
								this.commitotal = res.data.totalCount
							}
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
		}
	}
</script>


<style lang="scss" scoped>
	::v-deep.tab_list {
		width: 100%;
		justify-content: space-between !important;
	}

	.exchange_card {
		width: calc(100% - 60rpx);
		margin: auto;
		border-radius: 20rpx;
		margin-top: 20rpx;
	}

	.fhTitle {
		padding: 30rpx 0;
		text-align: center;
		font-size: 34rpx;
		font-weight: 700;
	}

	.inputClass {
		display: flex;
		align-items: baseline;
		padding: 30rpx 0;
		width: calc(100% - 60rpx);
		margin: auto;
		border-bottom: 1rpx #f1f2f4 solid;
		// margin-bottom: 20rpx;
	}

	.fhBtn {
		width: calc(100% - 120rpx);
		margin: 30rpx auto;
		background-color: #FFE60F;
		padding: 30rpx 0;
		border-radius: 20rpx;
		text-align: center;
		font-size: 32rpx;
		font-weight: 600;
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

	.my_exchange {
		background: #F5F5F5;
	}

	.inactive {
		margin-right: 30rpx;
	}

	.active {
		// margin-right: 30rpx;
	}

	::v-deep.u-cell__body {
		padding: 0 !important;
	}

	.type_1 {
		::v-deep.u-tabs__wrapper__nav__item {
			padding-left: 60rpx;
			padding-right: 60rpx;
		}
	}
</style>