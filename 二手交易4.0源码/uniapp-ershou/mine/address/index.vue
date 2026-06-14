<template>
	<view class="container">
		<!-- <u-navbar back-text="地址管理"></u-navbar> -->
		<view class="address_list" v-if="list.length">
			<view class="address_item bf" v-for="(item, index) in list" :key="index">
				<view class="" @click="choose && chooseThis(item)">
					<view class="flex alib">
						<text style="font-size: 30rpx;margin-right: 30rpx;">{{ item.userName }}</text>
						<text style="font-size: 26rpx;color:#666">{{ item.userPhone }}</text>
					</view>
					<view class="address_d flex alic sb">
						<view>{{ item.province }}{{ item.city }}{{ item.district }}{{ item.addressDetail }}</view>
						<view @click.stop="navigate('/mine/address/add?addressId='+item.addressId)">
							<u-icon name="edit-pen" size="30"></u-icon>
						</view>
					</view>
				</view>
				<view class="operate_bar flex sb alic">
					<u-radio-group :value="item.addressDefault ? `${index}` : ''" @change="changeDefault($event,item)">
						<u-radio label-size="26rpx" active-color="#FFE60F" :name="`${index}`">当前默认地址</u-radio>
					</u-radio-group>
					<view style="color:#999;font-size: 26rpx;" @click="showDialog(item.addressId)">删除</view>
				</view>
			</view>
		</view>
		<empty v-else></empty>
		<view class="add_btn flex alic jc" hover-class="active" @click="navigate('/mine/address/add')">添加地址
		</view>
		<view class="placeholder" style="width: 100%;height: calc(50rpx + 80rpx + 50rpx);"></view>
		<u-modal :show="show" content="确定要删除该地址吗？" :show-cancel-button="true" @confirm="delAddress"
			@cancel="cancelBtn"></u-modal>
	</view>
</template>


<script>
	export default {
		data() {
			return {
				choose: false,
				value: '',
				page: 1,
				limit: 10,
				list: [],
				show: false,
				addressId: null
			}
		},
		onLoad(option) {
			if (option.index) {
				this.index = option.index
			}
			if (option.choose === 'choose') {
				this.choose = true
			}
		},
		onShow() {
			this.page = 1
			this.getAddlist()
		},
		methods: {
			// 修改默认地址
			changeDefault(e, item) {
				console.log(e, '11111111111')
				console.log(item, '22222222222')
				let userId = this.$queue.getData('userId');
				let data = {
					userName: item.userName,
					userPhone: item.userPhone,
					addressDetail: item.addressDetail,
					lat: item.lat,
					lng: item.lng,
					province: item.province,
					city: item.city,
					district: item.district,
					userId: userId,
					addressDefault: item.addressDefault == 0 ? 1 : 0,
					addressId: item.addressId
				}
				this.$Request.postT('/app/address/saveAddress', data).then(res => {
					if (res.code == 0) {
						uni.hideLoading()
						this.$queue.showToast("修改成功!");
						if (data.isDefault) {
							uni.setStorageSync('address', data)
						}
						this.page = 1
						setTimeout(() => {
							this.getAddlist()
						}, 500)
					} else {
						uni.hideLoading()
						this.$queue.showToast(res.msg);
					}
				});
			},
			cancelBtn() {
				this.show = false
			},
			showDialog(addressId) {
				this.addressId = addressId
				this.show = true
			},
			// 删除
			delAddress() {
				this.$Request.postT('/app/address/deleteAddress', {
					addressId: this.addressId
				}).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '删除成功',
							icon: 'success'
						})
						this.page = 1
						setTimeout(() => {
							this.getAddlist()
						}, 1500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					this.show = false
				})
			},
			radioChange(index, e) {
				return
			},
			chooseThis(address) {
				uni.$emit('getUserAddress', address)
				uni.navigateBack()
			},
			openMap() { //打开地图选择位置
				let that = this
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
					}
				});
			},
			getAddlist(page) {
				this.$Request.getT('/app/address/getAddressList', {
					page: this.page,
					limit: this.limit
				}).then(res => {
					if (this.page == 1) {
						this.list = res.data.records
					} else {
						this.list = [...this.list, ...res.data.records]
					}
					this.page++
				})
			}
		},
		watch: {
			show(newv) {
				if (!newv) {
					this.addressId = null
				}
			}
		}
	}
</script>


<style lang="scss" scoped>
	.container {
		background: #F5F5F5;

		.address {
			&_list {
				padding: 12rpx 20rpx;
			}

			&_item {
				padding: 0 28rpx;
				padding-top: 24rpx;
				border-radius: 16rpx;
				margin-bottom: 24rpx;

				&>view {
					&:first-child {
						margin-bottom: 14rpx;
					}
				}

				.address_d {
					font-size: 26rpx;
					color: #333;
					padding-bottom: 22rpx;
					position: relative;

					&::after {
						content: '';
						position: absolute;
						width: 100%;
						height: 2rpx;
						background: #eee;
						bottom: 0;
					}

					view {
						&:first-child {
							display: -webkit-box;
							-webkit-box-orient: vertical;
							-webkit-line-clamp: 2;
							/* 定义显示的行数 */
							overflow: hidden;
							text-overflow: ellipsis;
						}
					}
				}
			}
		}

		.operate_bar {
			// padding-top: 26rpx;
			padding-bottom: 16rpx;
		}

		.add_btn {
			position: fixed;
			width: 90vw;
			height: 100rpx;
			background: #FFE60F;
			bottom: 50rpx;
			left: 50%;
			transform: translate(-50%);
			border-radius: 50rpx;
			color: #333333;
		}
	}

	::v-deep.u-radio__icon-wrap--disabled {
		background: transparent !important;
	}
</style>