<template>
	<view class="">
		<view class="mt12 bf" style="height: calc(100% - 12rpx);" v-if="list.length > 0">
			<u-cell-group :border="false">
				<u-cell :label="item.follow_time" :border="false" v-for="(item, index) in list" :key="index">
					<view slot="icon" class="mr14" style="width: 80rpx;height: 80rpx;" @click="navigate('/subpackage/dynamic/dynamic?userId='+item.byId)">
						<u-image :src="item.avatar || '../../static/logo.png'" width="80rpx" height="80rpx"
							shape="circle"></u-image>
					</view>
					<text slot="title" class="c333 bold f28">{{ item.userName }}</text>
					<v-button slot="value" type="disabled" :bold="false" @click="followUser(item.byId)">已关注</v-button>
				</u-cell>
			</u-cell-group>
		</view>
		<empty v-if="list.length == 0" :height="emptyH"></empty>
	</view>
</template>


<script>
	export default {
		data() {
			return {
				page: 1,
				list: [],
				commitotal: 0,
				emptyH:'100vh'
			}
		},
		onLoad() {
			this.getFollowList()
		},
		onPullDownRefresh() {
			this.page = 1
			this.getFollowList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getFollowList()
			}
		},
		methods: {
			getFollowList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					pageNum: this.page,
					pageSize: 10,
					userId: uni.getStorageSync('userId'),
					classify: '3'
				}
				this.$Request.getT('/app/scFollow/getFollowList', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							if (this.page == 1) {
								this.list = res.data.list
							} else {
								this.list = [...this.list, ...res.data.list]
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
			// 取消关注/关注
			followUser(id) {
				let data = {
					byId: id,
					classify: '3',
					userId: uni.getStorageSync('userId'),
				}
				let that = this
				this.$Request.postT('/app/scFollow/updateFollow', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
						setTimeout(() => {
							let data = {
								pageNum: that.page,
								pageSize: 10,
								userId: uni.getStorageSync('userId'),
								classify: '3'
							}
							that.$Request.getT('/app/scFollow/getFollowList', data).then(
								res => {
									uni.hideLoading()
									if (res.code == 0) {
										if (that.page == 1) {
											that.list = res.data.list
										} else {
											that.list = [...that.list, ...res.data.list]
										}
										that.commitotal = res.data.total
									} else {
										uni.showToast({
											title: res.msg,
											icon: 'none'
										})
									}
								})
						}, 500)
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
	page {
		background-color: #F5F7FF;
	}
</style>