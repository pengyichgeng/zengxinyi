<template>
	<view class="my_follow container">
		<view class="flex alic sb pl32 pr32 pt24 bf" v-if="list&&list.length > 0" style="padding-bottom: 20rpx;">
			<view style="width: 100%;">
				<u-search placeholder="输入搜索昵称" v-model="shearchText" :show-action="false" :clearabled="false"
					:inputStyle="{ fontSize: '24rpx' }" @search="getFanList"></u-search>
			</view>
		</view>
		<view class="mt12" style="height: calc(100% - 12rpx);margin-top: 20rpx;" v-if="list&&list.length > 0">
			<view class=""
				style="width: calc(100% - 60rpx);margin: auto;background-color: #fff;border-radius: 25rpx; padding: 20rpx 30rpx;display: flex;align-items: center;justify-content: space-between;"
				v-for="(item, index) in list" :key="index">
				<view class="" style="display: flex;align-items: center;justify-content: space-between;">
					<view class="" style="width: 80rpx;height: 80rpx;background-color: #f7f7f7;border-radius: 50%;margin-right: 20rpx;">
						<image :src="item.blockAvatar || '../../static/logo.png'" mode="" style="width: 80rpx;height: 80rpx;">
						</image>
					</view>
					<view class="c333 bold f28">{{ item.blockUserName }}</view>
				</view>
				<v-button type="disabled" :bold="false" @click="deleteToBlacklist(item.id)">移除</v-button>
			</view>
		</view>
		<empty v-if="list.length == 0" :height="emptyH"></empty>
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
				wmcdCurrent: '',
				page: 1,
				list: [],
				commitotal: 0,
				shearchText: '',
				orderId: '',
				userId: uni.getStorageSync('userId'),
				emptyH: '94.5vh'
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

			// 移除黑名单
			deleteToBlacklist(id) {
				uni.showLoading({
					title: '请稍后...'
				})
				let data = {
					userId: this.userId,
					id: id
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
								this.getFanList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			// 获取我卖出的商品列表
			getFanList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					page: this.page,
					limit: 10,
				}
				if (this.shearchText) {
					data.userName = this.shearchText
				}
				this.$Request.getT('/app/user/selectBlacklist', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							if (this.page == 1) {
								this.list = res.data.records
							} else {
								this.list = [...this.list, ...res.data.records]
							}
							this.commitotal = res.data.total
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						this.shearchText = ''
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