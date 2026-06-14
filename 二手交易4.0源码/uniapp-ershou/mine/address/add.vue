<template>
	<view>
		<!-- <u-navbar back-text="添加地址"></u-navbar> -->
		<view class="part1">
			<view class="name inputClass">
				<view class="" style="font-size: 30rpx;font-weight: 700;width: 23%;">姓名</view>
				<u--input placeholder="请填写姓名" border="none" v-model="name" style="font-size: 28rpx;" fontSize="14"></u--input>
			</view>
			<view class="mobile inputClass">
				<view class="" style="font-size: 30rpx;font-weight: 700;width: 23%;">联系电话</view>
				<u--input placeholder="请填写联系电话" border="none" v-model="mobile" fontSize="14"></u--input>
			</view>
			<view class="address inputClass" @click="bindmap">
				<view class="" style="font-size: 30rpx;font-weight: 700;width: 23%;">选择地址</view>
				<u--input placeholder="请输入您的地址" border="none" v-model="cityaddress" fontSize="14"></u--input>
			</view>
			<view class="detailaddress" style="border: none;">
				<view class="" style="font-size: 30rpx;font-weight: 700;margin:20rpx 0 0 0rpx;width: 25%;">详细地址</view>
				<u--textarea v-model="detailaddress" placeholder="例如街道,门牌号,小区,楼栋号等" border="none"></u--textarea>
			</view>
		</view>
		<view class="part1" style="padding-bottom: 0;">
			<view class="flex sb alic" style="padding:20rpx 32rpx;">
				<view style="font-size: 30rpx;font-weight: 700;">
					设为默认地址
				</view>
				<u-switch v-model="value" active-color="#27AE60"></u-switch>
			</view>
		</view>
		<view class="btn" @click="bindhelp">确定</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				isSQ: false,
				id: '',
				isDefault: 0,
				// id: 0,
				mobile: '',
				name: '',
				cityaddress: '',
				detailaddress: '',
				province: '',
				city: '',
				district: '',
				value: false
			}
		},
		onLoad(d) {
			let id = d.addressId;
			if (id) {
				this.id = d.addressId;
				uni.setNavigationBarTitle({
					title: '编辑地址'
				});
				this.getAddressList(id);
			} else {
				uni.setNavigationBarTitle({
					title: '添加地址'
				});
			}
		},
		methods: {
			bindmap() {
				let that = this;
				uni.showModal({
					title: '请输入地址',
					content: '',
					editable: true,
					placeholderText: '请输入您的地址',
					success: function(res) {
						if (res.confirm && res.content) {
							that.cityaddress = res.content
						}
					}
				});
			},
			getAddressList(id) {
				uni.showLoading({
					title: '加载中...'
				});
				this.$Request.getT('/app/address/getAddressInfo', {
					addressId: id
				}).then(res => {
					this.name = res.data.userName ? res.data.userName : '';
					this.mobile = res.data.userPhone ? res.data.userPhone : '';
					this.cityaddress = res.data.province + res.data.city + res.data.district
					this.detailaddress = res.data.addressDetail;
					this.isDefault = res.data.addressDefault;
					this.province = res.data.province
					this.city = res.data.city
					this.district = res.data.district
					this.userId = res.data.userId;
					this.value = !!this.isDefault
					uni.hideLoading();
				})
			},
			bindhelp() {
				if (this.id) {
					this.$queue.showLoading('修改中...')
				} else {
					this.$queue.showLoading('添加中...')
				}

				if (this.mobile.length < 11) {
					uni.hideLoading();
					uni.showToast({
						icon: 'none',
						title: '请输入正确的电话信息'
					});
					return;
				}
				if (this.name != undefined && this.name != '') {} else {
					uni.hideLoading();
					uni.showToast({
						icon: 'none',
						title: '姓名不能为空'
					});
					return;
				}
				if (this.cityaddress == '选择地址') {
					uni.hideLoading();
					uni.showToast({
						icon: 'none',
						title: '请选择地址信息'
					});
					return;
				}
				if (this.detailaddress != undefined && this.detailaddress != '') {} else {
					uni.hideLoading();
					uni.showToast({
						icon: 'none',
						title: '地址信息不能为空'
					});
					return;
				}
				let userId = this.$queue.getData('userId');
				let data = {
					userName: this.name,
					userPhone: this.mobile,
					addressDetail: this.detailaddress,
					province: this.province,
					city: this.city,
					district: this.district,
					userId: userId,
					addressId: this.id,
					addressDefault: this.isDefault,
				}
				// console.log( data,' this.latitude')
				// return
				this.$Request.postT('/app/address/saveAddress', data).then(res => {
					if (res.code == 0) {
						uni.hideLoading()
						this.$queue.showToast("添加成功!");
						if (data.isDefault) {
							uni.setStorageSync('address', data)
						}
						setTimeout(d => {
							uni.navigateBack();
						}, 1000)
					} else {
						uni.hideLoading()
						this.$queue.showToast(res.msg);
					}
				});
			},
			//校验手机格式
			checkMobile(mobile) {
				return RegExp(/^1[34578]\d{9}$/).test(mobile);
			},
			switch1Change(e) {
				this.isDefault = e.detail.value == true ? 1 : 0;
			}
		},
		watch: {
			value(newv) {
				this.isDefault = ~~newv
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		/* background: #background: #F5F5F5;; */
	}

	::v-deep .u-input {
		background-color: transparent !important;
	}

	::v-deep.u-textarea {
		padding: 0;
	}

	::v-deep .uni-textarea-wrapper {
		font-size: 30rpx;
	}

	/* #ifdef APP */
	::v-deep.u-textarea {
		margin-left: -12rpx;
	}

	/* #endif */


	.inputClass {
		display: flex;
		align-items: baseline;
		padding-top: 30rpx;
		width: calc(100% - 60rpx);
		margin: auto;
		border-bottom: 1rpx #f1f2f4 solid;
	}

	.part1 {
		width: calc(100% - 60rpx);
		margin: auto;
		background: #ffffff;
		margin-top: 24rpx;
		padding-bottom: 40upx;
		border-radius: 25rpx;
	}

	.btn {
		width: 90%;
		height: 80upx;
		background: #27AE60;
		border-radius: 14upx;
		margin: 0 auto;
		color: white;
		text-align: center;
		line-height: 80upx;
		letter-spacing: 2upx;
		margin-top: 340upx;
	}

	.u-icon__icon {
		font-size: 45rpx !important;
	}

	.u-field {
		padding: 35rpx 28rpx !important;
	}

	.u-label {
		flex: 0 0 42px !important;
	}

	.u-field__input-wrap {
		font-size: 30rpx !important;
	}

	.detailaddress {
		width: calc(100% - 60rpx);
		margin: auto;
	}

	.u-input {
		width: 70% !important;
		margin: auto;
		margin-bottom: 20rpx;
	}
</style>