<template>
	<view class="my_follow container">
		<view class="mt12 bf" style="height: calc(100% - 12rpx);">
			<u-cell-group :border="false">
				<u-cell :label="item.createTimeStr" :border="false" v-for="(item, index) in list" :key="index">
					<view slot="icon" style="width: 80rpx;height: 80rpx;"  @click="navigate('/subpackage/dynamic/dynamic?userId='+item.userId)">
						<u-image :src="item.avatar || '../../static/logo.png'" width="80rpx" height="80rpx"
							shape="circle"></u-image>
					</view>
					<text slot="title" class="c333 bold f28">{{ item.userName }}</text>
					<v-button slot="value" :type="item.isMutualFollow ? 'disabled' : 'active'" :bold="!item.isMutualFollow"
						@click="followUser(item.userId)">{{ item.isMutualFollow ? '互相关注' :'回关'
          }}</v-button>
				</u-cell>
			</u-cell-group>
		</view>
		<empty v-if="list.length == 0"></empty>
	</view>
</template>


<script>
	export default {
		data() {
			return {
				page: 1,
				list: [],
				commitotal: 0
			}
		},
		onLoad() {
			this.getFanList()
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
		methods: {
			// 获取我的粉丝列表
			getFanList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					pageNum: this.page,
					pageSize: 10,
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/scFollow/getFanList', data).then(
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
			// 关注
			followUser(id) {
				let data = {
					byId: id,
					classify: '3',
					userId: uni.getStorageSync('userId'),
				}
				this.$Request.postT('/app/scFollow/updateFollow', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
						setTimeout(() => {
							this.page = 1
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
		}
	}
</script>
<style lang="scss" scoped></style>